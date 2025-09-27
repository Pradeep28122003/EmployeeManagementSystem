import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Updateemployee {

    public static void update() throws Exception {
        String url = "jdbc:mysql://localhost:3306/employeedetails";
        String user = "root";
        String password = "Pradeep#003";

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID to update: ");
            int emp_id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new First Name: ");
            String firstName = sc.nextLine();

            String query = "UPDATE employee SET first_name = ? WHERE emp_id = ?";

            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement pst = con.prepareStatement(query)) {

                pst.setString(1, firstName);
                pst.setInt(2, emp_id);

                int column = pst.executeUpdate();
                if (column > 0) {
                    System.out.println("Employee updated successfully!");
                } else {
                    System.out.println("No employee found with ID: " + emp_id);
                }

            } catch (Exception e) {
                System.out.println("Error updating employee:");
                e.printStackTrace(); 
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct values.");
        } finally {
            sc.close();
        }
    }

    public static void main(String[] args)throws Exception {
        update();
    }
}
