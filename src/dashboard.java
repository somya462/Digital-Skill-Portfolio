import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.io.FileWriter;

public class dashboard {

    public static String currentUserEmail = "";
    public static int currentUserId = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Quick console login simulation so currentUserId isn't 0
        System.out.print("Console Session Email Login: ");
        currentUserEmail = sc.nextLine();

        try (Connection con = database_connection.connect()) {
            PreparedStatement ps = con.prepareStatement("SELECT id FROM users WHERE email=?");
            ps.setString(1, currentUserEmail);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                currentUserId = rs.getInt("id");
            } else {
                System.out.println("User profile not found. Exiting.");
                return;
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        int choice;
        do {
            System.out.println("\nDigital Skill Portfolio");
            System.out.println("1. View Profile");
            System.out.println("2. Add Certificate");
            System.out.println("3. View Skills");
            System.out.println("4. Generate Portfolio");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

           switch(choice) {
            case 1:
                viewProfile();
                break;
            case 2:
                addCertificate(sc);
                break;
            case 3:
                viewSkills();
                break;
            case 4:
                generatePortfolio();
                break;
            case 5:
                System.out.println("Logged Out");
                break;
            default:
                System.out.println("Invalid Choice");
           }
        } while (choice != 5);
    }

    public static void viewProfile() {
        String query = "SELECT * FROM users WHERE id=?";
        try (Connection con = database_connection.connect();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, currentUserId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n PROFILE ");
                if (rs.next()) {
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void addCertificate(Scanner sc) {
        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();
        System.out.print("Enter Platform: ");
        String platform = sc.nextLine();

        try (Connection con = database_connection.connect()) {
            String query = "INSERT INTO certificates(user_id,course_name,platform) VALUES(?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setInt(1, currentUserId);
                ps.setString(2, course);
                ps.setString(3, platform);
                ps.executeUpdate();
            }

            String skill = "";
            String lowerCourse = course.toLowerCase();
            if (lowerCourse.contains("java")) skill = "Java";
            else if (lowerCourse.contains("python")) skill = "Python";
            else if (lowerCourse.contains("sql")) skill = "SQL";
            else if (lowerCourse.contains("machine")) skill = "Machine Learning";
            else if (lowerCourse.contains("c++")) skill = "C++";
            else if (lowerCourse.contains("c programming") || lowerCourse.equals("c")) skill = "C";

            if (!skill.equals("")) {
                PreparedStatement check = con.prepareStatement("SELECT * FROM skills WHERE skill_name=? AND user_id=?");
                check.setString(1, skill);
                check.setInt(2, currentUserId);
                
                try (ResultSet rs = check.executeQuery()) {
                    if (rs.next()) {
                        int currentProgress = rs.getInt("progress");
                        PreparedStatement update = con.prepareStatement("UPDATE skills SET progress=? WHERE skill_name=? AND user_id=?");
                        update.setInt(1, currentProgress + 20);
                        update.setString(2, skill);
                        update.setInt(3, currentUserId);
                        update.executeUpdate();
                    } else {
                        PreparedStatement insert = con.prepareStatement("INSERT INTO skills(user_id,skill_name,progress) VALUES(?,?,?)");
                        insert.setInt(1, currentUserId);
                        insert.setString(2, skill);
                        insert.setInt(3, 20);
                        insert.executeUpdate();
                    }
                }
            }
            System.out.println("\nCertificate Added Successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewSkills() {
        try (Connection con = database_connection.connect();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM skills WHERE user_id=?")) {
            ps.setInt(1, currentUserId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nSkills");
                while (rs.next()) {
                    System.out.println(rs.getString("skill_name") + " : " + rs.getInt("progress") + "%");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void generatePortfolio() {
        try (Connection con = database_connection.connect();
             FileWriter fw = new FileWriter("portfolio_" + currentUserId + ".txt")) {

            fw.write("===== DIGITAL SKILL PASSPORT =====\n\n");

            PreparedStatement profile = con.prepareStatement("SELECT * FROM users WHERE id=?");
            profile.setInt(1, currentUserId);
            try (ResultSet user = profile.executeQuery()) {
                if (user.next()) {
                    fw.write("Name: " + user.getString("name") + "\n");
                    fw.write("Email: " + user.getString("email") + "\n\n");
                }
            }

            fw.write("Skills:\n");
            PreparedStatement ps1 = con.prepareStatement("SELECT * FROM skills WHERE user_id=?");
            ps1.setInt(1, currentUserId);
            try (ResultSet rs1 = ps1.executeQuery()) {
                while (rs1.next()) {
                    fw.write("- " + rs1.getString("skill_name") + " : " + rs1.getInt("progress") + "%\n");
                }
            }

            fw.write("\nCertificates:\n");
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM certificates WHERE user_id=?");
            ps2.setInt(1, currentUserId);
            try (ResultSet rs2 = ps2.executeQuery()) {
                while (rs2.next()) {
                    fw.write("- " + rs2.getString("course_name") + " (" + rs2.getString("platform") + ")\n");
                }
            }
            System.out.println("Portfolio Generated Successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}