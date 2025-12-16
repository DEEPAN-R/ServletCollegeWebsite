package servlet.service;


import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import jakarta.servlet.ServletContext;

public class AdminService {

    private final Connection connection;

    public AdminService(ServletContext context) {
        this.connection = (Connection) context.getAttribute("DBConnection");
    }

    public List<Map<String, String>> getTodayAttendance() {
        List<Map<String, String>> attendanceList = new ArrayList<>();
        LocalDate today = LocalDate.now();

        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = """
                SELECT s.roll_no, u.name,
                       a.first_Period, a.second_Period, a.third_Period,
                       a.fourth_Period, a.fifth_Period, a.sixth_Period, a.seventh_Period
                FROM student s
                JOIN users u ON s.user_id = u.user_id
                LEFT JOIN attendance a ON s.roll_no = a.roll_no AND a.date = ?
                ORDER BY s.roll_no
            """;

            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setDate(1, Date.valueOf(today));
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Map<String, String> row = new LinkedHashMap<>();
                row.put("roll_no", String.valueOf(resultSet.getInt("roll_no")));
                row.put("name", resultSet.getString("name"));
                row.put("firstPeriod", getSafeValue(resultSet, "first_Period"));
                row.put("secondPeriod", getSafeValue(resultSet, "second_Period"));
                row.put("thirdPeriod", getSafeValue(resultSet, "third_Period"));
                row.put("fourthPeriod", getSafeValue(resultSet, "fourth_Period"));
                row.put("fifthPeriod", getSafeValue(resultSet, "fifth_Period"));
                row.put("sixthPeriod", getSafeValue(resultSet, "sixth_Period"));
                row.put("seventhPeriod", getSafeValue(resultSet, "seventh_Period"));
                attendanceList.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(preparedStatement);
        }

        return attendanceList;
    }


    public boolean addUser(String username, String password, int roleId, String name,
                           String dob, String email, String address, String description) throws SQLException {
        PreparedStatement checkStmt = null;
        ResultSet resultSetCheck = null;
        PreparedStatement insertStmt = null;
        PreparedStatement insertStudentStmt = null;
        ResultSet generatedKeys = null;

        try {
            // Check if username/email exists
            String checkSql = "SELECT user_id FROM users WHERE username=? OR email=?";
            checkStmt = connection.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            checkStmt.setString(2, email);
            resultSetCheck = checkStmt.executeQuery();
            if (resultSetCheck.next()) {
            	return false;
            }

            // Insert user
            String insertSql = "INSERT INTO users (username, password, role_id, name, dob, email, address, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            insertStmt = connection.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.setInt(3, roleId);
            insertStmt.setString(4, name);
            insertStmt.setDate(5, Date.valueOf(dob));
            insertStmt.setString(6, email);
            insertStmt.setString(7, address);
            insertStmt.setString(8, description);
            insertStmt.executeUpdate();

            generatedKeys = insertStmt.getGeneratedKeys();
            int userId = 0;
            if (generatedKeys.next()) {
                userId = generatedKeys.getInt(1);
            }

           
            if (roleId == 3) {
                String insertStudentSql = "INSERT INTO student (user_id) VALUES (?)";
                insertStudentStmt = connection.prepareStatement(insertStudentSql);
                insertStudentStmt.setInt(1, userId);
                insertStudentStmt.executeUpdate();
            }

            return true;
        } finally {
            close(resultSetCheck);
            close(generatedKeys);
            close(checkStmt);
            close(insertStmt);
            close(insertStudentStmt);
        }
    }


    public boolean deleteStudent(int rollNo) {
        PreparedStatement pst = null;
        try {
            String sql = "DELETE FROM student WHERE roll_no=?";
            pst = connection.prepareStatement(sql);
            pst.setInt(1, rollNo);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            close(pst);
        }
    }

   
    public Map<String, Object> getAdminProfile(int userId) {
        Map<String, Object> profile = new HashMap<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT name, dob, email, address, description FROM users WHERE user_id=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, userId);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                profile.put("name", resultSet.getString("name"));
                profile.put("dob", resultSet.getDate("dob"));
                profile.put("email", resultSet.getString("email"));
                profile.put("address", resultSet.getString("address"));
                profile.put("description", resultSet.getString("description"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(preparedStatement);
        }

        return profile;
    }


    public List<Map<String, Object>> getAllStudentDetails() {
        List<Map<String, Object>> studentList = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = """
                SELECT s.roll_no, u.name,
                       COALESCE(m.subject_One, 0) AS subject_One,
                       COALESCE(m.subject_Two, 0) AS subject_Two,
                       COALESCE(m.subject_Three, 0) AS subject_Three,
                       COALESCE(m.subject_Four, 0) AS subject_Four,
                       (COALESCE(m.subject_One, 0) + COALESCE(m.subject_Two, 0) + COALESCE(m.subject_Three, 0) + COALESCE(m.subject_Four, 0)) AS total
                FROM student s
                JOIN users u ON s.user_id = u.user_id
                LEFT JOIN marks m ON s.roll_no = m.roll_no
                ORDER BY s.roll_no
            """;

            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Map<String, Object> student = new LinkedHashMap<>();
                student.put("roll_no", resultSet.getInt("roll_no"));
                student.put("name", resultSet.getString("name"));
                student.put("subject1", resultSet.getInt("subject_One"));
                student.put("subject2", resultSet.getInt("subject_Two"));
                student.put("subject3", resultSet.getInt("subject_Three"));
                student.put("subject4", resultSet.getInt("subject_Four"));
                student.put("total", resultSet.getInt("total"));
                studentList.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(preparedStatement);
        }

        return studentList;
    }
    
    public Map<String, Object> getStudentProfile(int rollNo) throws SQLException {
        String sql = "SELECT s.roll_no, u.name, u.dob, u.email, u.address, u.description " +
                     "FROM student s JOIN users u ON s.user_id = u.user_id WHERE s.roll_no=?";
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, rollNo);
            resultSet = preparedStatement.executeQuery();

            Map<String, Object> student = new HashMap<>();
            if (resultSet.next()) {
                student.put("roll_no", resultSet.getInt("roll_no"));
                student.put("name", resultSet.getString("name"));
                student.put("dob", resultSet.getDate("dob"));
                student.put("email", resultSet.getString("email"));
                student.put("address", resultSet.getString("address"));
                student.put("description", resultSet.getString("description"));
            }
            return student;
        } finally {
            close(resultSet);
            close(preparedStatement);
        }
    }

    
    public List<Map<String, String>> getTimetable() throws SQLException {
        String sql = "SELECT * FROM timetable ORDER BY FIELD(day_name, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday')";
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            List<Map<String, String>> timetableList = new ArrayList<>();
            while (resultSet.next()) {
                Map<String, String> row = new LinkedHashMap<>();
                row.put("day_name", resultSet.getString("day_name"));
                row.put("period1", resultSet.getString("period_One"));
                row.put("period2", resultSet.getString("period_Two"));
                row.put("period3", resultSet.getString("period_Three"));
                row.put("period4", resultSet.getString("period_Four"));
                row.put("period5", resultSet.getString("period_Five"));
                row.put("period6", resultSet.getString("period_Six"));
                row.put("period7", resultSet.getString("period_Seven"));
                timetableList.add(row);
            }
            return timetableList;
        }  finally {
            close(resultSet);
            close(preparedStatement);
        }
    }


    public List<Map<String, Object>> getTopStudents() throws SQLException {
        String sql = """
            SELECT s.roll_no, u.name, (m.subject_One + m.subject_Two + m.subject_Three + m.subject_Four) as total
            FROM marks m
            JOIN student s ON m.roll_no = s.roll_no
            JOIN users u ON s.user_id = u.user_id
            ORDER BY total DESC
            LIMIT 6
        """;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Map<String, Object>> topStudents = new ArrayList<>();
        try {
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            int rank = 1;
            while (resultSet.next()) {
                Map<String, Object> student = new LinkedHashMap<>();
                student.put("rank", rank++);
                student.put("name", resultSet.getString("name"));
                student.put("total", resultSet.getInt("total"));
                topStudents.add(student);
            }
            return topStudents;
        } finally {
            close(resultSet);
            close(preparedStatement);
        }
    }

    public List<Map<String, Object>> getSubjectToppers() throws SQLException {
        String[] subjects = {"subject_One", "subject_Two", "subject_Three", "subject_Four"};
        List<Map<String, Object>> subjectToppers = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            for (String subject : subjects) {
                String sql = "SELECT s.roll_no, u.name, m." + subject + " AS marks " +
                             "FROM marks m JOIN student s ON m.roll_no = s.roll_no " +
                             "JOIN users u ON s.user_id = u.user_id " +
                             "ORDER BY m." + subject + " DESC LIMIT 1";
                preparedStatement = connection.prepareStatement(sql);
                resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    Map<String, Object> topper = new LinkedHashMap<>();
                    topper.put("subject", subject);
                    topper.put("name", resultSet.getString("name"));
                    topper.put("marks", resultSet.getInt("marks"));
                    subjectToppers.add(topper);
                }
                resultSet.close();
                preparedStatement.close();
            }
            return subjectToppers;
        } finally {
            close(resultSet);
            close(preparedStatement);
        }
    }

    
    public boolean updateProfile(int userId, String name, Date dob, String email, String address, String description) throws SQLException {
        String sql = "UPDATE users SET name=?, dob=?, email=?, address=?, description=? WHERE user_id=?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, name);
            preparedStatement.setDate(2, dob);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, address);
            preparedStatement.setString(5, description);
            preparedStatement.setInt(6, userId);
            return preparedStatement.executeUpdate() > 0;
        } finally {
            
            close(preparedStatement);
        }
    }


    public boolean updateStudent(int rollNo, String name, Date dob, String email, String address, String description) throws SQLException {
        String sql = "UPDATE users u JOIN student s ON u.user_id = s.user_id " +
                     "SET u.name=?, u.dob=?, u.email=?, u.address=?, u.description=? WHERE s.roll_no=?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, name);
            preparedStatement.setDate(2, dob);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, address);
            preparedStatement.setString(5, description);
            preparedStatement.setInt(6, rollNo);
            return preparedStatement.executeUpdate() > 0;
        } finally {
            
            close(preparedStatement);
        }
    }


    public boolean updateTimetable(Map<String, Map<String, String>> timetableData) throws SQLException {
        String sql = "UPDATE timetable SET period_One=?, period_Two=?, period_Three=?, period_Four=?, period_Five=?, period_Six=?, period_Seven=? WHERE day_name=?";
        PreparedStatement preparedStatement = null;

        try {
            for (Map.Entry<String, Map<String, String>> entry : timetableData.entrySet()) {
                String day = entry.getKey();
                Map<String, String> periods = entry.getValue();
                preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, periods.get("period1"));
                preparedStatement.setString(2, periods.get("period2"));
                preparedStatement.setString(3, periods.get("period3"));
                preparedStatement.setString(4, periods.get("period4"));
                preparedStatement.setString(5, periods.get("period5"));
                preparedStatement.setString(6, periods.get("period6"));
                preparedStatement.setString(7, periods.get("period7"));
                preparedStatement.setString(8, day);
                preparedStatement.executeUpdate();
                preparedStatement.close();
            }
            return true;
        }  finally {
           
            close(preparedStatement);
        }
    }
    
    private String getSafeValue(ResultSet rs, String column) throws SQLException {
        String val = rs.getString(column);
        return (null == val || val.trim().isEmpty()) ? "-" : val;
    }

    
    private void close(AutoCloseable resource) {
        if (null != resource) {
            try { resource.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}