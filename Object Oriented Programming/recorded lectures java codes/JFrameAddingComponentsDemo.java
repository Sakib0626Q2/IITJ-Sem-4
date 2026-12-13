
import javax.swing.*;

class JFrameAddingComponentsDemo {
    public static void main(String args[]) {

        JFrame f = new JFrame("Login");

        JLabel l = new JLabel("Username");
        JTextField t = new JTextField();
        JButton b = new JButton("Login");

        l.setBounds(50, 50, 100, 30);
        t.setBounds(150, 50, 150, 30);
        b.setBounds(100, 100, 100, 30);

        f.add(l);
        f.add(t);
        f.add(b);

        f.setSize(400, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
