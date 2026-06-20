import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardGUI extends JFrame implements ActionListener {

    JLabel title;
    JButton profileButton, certificateButton, skillsButton, portfolioButton, logoutButton;

    DashboardGUI() {
        setTitle("Digital Skill Portfolio");
        setSize(450, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        title = new JLabel("Digital Skill Portfolio");
        title.setBounds(100, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        profileButton = new JButton("View Profile");
        profileButton.setBounds(120, 80, 180, 30);

        certificateButton = new JButton("Add Certificate");
        certificateButton.setBounds(120, 130, 180, 30);

        skillsButton = new JButton("View Skills");
        skillsButton.setBounds(120, 180, 180, 30);

        portfolioButton = new JButton("Generate Portfolio");
        portfolioButton.setBounds(120, 230, 180, 30);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(120, 280, 180, 30);

        profileButton.addActionListener(this);
        certificateButton.addActionListener(this);
        skillsButton.addActionListener(this);
        portfolioButton.addActionListener(this);
        logoutButton.addActionListener(this);

        add(title);
        add(profileButton);
        add(certificateButton);
        add(skillsButton);
        add(portfolioButton);
        add(logoutButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == profileButton) {
            showProfile();
        } 
        else if (e.getSource() == certificateButton) {
            String course = JOptionPane.showInputDialog(this, "Enter Course Name:");
            String platform = JOptionPane.showInputDialog(this, "Enter Platform:");

            if (course == null || platform == null || course.isEmpty() || platform.isEmpty()) return;

            try (Connection con = database_connection.connect()) {
                String query = "INSERT INTO certificates(user_id,course_name,platform) VALUES(?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(query)) {
                    ps.setInt(1, dashboard.currentUserId);
                    ps.setString(2, course);
                    ps.setString(3, platform);
                    ps.executeUpdate();
                }

                String skill = "";
                String lower = course.toLowerCase();
                if (lower.contains("java")) skill = "Java";
                else if (lower.contains("python")) skill = "Python";
                else if (lower.contains("sql")) skill = "SQL";
                else if (lower.contains("c++")) skill = "C++";
                else if (lower.contains("c programming")) skill = "C";
                else if (lower.contains("machine")) skill = "Machine Learning";

                if (!skill.equals("")) {
                    try (PreparedStatement check = con.prepareStatement("SELECT * FROM skills WHERE skill_name=? AND user_id=?")) {
                        check.setString(1, skill);
                        check.setInt(2, dashboard.currentUserId);
                        try (ResultSet rs = check.executeQuery()) {
                            if (rs.next()) {
                                int progress = rs.getInt("progress");
                                try (PreparedStatement update = con.prepareStatement("UPDATE skills SET progress=? WHERE skill_name=? AND user_id=?")) {
                                    update.setInt(1, progress + 20);
                                    update.setString(2, skill);
                                    update.setInt(3, dashboard.currentUserId);
                                    update.executeUpdate();
                                }
                            } else {
                                try (PreparedStatement insert = con.prepareStatement("INSERT INTO skills(user_id,skill_name,progress) VALUES(?,?,?)")) {
                                    insert.setInt(1, dashboard.currentUserId);
                                    insert.setString(2, skill);
                                    insert.setInt(3, 20);
                                    insert.executeUpdate();
                                }
                            }
                        }
                    }
                }
                JOptionPane.showMessageDialog(this, "Certificate Added Successfully");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        } 
        else if (e.getSource() == skillsButton) {
            showSkills();
        } 
        else if (e.getSource() == portfolioButton) {
            dashboard.generatePortfolio();
            JOptionPane.showMessageDialog(this, "Portfolio Generated");
        } 
        else if (e.getSource() == logoutButton) {
            dispose();
            new LoginGUI();
        }
    }

    public void showProfile() {
        try (Connection con = database_connection.connect();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE id=?")) {
            ps.setInt(1, dashboard.currentUserId);
            try (ResultSet rs = ps.executeQuery()) {
                String data = "";
                if (rs.next()) {
                    data += "Name : " + rs.getString("name") + "\n";
                    data += "Email : " + rs.getString("email");
                }
                JOptionPane.showMessageDialog(this, data, "Profile", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public void showSkills() {
        try (Connection con = database_connection.connect();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM skills WHERE user_id=?")) {
            ps.setInt(1, dashboard.currentUserId);
            try (ResultSet rs = ps.executeQuery()) {
                StringBuilder skills = new StringBuilder();
                while (rs.next()) {
                    skills.append(rs.getString("skill_name")).append(" : ").append(rs.getInt("progress")).append("%\n");
                }
                String result = skills.toString().isEmpty() ? "No skills added yet." : skills.toString();
                JOptionPane.showMessageDialog(this, result, "Skills", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new DashboardGUI();
    }
}