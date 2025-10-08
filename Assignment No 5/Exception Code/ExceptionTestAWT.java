import java.awt.*;
import java.awt.event.*;

public class ExceptionTestAWT extends Frame implements ActionListener {
    Label nameLabel, passLabel, msgLabel;
    TextField nameField, passField;
    Button loginBtn, resetBtn;

    public ExceptionTestAWT() {
        // Frame settings
        setTitle("Login Page");
        setSize(400, 300);
        setLayout(null);
        setBackground(new Color(30, 30, 30)); // Dark background

        // Name Label
        nameLabel = new Label("Enter Your Name:");
        nameLabel.setBounds(50, 70, 120, 30);
        nameLabel.setForeground(Color.WHITE);
        add(nameLabel);

        // Name Input
        nameField = new TextField();
        nameField.setBounds(180, 70, 150, 30);
        add(nameField);

        // Password Label
        passLabel = new Label("Enter Password:");
        passLabel.setBounds(50, 120, 120, 30);
        passLabel.setForeground(Color.WHITE);
        add(passLabel);

        // Password Input
        passField = new TextField();
        passField.setBounds(180, 120, 150, 30);
        passField.setEchoChar('*'); // hide password input
        add(passField);

        // Login Button
        loginBtn = new Button("Login");
        loginBtn.setBounds(100, 180, 80, 30);
        loginBtn.setBackground(new Color(0, 150, 0)); // Green button
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(this);
        add(loginBtn);

        // Reset Button
        resetBtn = new Button("Reset");
        resetBtn.setBounds(200, 180, 80, 30);
        resetBtn.setBackground(new Color(200, 0, 0)); // Red button
        resetBtn.setForeground(Color.WHITE);
        resetBtn.addActionListener(this);
        add(resetBtn);

        // Message Label
        msgLabel = new Label("");
        msgLabel.setBounds(50, 230, 300, 30);
        msgLabel.setForeground(Color.YELLOW);
        add(msgLabel);

        // Close on window button
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == loginBtn) {
            try {
                String name = nameField.getText();
                String passText = passField.getText();

                if (name.isEmpty() || passText.isEmpty()) {
                    throw new Exception("All fields are required!");
                }

                int pass = Integer.parseInt(passText); // may throw NumberFormatException

                if (pass < 1000) {
                    throw new Exception("Password must be at least 4 digits!");
                }

                msgLabel.setText("✅ Login Successful: " + name);
                msgLabel.setForeground(Color.GREEN);

            } catch (NumberFormatException nfe) {
                msgLabel.setText("❌ Password must be a number!");
                msgLabel.setForeground(Color.RED);
            } catch (Exception e) {
                msgLabel.setText("❌ " + e.getMessage());
                msgLabel.setForeground(Color.RED);
            }
        } else if (ae.getSource() == resetBtn) {
            nameField.setText("");
            passField.setText("");
            msgLabel.setText("");
        }
    }

    public static void main(String[] args) {
        new ExceptionTestAWT();
    }
}
