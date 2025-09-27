import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Deleteemployee {

    public static void delete() {
        String url = "jdbc:mysql://localhost:3306/employeedetails";
        String user = "root";
        String password = "Pradeep#003";

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID to delete: ");
            int emp_id = sc.nextInt();

            String query = "DELETE FROM employee WHERE emp_id = ?";

            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement pst = con.prepareStatement(query)) {

                pst.setInt(1, emp_id);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    System.out.println("Employee deleted successfully!");
                } else {
                    System.out.println("No employee found with ID: " + emp_id);
                }

            
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid employee ID.");
        } finally {
            sc.close();
        }
    }

    public static void main(String[] args) {
        delete();
    }
}
