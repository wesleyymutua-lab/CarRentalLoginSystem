import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 OOP 2 Assignment
 Car Rental System Login Module
*/

class User {

    // Encapsulated Login data
    private String username = "wesley"; //default username
    private String password = "password1234"; //default password

    // validate login credentials
    public boolean validate(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }
}

public class CarRentalLoginSystem extends JFrame implements ActionListener {

    //GUI components
    private JTextField usernameinput;
    //user input for username
    private JPasswordField passwordinput;
    //user input for password
    private JButton loginButton;
// user is only allowed 3 trials before being locked out
    private int attempts = 3;

    // Creating User object
    private User user = new User();

    public CarRentalLoginSystem() {

        setTitle("Car Rental System Login");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(4,2,7,9));

        //Username input
        add(new JLabel("Username:"));
        usernameinput = new JTextField();
        add(usernameinput);

        //Password input
        add(new JLabel("Password:"));
        passwordinput = new JPasswordField(); // Masks password automatically
        add(passwordinput);

        //Login button
        loginButton = new JButton("login");
        loginButton.addActionListener(this);

        add(new JLabel()); // spacer
        add(loginButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = usernameinput.getText();
        String password = new String(passwordinput.getPassword());

        // Wrong password / Login
        if(user.validate(username, password)){

            JOptionPane.showMessageDialog(this,
                    "Login Successful!\nWelcome to the Car Rental System.");

            // Reset attempts after success
            attempts = 3;

        } else {
            attempts--;
            if(attempts > 0){

                JOptionPane.showMessageDialog(this,
                        "Wrongg username or password.\nAttempts Remaining: " + attempts,
                        "Login Failed",
                        JOptionPane.WARNING_MESSAGE);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Account Locked!Too many failed attempts.",
                        "LOCKED",
                        JOptionPane.ERROR_MESSAGE);

                loginButton.setEnabled(false);
            }
        }

        // Clear inputs after each try
        usernameinput.setText("");
        passwordinput.setText("");
    }

    public static void main(String[] args) {

        // Run GUI safely
        SwingUtilities.invokeLater(() -> new CarRentalLoginSystem());
    }
}