import java.util.*;
import java.sql.*;

public class Main {

    static final int MAX_SUBJECTS = 4;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("+----------------------------------------------+");
            System.out.println("|   STUDENT COURSE REGISTRATION SYSTEM          |");
            System.out.println("+----------------------------------------------+");
            System.out.println("| 1. Student Login                              |");
            System.out.println("| 2. Exit                                       |");
            System.out.println("+----------------------------------------------+");
            System.out.print("Select option >> ");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                studentLogin(sc);
            } else if (choice == 2) {
                System.out.println("Exiting system...");
                break;
            } else {
                System.out.println("Invalid choice\n");
            }
        }
    }

    private static void studentLogin(Scanner sc) {

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("\nLogin successful. Welcome!\n");

        registerCourses(sc, email);
    }

    private static void registerCourses(Scanner sc, String email) {

        String[] subjects = {
                "Java Programming",
                "Database Management Systems",
                "Operating Systems",
                "Computer Networks",
                "Software Engineering"
        };

        System.out.println("Available Subjects:");
        for (int i = 0; i < subjects.length; i++) {
            System.out.println((i + 1) + ". " + subjects[i]);
        }

        System.out.print("\nSelect subjects (comma separated, max 4): ");
        String input = sc.nextLine();

        String[] selectedIndexes = input.split(",");
        if (selectedIndexes.length > MAX_SUBJECTS) {
            System.out.println("Error: You can select maximum 4 subjects only.");
            return;
        }

        List<String> selectedSubjects = new ArrayList<>();

        for (String idx : selectedIndexes) {
            int index = Integer.parseInt(idx.trim()) - 1;
            if (index < 0 || index >= subjects.length) {
                System.out.println("Invalid subject selection.");
                return;
            }
            selectedSubjects.add(subjects[index]);
        }

        saveToDatabase(email, selectedSubjects);

        System.out.println("\nCourse Registered Successfully ✅");
        System.out.println("Registered Subjects:");
        for (String sub : selectedSubjects) {
            System.out.println("- " + sub);
        }
        System.out.println();
    }

    private static void saveToDatabase(String email, List<String> subjects) {

        String url = "jdbc:mysql://localhost:3306/course_registration_db";
        String user = "root";
        String password = "Mahanth!@#$%^&*";

        String sql = "INSERT INTO course_registration (email, subject) VALUES (?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement ps = con.prepareStatement(sql);

            for (String subject : subjects) {
                ps.setString(1, email);
                ps.setString(2, subject);
                ps.executeUpdate();
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}