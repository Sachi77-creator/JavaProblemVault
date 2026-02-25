import java.awt.*;
import java.awt.event.*;

public class Awt {
    public static void main(String args[]) {
        Frame frame = new Frame("Email Generator");
        frame.setLayout(new FlowLayout());
        frame.setSize(500, 300);
        frame.setVisible(true);

        Label fname = new Label("First Name:");
        Label lname = new Label("Last Name:");
        TextField t1 = new TextField("enter you trct",20);
        TextField t2 = new TextField(20);
        Button b = new Button("Generate Email");
        Label result = new Label("");

        // Add components properly
        frame.add(fname);
        frame.add(t1);
        frame.add(lname);
        frame.add(t2);
        frame.add(b);
        frame.add(result);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String first = t1.getText().trim();
                String last = t2.getText().trim();

                if (first.isEmpty() || last.isEmpty()) {
                    showDialog(frame, "Both fields are required!");
                    return;
                }
                if (first.length() < 3) {
                    showDialog(frame, "First name must have at least 3 letters!");
                    return;
                }
                if (last.length() < 2) {
                    showDialog(frame, "Last name must have at least 2 letters!");
                    return;
                }

                String email = first.substring(0, 3).toLowerCase() +
                               last.substring(last.length() - 2).toLowerCase() +
                               "@example.com";

                showDialog(frame, "Generated Email: " + email);
                result.setText("Email: " + email);
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                frame.dispose();
                System.exit(0);
            }
        });

    }

    private static void showDialog(Frame parent, String msg) {
        Dialog d = new Dialog(parent, "Message", true);
        d.setLayout(new FlowLayout());
        d.setSize(300, 150);
            

        Label l = new Label(msg);
        Button ok = new Button("OK");

        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.setVisible(false);
            }
        });
        d.add(l);
        d.add(ok);
        d.setVisible(true);
    }
}
