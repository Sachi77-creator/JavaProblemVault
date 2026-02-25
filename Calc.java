import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Calc extends JFrame implements ActionListener, KeyListener, MouseListener {
      JLabel lblTitle, lblDays, lblFine, lblResult;
    JTextField txtDays, txtFine;
    JRadioButton rbUG, rbPG, rbScholar, rbFaculty;
    JButton btnCalculate, btnClear;
    JPanel panelTop, panelCenter;
    ButtonGroup userGroup;
    public Calc() {
        setTitle("Library Fine Calculator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        panelTop = new JPanel();
        panelTop.setLayout(new GridLayout(5, 1, 5, 5));
        panelTop.setBackground(new Color(220, 240, 255));
        lblTitle = new JLabel("Library Fine Calculator", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        rbUG = new JRadioButton("UG Student");
        rbPG = new JRadioButton("PG Student");
        rbScholar = new JRadioButton("Scholar");
        rbFaculty = new JRadioButton("Faculty Member");
        userGroup = new ButtonGroup();
        userGroup.add(rbUG);
        userGroup.add(rbPG);
        userGroup.add(rbScholar);
        userGroup.add(rbFaculty);
        panelTop.add(lblTitle);
        panelTop.add(rbUG);
        panelTop.add(rbPG);
        panelTop.add(rbScholar);
        panelTop.add(rbFaculty);
        panelCenter = new JPanel();
        panelCenter.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelCenter.setBackground(new Color(235, 255, 235));
        lblDays = new JLabel("Enter number of days book kept:");
        txtDays = new JTextField(10);
        txtFine = new JTextField(10);
        txtFine.setEditable(false);
        btnCalculate = new JButton("Calculate Fine");
        btnClear = new JButton("Clear");
        lblFine = new JLabel("Fine Amount:");
        lblResult = new JLabel("");
        panelCenter.add(lblDays);
        panelCenter.add(txtDays);
        panelCenter.add(lblFine);
        panelCenter.add(txtFine);
        panelCenter.add(btnCalculate);
        panelCenter.add(btnClear);
        panelCenter.add(lblResult);
        add(panelTop, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        btnCalculate.addActionListener(this);
        btnClear.addActionListener(this);
        txtDays.addKeyListener(this);
        addMouseListener(this);
        setVisible(true);
    }
    public int calculateFine(String userType, int days) {
        int fine = 0;

        switch (userType) {
            case "UG":
                if (days <= 15)
                    fine = 0;
                else if (days <= 20)
                    fine = (days - 15) * 5;
                else
                    fine = (5 * 5) + ((days - 20) * 10);
                break;

            case "PG":
            case "Scholar":
                if (days <= 30)
                    fine = 0;
                else if (days <= 35)
                    fine = (days - 30) * 5;
                else
                    fine = (5 * 5) + ((days - 35) * 10);
                break;

            case "Faculty":
                if (days <= 90)
                    fine = 0;
                else
                    fine = (days - 90) * 10;
                break;
        }
        return fine;
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalculate) {
            try {
                int days = Integer.parseInt(txtDays.getText());
                String type = "";
                if (rbUG.isSelected()) type = "UG";
                else if (rbPG.isSelected()) type = "PG";
                else if (rbScholar.isSelected()) type = "Scholar";
                else if (rbFaculty.isSelected()) type = "Faculty";

                if (type.equals("")) {
                    JOptionPane.showMessageDialog(this, "Please select a user type!");
                    return;
                }
                int fine = calculateFine(type, days);
                txtFine.setText("₹" + fine);
                lblResult.setText("Fine calculated successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid number of days!");
            }
        }

        if (e.getSource() == btnClear) {
            userGroup.clearSelection();
            txtDays.setText("");
            txtFine.setText("");
            lblResult.setText("");
        }
    }
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if (!Character.isDigit(c)) {
            e.consume();
            lblResult.setText("Only digits allowed!");
        } else {
            lblResult.setText("");
        }
    }
    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
    public void mouseClicked(MouseEvent e) {
        lblResult.setText("Mouse clicked at (" + e.getX() + "," + e.getY() + ")");
    }
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {
        lblResult.setText("Mouse entered window!");
    }
    public void mouseExited(MouseEvent e) {
        lblResult.setText("Mouse exited window!");
    }
    public static void main(String[] args) {
        new Calc();
    }
}
