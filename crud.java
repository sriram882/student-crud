import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/test";
    static final String USER = "root";
    static final String PASS = "password";

    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Insert  2.Display  3.Update  4.Delete  5.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1: // INSERT
                    System.out.print("Enter ID Name Age: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    int age = sc.nextInt();

                    PreparedStatement ps1 = con.prepareStatement(
                        "INSERT INTO Student VALUES (?, ?, ?)");
                    ps1.setInt(1, id);
                    ps1.setString(2, name);
                    ps1.setInt(3, age);
                    ps1.executeUpdate();
                    System.out.println("Inserted!");
                    break;

                case 2: // DISPLAY
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM Student");

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("age"));
                    }
                    break;

                case 3: // UPDATE
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter new Name and Age: ");
                    String newName = sc.next();
                    int newAge = sc.nextInt();

                    PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE Student SET name=?, age=? WHERE id=?");
                    ps2.setString(1, newName);
                    ps2.setInt(2, newAge);
                    ps2.setInt(3, uid);
                    ps2.executeUpdate();
                    System.out.println("Updated!");
                    break;

                case 4: // DELETE
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    PreparedStatement ps3 = con.prepareStatement(
                        "DELETE FROM Student WHERE id=?");
                    ps3.setInt(1, did);
                    ps3.executeUpdate();
                    System.out.println("Deleted!");
                    break;

                case 5:
                    con.close();
                    System.exit(0);
            }
        }
    }
}