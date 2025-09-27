import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Createemployee {
    public static void create() {
        String url = "jdbc:mysql://localhost:3306/employeedetails";
        String username = "root";
        String password = "Pradeep#003";
        String query = "INSERT INTO employee  VALUES (?,?,?,?,?,?,?,?,?,?)";

        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement pst = con.prepareStatement(query)) {
        	
			System.out.println("enter empid:");
			int emp_id=sc.nextInt();
			sc.nextLine();
            
            System.out.print("Enter First Name: ");
            String firstName = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Job Title: ");
            String jobTitle = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); 

            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            String hireDateStr = sc.nextLine();
            Date hireDate = Date.valueOf(hireDateStr);

            System.out.print("Enter Status (Active/Inactive): ");
            String status = sc.nextLine();
            
            pst.setInt(1, emp_id);
            pst.setString(2, firstName);
            pst.setString(3, lastName);
            pst.setString(4, email);
            pst.setString(5, phone);
            pst.setString(6, department);
            pst.setString(7, jobTitle);
            pst.setDouble(8, salary);
            pst.setDate(9,hireDate);
            pst.setString(10, status);

            
            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee inserted successfully!");
            }

        } catch (Exception e) {
            System.out.println("Error inserting employee: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    public static void main(String[] args) {
        create();
    }
}
