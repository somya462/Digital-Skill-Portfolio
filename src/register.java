import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class register {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        try {

            Connection con = database_connection.connect();

            String query =
            "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1,name);
            ps.setString(2,email);
            ps.setString(3,password);

            ps.executeUpdate();

            System.out.println("Registration Successful");

        }

        catch(Exception e){

            System.out.println(e);
        }

    }
}