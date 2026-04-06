import java.sql.*;

public class Registration {

    public static void registerCourse(int studentId, int courseId) throws Exception {
        Connection con = DBConnection.getConnection();

        // Check seats
        PreparedStatement ps1 = con.prepareStatement(
            "SELECT seats FROM courses WHERE course_id=?");
        ps1.setInt(1, courseId);
        ResultSet rs = ps1.executeQuery();

        if (rs.next() && rs.getInt("seats") > 0) {

            PreparedStatement ps2 = con.prepareStatement(
                "INSERT INTO registrations(student_id,course_id) VALUES(?,?)");
            ps2.setInt(1, studentId);
            ps2.setInt(2, courseId);
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement(
                "UPDATE courses SET seats=seats-1 WHERE course_id=?");
            ps3.setInt(1, courseId);
            ps3.executeUpdate();

            System.out.println("Course Registered!");
        } else {
            System.out.println("No seats available!");
        }
    }
}