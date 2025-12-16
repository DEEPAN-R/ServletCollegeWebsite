package servlet.service;

import java.sql.*;
import java.util.*;
import jakarta.servlet.ServletContext;

public class StudentService {
	private final Connection connection;

    public StudentService(ServletContext context) {
        this.connection = (Connection) context.getAttribute("DBConnection");
    }

    public Map<String, Object> getStudentMarks(int userId) {
        Map<String, Object> marksData = new LinkedHashMap<>();

        String rollQuery = "SELECT roll_no FROM student WHERE user_id = ?";
        String marksQuery = """
            SELECT s.roll_no, u.name, m.subject_One, m.subject_Two, m.subject_Three, m.subject_Four, m.total
            FROM student s
            JOIN users u ON s.user_id = u.user_id
            JOIN marks m ON s.roll_no = m.roll_no
            WHERE s.roll_no = ?
        """;

        PreparedStatement preparedStatementRoll = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSetRoll = null;
        ResultSet resultSet = null;

        try {
        	preparedStatementRoll = connection.prepareStatement(rollQuery);
        	preparedStatementRoll.setInt(1, userId);
        	resultSetRoll = preparedStatementRoll.executeQuery();

            if (resultSetRoll.next()) {
                int rollNo = resultSetRoll.getInt("roll_no");

                preparedStatement = connection.prepareStatement(marksQuery);
                preparedStatement.setInt(1, rollNo);
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    marksData.put("roll_no", resultSet.getInt("roll_no"));
                    marksData.put("name", resultSet.getString("name"));
                    marksData.put("subject1", resultSet.getInt("subject_One"));
                    marksData.put("subject2", resultSet.getInt("subject_Two"));
                    marksData.put("subject3", resultSet.getInt("subject_Three"));
                    marksData.put("subject4", resultSet.getInt("subject_Four"));
                    int total = resultSet.getInt("subject_One") + resultSet.getInt("subject_Two") +
                    		resultSet.getInt("subject_Three") + resultSet.getInt("subject_Four");
                    marksData.put("total", total);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(resultSetRoll);
            close(preparedStatement);
            close(preparedStatementRoll);
        }

        return marksData;
    }

    
    public Map<String, Object> getStudentProfile(int userId) {
        Map<String, Object> profileData = new LinkedHashMap<>();

        String rollQuery = "SELECT roll_no FROM student WHERE user_id = ?";
        String profileQuery = "SELECT name, dob, email, address, description FROM users WHERE user_id = ?";

        PreparedStatement preparedStatementRoll = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSetRoll = null;
        ResultSet resultSet = null;

        try {
        	preparedStatementRoll = connection.prepareStatement(rollQuery);
        	preparedStatementRoll.setInt(1, userId);
        	resultSetRoll = preparedStatementRoll.executeQuery();
            if (resultSetRoll.next()) {
                int rollNo = resultSetRoll.getInt("roll_no");
                profileData.put("roll_no", rollNo);
            }

            preparedStatement = connection.prepareStatement(profileQuery);
            preparedStatement.setInt(1, userId);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                profileData.put("name", resultSet.getString("name"));
                profileData.put("dob", resultSet.getDate("dob"));
                profileData.put("email", resultSet.getString("email"));
                profileData.put("address", resultSet.getString("address"));
                profileData.put("description", resultSet.getString("description"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(resultSet);
            close(resultSetRoll);
            close(preparedStatement);
            close(preparedStatementRoll);
        }

        return profileData;
    }

    /**
     * ✅ Fetch student timetable (Monday–Saturday)
     */
    public List<Map<String, String>> getStudentTimetable() {
        List<Map<String, String>> timetableList = new ArrayList<>();

        String sql = "SELECT * FROM timetable ORDER BY FIELD(day_name, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday')";
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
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

    /**
     * 🧹 Helper method to safely close resources
     */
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
