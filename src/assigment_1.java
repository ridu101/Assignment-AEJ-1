import java.sql.*;

public class assigment_1 {

    // Database Information
    static final String URL = "jdbc:mysql://localhost:3307/student_result_db";
    static final String USER = "root";
    static final String PASSWORD = "ridu150752@R";

    // Display All Students
    public static void displayStudents() {

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // SQL Query
            try ( // Create Connection
                    Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
                // SQL Query
                String query = "SELECT * FROM students";
                
                // Execute Query
                try ( // Create Statement
                        Statement st = con.createStatement()) {
                    // Execute Query
                    ResultSet rs = st.executeQuery(query);
                    
                    System.out.println("\n========== STUDENT RESULT SYSTEM ==========\n");
                    
                    while (rs.next()) {
                        
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        int sub1 = rs.getInt("sub1");
                        int sub2 = rs.getInt("sub2");
                        int sub3 = rs.getInt("sub3");
                        int total = rs.getInt("total");
                        String grade = rs.getString("grade");
                        
                        System.out.println("Student ID   : " + id);
                        System.out.println("Student Name : " + name);
                        System.out.println("Subject 1    : " + sub1);
                        System.out.println("Subject 2    : " + sub2);
                        System.out.println("Subject 3    : " + sub3);
                        System.out.println("Total Marks  : " + total);
                        System.out.println("Grade        : " + grade);
                        
                        System.out.println("-----------------------------------");
                    }
                    
                    // Close Connection
                    rs.close();
                }
            }

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error: " + e);

        }
    }

    public static void main(String[] args) {

        // Call Method
        displayStudents();
    }
}