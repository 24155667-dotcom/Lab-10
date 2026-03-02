import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class RGBColorApp {
    public static void main(String[] args) {
        new RGBFrame();
    }
}

class RGBFrame extends JFrame implements ActionListener {

    JComboBox<Integer> cbRed, cbGreen, cbBlue;
    JButton btnShow;
    JPanel panel;

    RGBFrame() {
        setTitle("RGB Color Selector");
        setSize(400,300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Integer values[] = new Integer[256];
        for(int i=0;i<=255;i++)
            values[i] = i;

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Red"));
        cbRed = new JComboBox<>(values);
        p1.add(cbRed);
        add(p1);

        JPanel p2 = new JPanel();
        p2.add(new JLabel("Green"));
        cbGreen = new JComboBox<>(values);
        p2.add(cbGreen);
        add(p2);

        JPanel p3 = new JPanel();
        p3.add(new JLabel("Blue"));
        cbBlue = new JComboBox<>(values);
        p3.add(cbBlue);
        add(p3);

        btnShow = new JButton("Show Output");
        add(btnShow);

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(300,120));
        panel.setBackground(Color.WHITE);
        add(panel);

        btnShow.addActionListener(this);

        setLocationRelativeTo(null);
        setvisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int r = (Integer) cbRed.getSelectedItem();
        int g = (Integer) cbGreen.getSelectedItem();
        int b = (Integer) cbBlue.getSelectedItem();

        panel.setBackground(new Color(r,g,b));
    }
}