import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class RegistrationFormApp {
    public static void main(String[] args) {
        new RegistrationFrame();
    }
}

class RegistrationFrame extends JFrame implements ActionListener {

    JTextField txtName;
    JTextArea txtAddress;
    JRadioButton rbMale, rbFemale;
    JCheckBox cbJava, cbPython, cbC;
    JButton btnSubmit;

    RegistrationFrame() {
        setTitle("Registration Form");
        setSize(400, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Name:"));
        txtName = new JTextField(15);
        p1.add(txtName);
        add(p1);

        JPanel p2 = new JPanel();
        p2.add(new JLabel("Address:"));
        txtAddress = new JTextArea(3,15);
        p2.add(txtAddress);
        add(p2);

        JPanel p3 = new JPanel();
        p3.add(new JLabel("Gender:"));
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        p3.add(rbMale);
        p3.add(rbFemale);
        add(p3);

        JPanel p4 = new JPanel();
        p4.add(new JLabel("Skills:"));
        cbJava = new JCheckBox("Java");
        cbPython = new JCheckBox("Python");
        cbC = new JCheckBox("C");
        p4.add(cbJava);
        p4.add(cbPython);
        p4.add(cbC);
        add(p4);

        JPanel p5 = new JPanel();
        p5.add(new JLabel("Profile Image:"));

        ImageIcon icon = new ImageIcon("/home/utkarsh/Pictures/wallhaven-6lml66.jpg");
        Image img = icon.getImage().getScaledInstance(250, 100, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(img));

        p5.add(imgLabel);
        add(p5);

        JPanel p6 = new JPanel();
        btnSubmit = new JButton("Submit");
        p6.add(btnSubmit);
        add(p6);

        btnSubmit.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this,"Registration Successful");
    }
}