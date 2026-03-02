import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ColorApp {
    public static void main(String[] args) {
        new ColorFrame();
    }
}

class ColorFrame extends JFrame implements ActionListener {

    JList<String> colorList;
    JButton btnChange;
    JPanel panel;

    ColorFrame() {
        setTitle("Color Changer");
        setSize(400,300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String colors[] = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        add(colorList);

        btnChange = new JButton("Change Color");
        add(btnChange);

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(300,150));
        panel.setBackground(Color.WHITE);
        add(panel);

        btnChange.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String selected = colorList.getSelectedValue();

        if(selected.equals("Red"))
            panel.setBackground(Color.RED);

        else if(selected.equals("Green"))
            panel.setBackground(Color.GREEN);

        else if(selected.equals("Blue"))
            panel.setBackground(Color.BLUE);

        else if(selected.equals("Yellow"))
            panel.setBackground(Color.YELLOW);
    }
}