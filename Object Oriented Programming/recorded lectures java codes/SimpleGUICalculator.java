
import javax.swing.*;
import java.awt.event.*;

class SimpleGUICalculator {
    public static void main(String args[]) {

        JFrame f = new JFrame("Calculator");

        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();

        JButton add = new JButton("Add");
        JLabel result = new JLabel();

        t1.setBounds(50, 50, 100, 30);
        t2.setBounds(50, 100, 100, 30);
        add.setBounds(50, 150, 100, 30);
        result.setBounds(50, 200, 200, 30);

        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());

                result.setText("Sum = " + (a + b));
            }
        });

        f.add(t1);
        f.add(t2);
        f.add(add);
        f.add(result);

        f.setSize(300, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
