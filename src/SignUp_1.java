import javax.swing.*;
import java.awt.*;
import java.util.*;

public class SignUp_1 extends JFrame{

    // Declaration
    JLabel religion;
    JTextField religionTF;

    SignUp_1() {
        setLayout(null);

        Random rand = new Random();
        long random = Math.abs((rand.nextLong() % 9000L) + 1000L);    // generates a random 4-digit number that is always positive

        JLabel formNum = new JLabel("APPLICATION FORM NO. " + random);
        formNum.setFont(new Font("Raleway", Font.BOLD, 38));
        formNum.setBounds(140, 20, 600, 40);

        add(formNum);

        getContentPane().setBackground(Color.white);

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);

        setLocationRelativeTo(null);

    }

    public static void main(String[] args) {
        new SignUp_1();
    }
}
