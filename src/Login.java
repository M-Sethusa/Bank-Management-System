import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Login extends JFrame implements ActionListener {

    // Declaration
    JButton login, signUp, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;    // keeps user's input hidden. e.g. passwords/pins

    Login() {
        setTitle("AUTOMATED TELLER MACHINE");

        setLayout(null);

        // Load the bank logo image from the "Bank Icons" folder on the classpath
        ImageIcon image1 = new ImageIcon(ClassLoader.getSystemResource("Bank Icons/Bank logo.png"));
        Image image2 = image1.getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH);  // rescale image
        ImageIcon image3 = new ImageIcon(image2);   // converts ImageIcon back into a displayable JLabel because JLabel can't take plain 'Image'

        JLabel label = new JLabel(image3);
        label.setBounds(70,10,150,100);
        add(label);

        // Label for Welcome text
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD,38));
        text.setBounds(300, 40, 500, 40);
        add(text);

        // Label for 'card no.' text
        JLabel cardNum = new JLabel("Card No: ");
        cardNum.setFont(new Font("Raleway", Font.BOLD,28));
        cardNum.setBounds(80, 150, 250, 30);
        add(cardNum);

        // Text field: accept user's card number
        cardTextField = new JTextField();
        cardTextField.setBounds(250, 154, 250, 30);
        cardTextField.setFont(new Font("Ariel", Font.BOLD, 15));
        add(cardTextField);

        // Label for 'pin' text
        JLabel pin = new JLabel("PIN: ");
        pin.setFont(new Font("Raleway", Font.BOLD,28));
        pin.setBounds(80, 220, 250, 30);
        add(pin);

        // Text field: accept user's PIN
        pinTextField = new JPasswordField();
        pinTextField.setBounds(250, 225, 250, 30);
        pinTextField.setFont(new Font("Ariel", Font.BOLD, 15));
        add(pinTextField);

        // Login button
        login = new JButton("SIGN IN");
        login.setBounds(250, 300, 100, 30);
        login.setBackground(Color.white);
        login.setForeground(Color.BLACK);
        login.addActionListener(this);  // listen for clicks on the Login button
        add(login);

        // Clear button
        clear = new JButton("CLEAR");
        clear.setBounds(400, 300, 100, 30);
        clear.setBackground(Color.white);
        clear.setForeground(Color.BLACK);
        clear.addActionListener(this);
        add(clear);

        // Sign Up button
        signUp = new JButton("SIGN UP");
        signUp.setBounds(250, 350, 250, 30);
        signUp.setBackground(Color.white);
        signUp.setForeground(Color.BLACK);
        signUp.addActionListener(this);
        add(signUp);

        getContentPane().setBackground(Color.LIGHT_GRAY);    // changes colour of the frame

        setSize(800,480);   // define dimensions of frame
        setVisible(true);      // makes the JFrame visible to the user
        setLocationRelativeTo(null);   // centres the frame

    }

    // Controls action of a clicked button
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        } else if (ae.getSource() == login) {

        } else if (ae.getSource() == signUp) {
            setVisible(false);
            new SignUp_1().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
