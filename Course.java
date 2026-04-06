import java.sql.*;

public class Course {

    public static void addCourse(String name, String instructor, int seats) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO courses(course_name,instructor,seats) VALUES(?,?,?)");
        ps.setString(1, name);
        ps.setString(2, instructor);
        ps.setInt(3, seats);
        ps.executeUpdate();
        System.out.println("Course Added!");
    }

    public static void viewCourses() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM courses");

        while (rs.next()) {
            System.out.println(
                rs.getInt("course_id") + " | " +
                rs.getString("course_name") + " | " +
                rs.getString("instructor") + " | Seats: " +
                rs.getInt("seats"));
        }
    }
}