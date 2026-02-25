import java.awt.*;
import java.awt.event.*;

public class Calculator{
    public Calculator() {
        Frame f = new Frame("Addition Calculator (GridLayout)");
        f.setSize(400, 300);
        f.setLayout(new GridLayout(4, 2, 10, 10)); // rows, cols, hgap, vgap

        // Components
        Label l1 = new Label("Enter Number 1:");
        TextField t1 = new TextField(10);
        Label l2 = new Label("Enter Number 2:");
        TextField t2 = new TextField(10);
        Label l3 = new Label("Result:");
        TextField t3 = new TextField(10);
        t3.setEditable(false);

        Button add = new Button("Add");
        Button clear = new Button("Clear");

        // Add components in order (GridLayout arranges automatically)
        f.add(l1); f.add(t1);
        f.add(l2); f.add(t2);
        f.add(l3); f.add(t3);
        f.add(add); f.add(clear);

        // Action for Add button
        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int n1 = Integer.parseInt(t1.getText());
                    int n2 = Integer.parseInt(t2.getText());
                    int sum = n1 + n2;
                    t3.setText(String.valueOf(sum));
                } catch (NumberFormatException ex) {
                    t3.setText("Invalid Input");
                }
            }
        });

        // Action for Clear button
        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
            }
        });

        // Window Listener to close frame properly
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose(); // closes the window safely
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
