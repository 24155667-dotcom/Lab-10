import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CalculatorGUI {
    public static void main(String[] args) {
        new CalcFrame();
    }
}

class CalcFrame extends JFrame implements ActionListener {

    JTextField txtNum1, txtNum2, txtResult;
    JButton btnAdd, btnSub, btnMul, btnReset;

    CalcFrame() {
        setTitle("Calculator");
        setSize(350,300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Enter the First Number"));
        txtNum1 = new JTextField(10);
        p1.add(txtNum1);
        add(p1);

        JPanel p2 = new JPanel();
        p2.add(new JLabel("Enter the Second Number"));
        txtNum2 = new JTextField(10);
        p2.add(txtNum2);
        add(p2);

        JPanel p3 = new JPanel();
        p3.add(new JLabel("Result"));
        txtResult = new JTextField(10);
        txtResult.setEditable(false);
        p3.add(txtResult);
        add(p3);

        JPanel p4 = new JPanel();
        btnAdd = new JButton("Add");
        btnSub = new JButton("Sub");
        btnMul = new JButton("Multiply");
        btnReset = new JButton("Reset");

        p4.add(btnAdd);
        p4.add(btnSub);
        p4.add(btnMul);
        p4.add(btnReset);

        add(p4);

        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnReset.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(txtNum1.getText());
            double n2 = Double.parseDouble(txtNum2.getText());

            if(e.getSource() == btnAdd)
                txtResult.setText(String.valueOf(n1+n2));

            else if(e.getSource() == btnSub)
                txtResult.setText(String.valueOf(n1-n2));

            else if(e.getSource() == btnMul)
                txtResult.setText(String.valueOf(n1*n2));

            else if(e.getSource() == btnReset){
                txtNum1.setText("");
                txtNum2.setText("");
                txtResult.setText("");
            }

        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Enter valid numbers");
        }
    }
}