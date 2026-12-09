
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentInsert {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Amin@123";

        String sql = "INSERT INTO students (student_name, email, department, marks) VALUES (?, ?, ?, ?)";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(sql);
            Scanner sc = new Scanner(System.in)
        ) {

            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student inserted successfully!");
                } else {
                    System.out.println("Student insertion failed!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
