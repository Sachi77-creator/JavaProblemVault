import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import java.util.List;

/**
 * AttendanceManager
 * Single-file Swing + JDBC app to manage attendance per subject with a MySQL database.
 *
 * Changes from previous version:
 * - Added percentage against total hours (displayed mid-left)
 * - Added a top-right cross button on each subject panel to delete the subject
 * - Fixed calculation for hours needed to reach 75% (solves inequality for future classes)
 * - Added a simple dark theme
 *
 * Configure DB connection constants below.
 */
public class AttendanceManager extends JFrame {
    // ========== CONFIGURE THESE ==========
    private static final String DB_URL = "jdbc:mysql://localhost:3306/employee_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Hari_55_";
    // =====================================

    private Connection conn;

    private JPanel subjectsListPanel; // container where subject panels are added
    private JTextField subjectNameField;
    private JTextField totalHoursField;
    private JButton addSubjectButton;

    // Dark theme colors
    private final Color BG = new Color(34, 37, 41);
    private final Color PANEL_BG = new Color(44, 47, 51);
    private final Color FORE = Color.WHITE;
    private final Color ACCENT = new Color(72, 133, 237);

    public AttendanceManager() {
        setTitle("Attendance Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 650);
        setLocationRelativeTo(null);

        // Apply dark base to root pane
        getContentPane().setBackground(BG);

        initDb();
        initUI();
        loadSubjects();
    }

    // ---------- DB setup ----------
    private void initDb() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            createDatabaseAndTableIfNotExists();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Database connection failed: " + ex.getMessage(),
                    "DB Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    private void createDatabaseAndTableIfNotExists() throws SQLException {
        String createDb = "CREATE DATABASE IF NOT EXISTS StudentDB";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(createDb);
        }
        conn.setCatalog("StudentDB");

        String sql = "CREATE TABLE IF NOT EXISTS Attendance (" +
                "subject_name VARCHAR(100) NOT NULL," +
                "total_hours INT NOT NULL," +
                "total_held INT NOT NULL," +
                "attended INT NOT NULL," +
                "absent INT NOT NULL," +
                "percentage FLOAT," +
                "PRIMARY KEY (subject_name)" +
                ")";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    // ---------- UI ----------
    private void initUI() {
        JPanel main = new JPanel(new BorderLayout(8, 8));
        main.setBorder(new EmptyBorder(10, 10, 10, 10));
        main.setBackground(BG);
        setContentPane(main);

        // Top panel: add subject inputs
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        topPanel.setBackground(PANEL_BG);
        topPanel.setBorder(new EmptyBorder(8, 8, 8, 8));

        JLabel lblSub = new JLabel("Subject name:");
        lblSub.setForeground(FORE);
        topPanel.add(lblSub);
        subjectNameField = new JTextField(18);
        subjectNameField.setBackground(Color.WHITE);
        topPanel.add(subjectNameField);

        JLabel lblTotal = new JLabel("Total hours:");
        lblTotal.setForeground(FORE);
        topPanel.add(lblTotal);
        totalHoursField = new JTextField(6);
        totalHoursField.setBackground(Color.WHITE);
        topPanel.add(totalHoursField);

        addSubjectButton = new JButton("Add Subject");
        addSubjectButton.setBackground(ACCENT);
        addSubjectButton.setForeground(FORE);
        addSubjectButton.setFocusPainted(false);
        topPanel.add(addSubjectButton);

        addSubjectButton.addActionListener(e -> onAddSubject());

        main.add(topPanel, BorderLayout.NORTH);

        // Center: scrollable list of subject panels
        subjectsListPanel = new JPanel();
        subjectsListPanel.setLayout(new BoxLayout(subjectsListPanel, BoxLayout.Y_AXIS));
        subjectsListPanel.setBackground(BG);

        JScrollPane scroll = new JScrollPane(subjectsListPanel);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBorder(null);
        main.add(scroll, BorderLayout.CENTER);
    }

    private void onAddSubject() {
        String name = subjectNameField.getText().trim();
        String totalStr = totalHoursField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter subject name.");
            return;
        }
        int total;
        try {
            total = Integer.parseInt(totalStr);
            if (total < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Total hours must be a non-negative integer.");
            return;
        }

        try {
            if (insertSubjectToDb(name, total)) {
                subjectNameField.setText("");
                totalHoursField.setText("");
                addSubjectPanel(loadSubjectFromDb(name));
            } else {
                JOptionPane.showMessageDialog(this, "Subject already exists. Choose a different name or update existing.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }

    // ---------- DB operations ----------
    private boolean insertSubjectToDb(String subjectName, int totalHours) throws SQLException {
        String check = "SELECT subject_name FROM Attendance WHERE subject_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(check)) {
            ps.setString(1, subjectName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return false; // exists
            }
        }

        String insert = "INSERT INTO Attendance (subject_name, total_hours, total_held, attended, absent, percentage) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insert)) {
            ps.setString(1, subjectName);
            ps.setInt(2, totalHours);
            ps.setInt(3, 0); // total_held
            ps.setInt(4, 0); // attended
            ps.setInt(5, 0); // absent
            ps.setFloat(6, 0f); // percentage
            ps.executeUpdate();
            return true;
        }
    }

    private Subject loadSubjectFromDb(String subjectName) throws SQLException {
        String q = "SELECT subject_name, total_hours, total_held, attended, absent, percentage FROM Attendance WHERE subject_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, subjectName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Subject(
                            rs.getString("subject_name"),
                            rs.getInt("total_hours"),
                            rs.getInt("total_held"),
                            rs.getInt("attended"),
                            rs.getInt("absent"),
                            rs.getFloat("percentage")
                    );
                } else {
                    return null;
                }
            }
        }
    }

    private List<Subject> loadAllSubjectsFromDb() throws SQLException {
        List<Subject> list = new ArrayList<>();
        String q = "SELECT subject_name, total_hours, total_held, attended, absent, percentage FROM Attendance ORDER BY subject_name";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(q)) {
            while (rs.next()) {
                list.add(new Subject(
                        rs.getString("subject_name"),
                        rs.getInt("total_hours"),
                        rs.getInt("total_held"),
                        rs.getInt("attended"),
                        rs.getInt("absent"),
                        rs.getFloat("percentage")
                ));
            }
        }
        return list;
    }

    private void updateSubjectInDb(Subject s) throws SQLException {
        String upd = "UPDATE Attendance SET total_hours = ?, total_held = ?, attended = ?, absent = ?, percentage = ? WHERE subject_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(upd)) {
            ps.setInt(1, s.totalHours);
            ps.setInt(2, s.totalHeld);
            ps.setInt(3, s.attended);
            ps.setInt(4, s.absent);
            ps.setFloat(5, s.percentage);
            ps.setString(6, s.subjectName);
            ps.executeUpdate();
        }
    }

    private void deleteSubjectFromDb(String subjectName) throws SQLException {
        String d = "DELETE FROM Attendance WHERE subject_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(d)) {
            ps.setString(1, subjectName);
            ps.executeUpdate();
        }
    }

    // ---------- load & display ----------
    private void loadSubjects() {
        subjectsListPanel.removeAll();
        try {
            List<Subject> list = loadAllSubjectsFromDb();
            for (Subject s : list) {
                addSubjectPanel(s);
            }
            subjectsListPanel.revalidate();
            subjectsListPanel.repaint();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load subjects: " + ex.getMessage());
        }
    }

    private void addSubjectPanel(Subject s) {
        if (s == null) return;
        JPanel panel = buildSubjectPanel(s);
        subjectsListPanel.add(panel);
        subjectsListPanel.add(Box.createVerticalStrut(8));
        subjectsListPanel.revalidate();
        subjectsListPanel.repaint();
    }

    // ---------- UI for each subject ----------
    private JPanel buildSubjectPanel(Subject s) {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        outer.setBackground(PANEL_BG);

        // Top bar: subject name left, delete X at right
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(PANEL_BG);
        topBar.setBorder(new EmptyBorder(6, 8, 0, 6));

        JLabel nameLabel = new JLabel(s.subjectName);
        nameLabel.setFont(nameLabel.getFont().deriveFont(Font.BOLD, 16f));
        nameLabel.setForeground(FORE);
        topBar.add(nameLabel, BorderLayout.WEST);

        JButton deleteCross = new JButton("X");
        deleteCross.setFocusable(false);
        deleteCross.setBorderPainted(false);
        deleteCross.setContentAreaFilled(false);
        deleteCross.setForeground(Color.PINK);
        deleteCross.setToolTipText("Delete subject");
        topBar.add(deleteCross, BorderLayout.EAST);

        outer.add(topBar, BorderLayout.NORTH);

        // Main content: left stats, mid percentage vs total, right big percentage + buttons
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(PANEL_BG);
        center.setBorder(new EmptyBorder(6, 8, 8, 8));

        // Left: stats and message
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);

        JPanel stats = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        stats.setOpaque(false);

        JLabel attendedLabel = new JLabel("Attended: " + s.attended);
        attendedLabel.setForeground(FORE);
        JLabel absentLabel = new JLabel("Absent: " + s.absent);
        absentLabel.setForeground(FORE);
        JLabel totalHeldLabel = new JLabel("Held: " + s.totalHeld);
        totalHeldLabel.setForeground(FORE);
        JLabel totalHoursLabel = new JLabel("Planned: " + s.totalHours);
        totalHoursLabel.setForeground(FORE);

        stats.add(attendedLabel);
        stats.add(absentLabel);
        stats.add(totalHeldLabel);
        stats.add(totalHoursLabel);

        left.add(stats);

        JLabel messageLabel = new JLabel(computeMessage(s));
        messageLabel.setFont(messageLabel.getFont().deriveFont(Font.PLAIN, 12f));
        messageLabel.setForeground(FORE);
        left.add(messageLabel);

        center.add(left, BorderLayout.WEST);

        // Mid-left: percentage against total hours
        JPanel mid = new JPanel(new GridBagLayout());
        mid.setOpaque(false);
        JLabel pctTotalLabel = new JLabel();
        pctTotalLabel.setFont(pctTotalLabel.getFont().deriveFont(Font.BOLD, 20f));
        pctTotalLabel.setForeground(FORE);
        pctTotalLabel.setHorizontalAlignment(SwingConstants.CENTER);
        pctTotalLabel.setText(String.format("Total%%: %.1f%%", percentageAgainstTotal(s)));
        mid.add(pctTotalLabel);
        center.add(mid, BorderLayout.CENTER);

        // Right: big percentage (against held) and buttons
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(PANEL_BG);

        JLabel percLabel = new JLabel(String.format("%.1f%%", percentageAgainstHeld(s)), SwingConstants.CENTER);
        percLabel.setFont(percLabel.getFont().deriveFont(Font.BOLD, 40f));
        percLabel.setForeground(FORE);
        right.add(percLabel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        btnPanel.setOpaque(false);
        JButton tick = new JButton("\u2713"); // tick √
        tick.setToolTipText("Mark attended (add 1 to attended)");
        JButton wrong = new JButton("\u2717"); // wrong ×
        wrong.setToolTipText("Mark absent (add 1 to absent)");

        styleActionButton(tick);
        styleActionButton(wrong);

        btnPanel.add(tick);
        btnPanel.add(wrong);
        right.add(btnPanel, BorderLayout.SOUTH);

        center.add(right, BorderLayout.EAST);

        outer.add(center, BorderLayout.CENTER);

        // Actions for tick/wrong
        tick.addActionListener(e -> {
            s.attended += 1;
            s.totalHeld = s.attended + s.absent;
            s.percentage = percentageAgainstHeld(s);
            try {
                updateSubjectInDb(s);
                // update UI labels
                attendedLabel.setText("Attended: " + s.attended);
                totalHeldLabel.setText("Held: " + s.totalHeld);
                percLabel.setText(String.format("%.1f%%", s.percentage));
                pctTotalLabel.setText(String.format("Total%%: %.1f%%", percentageAgainstTotal(s)));
                messageLabel.setText(computeMessage(s));
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "DB update failed: " + ex.getMessage());
            }
        });

        wrong.addActionListener(e -> {
            s.absent += 1;
            s.totalHeld = s.attended + s.absent;
            s.percentage = percentageAgainstHeld(s);
            try {
                updateSubjectInDb(s);
                absentLabel.setText("Absent: " + s.absent);
                totalHeldLabel.setText("Held: " + s.totalHeld);
                percLabel.setText(String.format("%.1f%%", s.percentage));
                pctTotalLabel.setText(String.format("Total%%: %.1f%%", percentageAgainstTotal(s)));
                messageLabel.setText(computeMessage(s));
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "DB update failed: " + ex.getMessage());
            }
        });

        // Delete cross action
        deleteCross.addActionListener(ae -> {
            int r = JOptionPane.showConfirmDialog(AttendanceManager.this,
                    "Delete subject " + s.subjectName + " ?",
                    "Confirm delete", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                try {
                    deleteSubjectFromDb(s.subjectName);
                    subjectsListPanel.remove(outer);
                    subjectsListPanel.revalidate();
                    subjectsListPanel.repaint();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AttendanceManager.this, "Delete failed: " + ex.getMessage());
                }
            }
        });

        return outer;
    }

    private void styleActionButton(JButton b) {
        b.setFocusable(false);
        b.setBackground(PANEL_BG);
        b.setForeground(FORE);
        b.setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }

    // ---------- Utilities ----------
    private float percentageAgainstHeld(Subject s) {
        if (s.totalHeld == 0) return 0f;
        return (float) s.attended * 100f / (float) s.totalHeld;
    }

    private float percentageAgainstTotal(Subject s) {
        if (s.totalHours == 0) return 0f;
        return (float) s.attended * 100f / (float) s.totalHours;
    }

    /**
     * Compute message about ahead/need using correct math:
     * - If totalHeld == 0 -> "No classes held yet"
     * - To reach 75% in future classes we need minimal integer k >= 0 s.t. (A+k)/(T+k) >= 0.75
     *   Solving gives k >= 3*T - 4*A. So needed = max(0, ceil(3*T - 4*A)).
     * - If already >=75% compute how many future absences allowed while staying >=75%:
     *   Solve for x: A/(T+x) >= 0.75 -> x <= (4*A - 3*T)/3. Allowed = floor((4*A - 3*T)/3).
     */
    private String computeMessage(Subject s) {
        if (s.totalHeld == 0) return "No classes held yet.";
        int A = s.attended;
        int T = s.totalHeld;
        float perc = percentageAgainstHeld(s);
        if (perc >= 75.0f) {
            // how many more hours can be missed while still >=75%
            double allowedD = (4.0 * A - 3.0 * T) / 3.0;
            int allowed = (int) Math.floor(allowedD);
            if (allowed < 0) allowed = 0;
            return "Ahead of 75% by allowing " + allowed + " more absence(s).";
        } else {
            // minimal k >= 0 such that (A+k)/(T+k) >= 0.75 -> k >= 3T - 4A
            int need = 3 * T - 4 * A; // exact integer threshold
            if (need < 0) need = 0;
            return "Needs to attend " + need + " more hour(s) to reach 75% (if all future classes attended).";
        }
    }

    // ---------- Subject model ----------
    private static class Subject {
        String subjectName;
        int totalHours;  // originally planned total hours
        int totalHeld;   // attended + absent
        int attended;
        int absent;
        float percentage; // against held

        Subject(String subjectName, int totalHours, int totalHeld, int attended, int absent, float percentage) {
            this.subjectName = subjectName;
            this.totalHours = totalHours;
            this.totalHeld = totalHeld;
            this.attended = attended;
            this.absent = absent;
            this.percentage = percentage;
        }
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AttendanceManager app = new AttendanceManager();
            app.setVisible(true);
        });
    }
}
