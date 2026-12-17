package aaap;

import javax.swing.*;
import java.awt.*;

public class CalcountGUI extends JFrame {
    public CalcountGUI() {
        super("CalCount");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("CalCount", SwingConstants.CENTER);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);

        JLabel ageLabel = new JLabel("Age:");
        Integer[] ages = new Integer[120];
        for (int i = 0; i < ages.length; i++) {
            ages[i] = i + 1;
        }
        JComboBox<Integer> ageDropdown = new JComboBox<>(ages);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton enter = new JButton("Enter");
        enter.addActionListener(event -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name.");
                nameField.requestFocusInWindow();
            } else {
                JOptionPane.showMessageDialog(this, "Welcome, " + name + "!");
            }
        });
        form.add(nameLabel);
        form.add(nameField);
        form.add(ageLabel);
        form.add(ageDropdown);
        form.add(enter);
        

        JPanel content = new JPanel(new BorderLayout(10, 20));
        content.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        content.add(title, BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);

        setContentPane(content);
        setSize(500, 600);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalcountGUI frame = new CalcountGUI();
            frame.setVisible(true);
        });
    }
}
