import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Getemployee {

    public static void get() {
        String url = "jdbc:mysql://localhost:3306/employeedetails";
        String username = "root";
        String password = "Pradeep#003";

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID to fetch details: ");
            int emp_id = sc.nextInt();

            String query = "SELECT * FROM employee WHERE emp_id = ?";

            try (Connection con = DriverManager.getConnection(url, username, password);
                 PreparedStatement pst = con.prepareStatement(query)) {

                pst.setInt(1, emp_id);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    System.out.println("Employee ID: " + rs.getInt("emp_id"));
                    System.out.println("First Name: " + rs.getString("first_name"));
                    System.out.println("Last Name: " + rs.getString("last_name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Department: " + rs.getString("department"));
                    System.out.println("Job Title: " + rs.getString("job_title"));
                    System.out.println("Salary: " + rs.getDouble("salary"));
                    System.out.println("Hire Date: " + rs.getDate("hire_date"));
                    System.out.println("Status: " + rs.getString("status"));
                } else {
                    System.out.println("No employee found with ID: " + emp_id);
                }

            } catch (Exception e) {
                System.out.println("Error fetching employee details:");
                e.printStackTrace();  
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid employee ID.");
        } finally {
            sc.close();
        }
    }

    public static void main(String[] args) {
        get();
    }
}
