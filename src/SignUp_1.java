import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignUp_1 extends JFrame implements ActionListener{

    // Declaration
    long random;
    JTextField usernameTF, fatherTF, emailTF, addressTF, cityTF, provinceTF, areaCodeTF;
    JButton next;
    JRadioButton married, unmarried, other, male, female;
    JDateChooser dateChooser;

    SignUp_1() {
        setLayout(null);

        Random rand = new Random();
        random = Math.abs((rand.nextLong() % 9000L) + 1000L);    // generates a random 4-digit number that is always positive

        // Labels
        // 'Form'
        JLabel formNum = new JLabel("APPLICATION FORM NO. " + random);
        formNum.setFont(new Font("Raleway", Font.BOLD, 38));
        formNum.setBounds(140, 20, 600, 40);
        add(formNum);

        // 'personalDetails'
        JLabel personalDetails = new JLabel("Page 1: Personal Details");
        personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personalDetails.setBounds(290, 80, 600, 30);
        add(personalDetails);

        // 'Name' label
        JLabel userName = new JLabel("Name: ");
        userName.setFont(new Font("Raleway", Font.BOLD, 20));
        userName.setBounds(100, 140, 100, 30);
        add(userName);

        // text Field
        usernameTF = new JTextField();
        usernameTF.setBounds(300, 140, 400, 30);
        usernameTF.setFont(new Font("Ariel", Font.BOLD, 14));
        add(usernameTF);

        // 'fatherName' label
        JLabel fatherName = new JLabel("Father's Name: ");
        fatherName.setFont(new Font("Raleway", Font.BOLD, 20));
        fatherName.setBounds(100, 190, 200, 30);
        add(fatherName);

        // Text field
        fatherTF = new JTextField();
        fatherTF.setBounds(300, 190, 400, 30);
        fatherTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(fatherTF);

        // 'DateOfBirth'
        JLabel birthDate = new JLabel("Date of Birth: ");
        birthDate.setFont(new Font("Raleway", Font.BOLD, 20));
        birthDate.setBounds(100, 240, 200, 30);
        add(birthDate);

        // Calender
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setForeground(new Color(105, 105, 105));
        add(dateChooser);

        // 'gender'
        JLabel gender = new JLabel("Gender: ");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        // gender radio buttons
        male = new JRadioButton("Male");
        male.setBounds(300, 290, 100, 30);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450, 290, 100, 30);
        add(female);

        // ensures only one is selected at a time
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        // 'email'
        JLabel email = new JLabel("Email Address: ");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 340, 200, 30);
        add(email);

        // Text field
        emailTF = new JTextField();
        emailTF.setBounds(300, 340, 400, 30);
        emailTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(emailTF);

        // 'marital status'
        JLabel marital = new JLabel("Marital Status: ");
        marital.setFont(new Font("Raleway", Font.BOLD, 20));
        marital.setBounds(100, 390, 200, 30);
        add(marital);

        // marital radio buttons
        married = new JRadioButton("Married");
        married.setBounds(300, 390, 100, 30);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450, 390, 100, 30);
        add(unmarried);

        other = new JRadioButton("Other");
        other.setBounds(630, 390, 100, 30);
        add(other);

        // ensures only one is selected at a time
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(married);
        maritalGroup.add(unmarried);
        maritalGroup.add(other);

        // 'Address'
        JLabel address = new JLabel("Address: ");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 440, 200, 30);
        add(address);

        // Text field
        addressTF = new JTextField();
        addressTF.setBounds(300, 440, 400, 30);
        addressTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(addressTF);

        // 'City'
        JLabel city = new JLabel("City: ");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 490, 200, 30);
        add(city);

        // Text field
        cityTF = new JTextField();
        cityTF.setBounds(300, 490, 400, 30);
        cityTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(cityTF);

        // 'Province'
        JLabel province = new JLabel("Province: ");
        province.setFont(new Font("Raleway", Font.BOLD, 20));
        province.setBounds(100, 540, 200, 30);
        add(province);

        // Text field
        provinceTF = new JTextField();
        provinceTF.setBounds(300, 540, 400, 30);
        provinceTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(provinceTF);

        // 'Area Code'
        JLabel areaCode = new JLabel("Area Code: ");
        areaCode.setFont(new Font("Raleway", Font.BOLD, 20));
        areaCode.setBounds(100, 590, 200, 30);
        add(areaCode);

        // Text field
        areaCodeTF = new JTextField();
        areaCodeTF.setBounds(300, 590, 400, 30);
        areaCodeTF.setFont(new Font("Ariel", Font.BOLD, 15));
        add(areaCodeTF);

        // 'next' button
        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.lightGray);

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);

        setLocationRelativeTo(null);

    }

    // Collecting data to store in DB
    public void actionPerformed(ActionEvent ae) {
        String formNum = "" + random;
        String userName = usernameTF.getText();
        String fatherName = fatherTF.getText();
        String birhtDate = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        String email = emailTF.getText();
        String marital = null;
        if(unmarried.isSelected()) {
            marital = "Unmarried";
        } else if (married.isSelected()) {
            marital = "Married";
        } else if (other.isSelected()) {
            marital = "Other";
        }

        String address = addressTF.getText();
        String city = cityTF.getText();
        String province = provinceTF.getText();
        String areaCode = areaCodeTF.getText();

        try {
            if (userName.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is Required");
            } else {
                Conn c = new Conn();
                String query = "insert into signUp values ('" + formNum + "', '"+ userName + "', '"+ fatherName +"', '"+ birhtDate +"', " +
                        " '"+ gender +"', '"+ email +"', '"+ marital +"', '"+ address +"', '"+ city +"', '"+ province +"', '"+ areaCode +"')";
                c.s.executeUpdate(query);   // query will execute in mysql
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }



    public static void main(String[] args) {
        new SignUp_1();
    }
}
