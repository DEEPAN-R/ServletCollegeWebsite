package servlet.service;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import servlet.model.StudentMarks;

public class StaffService {

    private final Connection connection;

    public StaffService(ServletContext context) {
        this.connection = (Connection) context.getAttribute("DBConnection");
    }

    public Map<String, Object> getStaffProfile(int userId) {
        Map<String, Object> profile = new LinkedHashMap<>();

        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT name, dob, email, address, description FROM users WHERE user_id = ?";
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

    public List<StudentMarks> getAllStudentDetails() {
        List<StudentMarks> studentList = new ArrayList<>();
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            String sql = """
                SELECT 
                    s.roll_no,
                    u.name,
                    u.email,
                    u.dob,
                    u.address,
                    u.description,
                    COALESCE(m.subject_One, 0) AS subject_One,
                    COALESCE(m.subject_Two, 0) AS subject_Two,
                    COALESCE(m.subject_Three, 0) AS subject_Three,
                    COALESCE(m.subject_Four, 0) AS subject_Four,
                    (COALESCE(m.subject_One, 0) + COALESCE(m.subject_Two, 0) +
                     COALESCE(m.subject_Three, 0) + COALESCE(m.subject_Four, 0)) AS total
                FROM student s
                JOIN users u ON s.user_id = u.user_id
                LEFT JOIN marks m ON s.roll_no = m.roll_no
                ORDER BY s.roll_no
            """;

            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                StudentMarks sm = new StudentMarks();
                sm.setRollNo(resultSet.getInt("roll_no"));
                sm.setName(resultSet.getString("name"));
                sm.setEmail(resultSet.getString("email"));
                sm.setDob(resultSet.getDate("dob"));
                sm.setAddress(resultSet.getString("address"));
                sm.setDescription(resultSet.getString("description"));
                sm.setSubject1(resultSet.getInt("subject_One"));
                sm.setSubject2(resultSet.getInt("subject_Two"));
                sm.setSubject3(resultSet.getInt("subject_Three"));
                sm.setSubject4(resultSet.getInt("subject_Four"));
                sm.setTotal(resultSet.getInt("total"));
                studentList.add(sm);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(statement);
        }

        return studentList;
    }

    public List<Map<String, String>> getStaffTimetable() {
        List<Map<String, String>> timetableList = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT * FROM timetable ORDER BY FIELD(day_name, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday')";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();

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

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(preparedStatement);
        }

        return timetableList;
    }


    public List<Map<String, Object>> getTodayAttendance() {
        List<Map<String, Object>> studentList = new ArrayList<>();
        LocalDate today = LocalDate.now();

        Statement statement = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        ResultSet attResultSet = null;

        try {
            String sql = "SELECT s.roll_no, u.name FROM student s JOIN users u ON s.user_id = u.user_id ORDER BY s.roll_no";
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Map<String, Object> student = new HashMap<>();
                int rollNo = resultSet.getInt("roll_no");
                student.put("rollNo", rollNo);
                student.put("name", resultSet.getString("name"));

                String attSql = "SELECT * FROM attendance WHERE roll_no=? AND date=?";
                preparedStatement = connection.prepareStatement(attSql);
                preparedStatement.setInt(1, rollNo);
                preparedStatement.setDate(2, Date.valueOf(today));
                attResultSet = preparedStatement.executeQuery();

                if (attResultSet.next()) {
                    student.put("firstPeriod", attResultSet.getString("first_Period"));
                    student.put("secondPeriod", attResultSet.getString("second_Period"));
                    student.put("thirdPeriod", attResultSet.getString("third_Period"));
                    student.put("fourthPeriod", attResultSet.getString("fourth_Period"));
                    student.put("fifthPeriod", attResultSet.getString("fifth_Period"));
                    student.put("sixthPeriod", attResultSet.getString("sixth_Period"));
                    student.put("seventhPeriod", attResultSet.getString("seventh_Period"));
                } else {
                	student.put("firstPeriod", "");
                    student.put("secondPeriod", "");
                    student.put("thirdPeriod", "");
                    student.put("fourthPeriod", "");
                    student.put("fifthPeriod", "");
                    student.put("sixthPeriod", "");
                    student.put("seventhPeriod", "");
                }

                close(attResultSet);
                close(preparedStatement);

                studentList.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(attResultSet);
            close(preparedStatement);
            close(resultSet);
            close(statement);
        }

        return studentList;
    }
    
   
    public void updateAttendance(HttpServletRequest request) throws SQLException {
        LocalDate today = LocalDate.now();
        String monthStr = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        int year = today.getYear();

        Statement statement = null;
        ResultSet resultset = null;
        PreparedStatement checkPreparedStatement = null;
        PreparedStatement preparedStatement = null;

        try {
            statement = connection.createStatement();
            resultset = statement.executeQuery("SELECT roll_no FROM student");

            while (resultset.next()) {
                int rollNo = resultset.getInt("roll_no");

                String first = request.getParameter("firstPeriod_" + rollNo);
                String second = request.getParameter("secondPeriod_" + rollNo);
                String third = request.getParameter("thirdPeriod_" + rollNo);
                String fourth = request.getParameter("fourthPeriod_" + rollNo);
                String fifth = request.getParameter("fifthPeriod_" + rollNo);
                String sixth = request.getParameter("sixthPeriod_" + rollNo);
                String seventh = request.getParameter("seventhPeriod_" + rollNo);

                String checkSql = "SELECT attendance_id FROM attendance WHERE roll_no=? AND date=?";
                checkPreparedStatement = connection.prepareStatement(checkSql);
                checkPreparedStatement.setInt(1, rollNo);
                checkPreparedStatement.setDate(2, Date.valueOf(today));
                ResultSet checkResultSet = checkPreparedStatement.executeQuery();

                if (checkResultSet.next()) {
                    // Update existing record
                    String updateSql = """
                        UPDATE attendance 
                        SET first_Period=?, second_Period=?, third_Period=?, fourth_Period=?, 
                            fifth_Period=?, sixth_Period=?, seventh_Period=? 
                        WHERE roll_no=? AND date=?
                    """;
                    preparedStatement = connection.prepareStatement(updateSql);
                    preparedStatement.setString(1, first);
                    preparedStatement.setString(2, second);
                    preparedStatement.setString(3, third);
                    preparedStatement.setString(4, fourth);
                    preparedStatement.setString(5, fifth);
                    preparedStatement.setString(6, sixth);
                    preparedStatement.setString(7, seventh);
                    preparedStatement.setInt(8, rollNo);
                    preparedStatement.setDate(9, Date.valueOf(today));
                    preparedStatement.executeUpdate();
                } else {
                    // Insert new record
                    String insertSql = """
                        INSERT INTO attendance 
                        (roll_no, date, month, year, first_Period, second_Period, third_Period, fourth_Period, fifth_Period, sixth_Period, seventh_Period)
                        VALUES (?,?,?,?,?,?,?,?,?,?,?)
                    """;
                    preparedStatement = connection.prepareStatement(insertSql);
                    preparedStatement.setInt(1, rollNo);
                    preparedStatement.setDate(2, Date.valueOf(today));
                    preparedStatement.setString(3, monthStr);
                    preparedStatement.setInt(4, year);
                    preparedStatement.setString(5, first);
                    preparedStatement.setString(6, second);
                    preparedStatement.setString(7, third);
                    preparedStatement.setString(8, fourth);
                    preparedStatement.setString(9, fifth);
                    preparedStatement.setString(10, sixth);
                    preparedStatement.setString(11, seventh);
                    preparedStatement.executeUpdate();
                }

                close(checkResultSet);
                close(checkPreparedStatement);
                close(preparedStatement);
            }

        } finally {
            close(resultset);
            close(statement);
            close(checkPreparedStatement);
            close(preparedStatement);
        }
    }

    
    public void updateStudentMarks(int rollNo, int s1, int s2, int s3, int s4) throws SQLException {
        PreparedStatement checkPreparedStatement = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            String checkSql = "SELECT COUNT(*) FROM marks WHERE roll_no = ?";
            checkPreparedStatement = connection.prepareStatement(checkSql);
            checkPreparedStatement.setInt(1, rollNo);
            resultSet = checkPreparedStatement.executeQuery();

            boolean exists = false;
            if (resultSet.next() && resultSet.getInt(1) > 0) {
                exists = true;
            }

            if (exists) {
                String updateSql = "UPDATE marks SET subject_One=?, subject_Two=?, subject_Three=?, subject_Four=? WHERE roll_no=?";
                preparedStatement = connection.prepareStatement(updateSql);
                preparedStatement.setInt(1, s1);
                preparedStatement.setInt(2, s2);
                preparedStatement.setInt(3, s3);
                preparedStatement.setInt(4, s4);
                preparedStatement.setInt(5, rollNo);
                preparedStatement.executeUpdate();
            } else {
                String insertSql = "INSERT INTO marks (roll_no, subject_One, subject_Two, subject_Three, subject_Four) VALUES (?, ?, ?, ?, ?)";
                preparedStatement = connection.prepareStatement(insertSql);
                preparedStatement.setInt(1, rollNo);
                preparedStatement.setInt(2, s1);
                preparedStatement.setInt(3, s2);
                preparedStatement.setInt(4, s3);
                preparedStatement.setInt(5, s4);
                preparedStatement.executeUpdate();
            }

        } finally {
            close(resultSet);
            close(checkPreparedStatement);
            close(preparedStatement);
        }
    }

  
    public void updateStaffProfile(int userId, String name, String dob, String email, String address, String description) throws SQLException {
        PreparedStatement preparedStatement = null;
        try {
            String sql = "UPDATE users SET name=?, dob=?, email=?, address=?, description=? WHERE user_id=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, name);
            preparedStatement.setDate(2, Date.valueOf(dob));
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, address);
            preparedStatement.setString(5, description);
            preparedStatement.setInt(6, userId);
            preparedStatement.executeUpdate();
        } finally {
            close(preparedStatement);
        }
    }


    public Map<String, Object> getStudentProfileByRoll(int rollNo) {
        Map<String, Object> profile = new LinkedHashMap<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT u.name, u.email, u.dob, u.address, u.description " +
                         "FROM users u JOIN student s ON u.user_id = s.user_id WHERE s.roll_no=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, rollNo);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                profile.put("rollNo", rollNo);
                profile.put("name", resultSet.getString("name"));
                profile.put("email", resultSet.getString("email"));
                profile.put("dob", resultSet.getDate("dob"));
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

  
    public void updateStudentProfile(int rollNo, String name, String description) throws SQLException {
        PreparedStatement preparedStatement = null;
        try {
            String sql = "UPDATE users u " +
                         "JOIN student s ON u.user_id = s.user_id " +
                         "SET u.name=?, u.description=? " +
                         "WHERE s.roll_no=?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, description);
            preparedStatement.setInt(3, rollNo);
            preparedStatement.executeUpdate();
        } finally {
            close(preparedStatement);
        }
    }

   
    private void close(AutoCloseable resource) {
        if (null != resource) {
            try {
                resource.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}