import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Fee extends JFrame {

    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8;
    JTextArea area1, area2;
    JRadioButton rb1, rb2, rb3, rb4, r5, r6;
    JComboBox<String> cb, cb1, cb2;
    JList<String> list1, list2;
    JLabel label;

    public Fee() {
        setTitle("Fee Receipt Application");
        setSize(1100, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.cyan);

        JLabel l1 = new JLabel("Fee Report");
        l1.setBounds(550, 100, 250, 20);

        JLabel l2 = new JLabel("Name of the Student:");
        l2.setBounds(50, 150, 200, 20);
        tf1 = new JTextField();
        tf1.setBounds(250, 150, 250, 20);

        JLabel l3 = new JLabel("Father's Name:");
        l3.setBounds(50, 200, 200, 20);
        tf2 = new JTextField();
        tf2.setBounds(250, 200, 250, 20);

        JLabel l4 = new JLabel("Roll Number:");
        l4.setBounds(50, 250, 200, 20);
        tf3 = new JTextField();
        tf3.setBounds(250, 250, 250, 20);

        JLabel l5 = new JLabel("Email ID:");
        l5.setBounds(50, 300, 200, 20);
        tf4 = new JTextField();
        tf4.setBounds(250, 300, 250, 20);

        JLabel l6 = new JLabel("Contact Number:");
        l6.setBounds(50, 350, 200, 20);
        tf5 = new JTextField();
        tf5.setBounds(250, 350, 250, 20);

        JLabel l7 = new JLabel("Address:");
        l7.setBounds(50, 400, 200, 20);
        area1 = new JTextArea();
        area1.setBounds(250, 400, 250, 90);

        JLabel l9 = new JLabel("Gender:");
        l9.setBounds(50, 500, 200, 20);
        r5 = new JRadioButton("Male");
        r6 = new JRadioButton("Female");
        r5.setBounds(250, 500, 100, 30);
        r6.setBounds(350, 500, 100, 30);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r5);
        genderGroup.add(r6);

        JLabel l10 = new JLabel("Nationality:");
        l10.setBounds(50, 550, 200, 20);
        tf6 = new JTextField();
        tf6.setBounds(250, 550, 250, 20);

        JLabel l11 = new JLabel("Year of passing 10th:");
        l11.setBounds(50, 600, 200, 20);
        cb1 = new JComboBox<>(new String[] { "2016", "2015", "2014" });
        cb1.setBounds(250, 600, 90, 20);

        JLabel l12 = new JLabel("Year of passing 12th:");
        l12.setBounds(50, 650, 200, 20);
        cb2 = new JComboBox<>(new String[] { "2019", "2018", "2017" });
        cb2.setBounds(250, 650, 90, 20);

        JLabel l13 = new JLabel("Points Secured in 10th:");
        l13.setBounds(50, 700, 200, 20);
        tf7 = new JTextField();
        tf7.setBounds(250, 700, 250, 20);

        JLabel l14 = new JLabel("Percentage in 12th:");
        l14.setBounds(50, 750, 200, 20);
        tf8 = new JTextField();
        tf8.setBounds(250, 750, 250, 20);

        JLabel l8 = new JLabel("Department:");
        l8.setBounds(800, 150, 250, 20);
        rb1 = new JRadioButton("SEAS");
        rb2 = new JRadioButton("SLABS");
        rb1.setBounds(550, 150, 100, 30);
        rb2.setBounds(650, 150, 100, 30);
        ButtonGroup deptGroup = new ButtonGroup();
        deptGroup.add(rb1);
        deptGroup.add(rb2);

        rb3 = new JRadioButton("HOSTELLER");
        rb4 = new JRadioButton("DAY SCHOLAR");
        rb3.setBounds(550, 200, 100, 30);
        rb4.setBounds(650, 200, 120, 30);
        ButtonGroup stayGroup = new ButtonGroup();
        stayGroup.add(rb3);
        stayGroup.add(rb4);

        cb = new JComboBox<>(new String[] { "CSE", "ECE", "EEE", "CIVIL", "MECH" });
        cb.setBounds(800, 200, 90, 20);

        label = new JLabel();
        label.setBounds(600, 430, 500, 30);
        JButton showButton = new JButton("Show");
        showButton.setBounds(1000, 300, 80, 30);

        DefaultListModel<String> li1 = new DefaultListModel<>();
        li1.addElement("CSE(2,50,000)");
        li1.addElement("ECE(2,50,000)");
        li1.addElement("EEE(2,50,000)");
        li1.addElement("MECH(2,50,000)");
        li1.addElement("CIVIL(2,50,000)");
        list1 = new JList<>(li1);
        list1.setBounds(600, 300, 125, 125);

        DefaultListModel<String> li2 = new DefaultListModel<>();
        li2.addElement("2 SHARE(1,50,000)");
        li2.addElement("3 SHARE(1,40,000)");
        li2.addElement("5 SHARE(1,20,000)");
        li2.addElement("8 SHARE(1,10,000)");
        li2.addElement("bus(40,000)");
        list2 = new JList<>(li2);
        list2.setBounds(800, 300, 125, 125);

        JButton receiptButton = new JButton("Generate Receipt");
        receiptButton.setBounds(600, 490, 150, 30);

        JButton resetButton = new JButton("Reset");
        resetButton.setBounds(750, 490, 150, 30);

        JButton printButton = new JButton("Print");
        printButton.setBounds(900, 490, 150, 30);

        area2 = new JTextArea();
        area2.setBounds(600, 540, 450, 240);

        // Add components to JFrame
        add(l1); add(l2); add(tf1); add(l3); add(tf2); add(l4); add(tf3);
        add(l5); add(tf4); add(l6); add(tf5); add(l7); add(area1); add(l9);
        add(r5); add(r6); add(l10); add(tf6); add(l11); add(cb1); add(l12);
        add(cb2); add(l13); add(tf7); add(l14); add(tf8); add(l8); add(rb1);
        add(rb2); add(rb3); add(rb4); add(cb); add(label); add(showButton);
        add(list1); add(list2); add(receiptButton); add(resetButton); add(printButton); add(area2);

        // Show Button Logic
        showButton.addActionListener(e -> {
            String data = "";
            if (list1.getSelectedIndex() != -1) {
                data = "Selected Group: " + list1.getSelectedValue();
            }
            if (list2.getSelectedIndex() != -1) {
                data += " | Hostel/Transport: ";
                for (Object item : list2.getSelectedValuesList()) {
                    data += item + " ";
                }
            }
            label.setText(data);
        });

        // Reset Logic
        resetButton.addActionListener(e -> {
            tf1.setText(""); tf2.setText(""); tf3.setText(""); tf4.setText("");
            tf5.setText(""); tf6.setText(""); tf7.setText(""); tf8.setText("");
            area1.setText(""); area2.setText(""); genderGroup.clearSelection();
            deptGroup.clearSelection(); stayGroup.clearSelection(); label.setText("");
        });

        // Print Logic
        printButton.addActionListener(e -> {
            try {
                area2.print();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "No printer found");
            }
        });

        // Receipt Logic
        receiptButton.addActionListener(e -> {
            if (tf1.getText().isEmpty() || tf2.getText().isEmpty() || tf3.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all required fields.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("------------ FEE RECEIPT ------------\n");
            sb.append("Student Name: ").append(tf1.getText()).append("\n");
            sb.append("Father's Name: ").append(tf2.getText()).append("\n");
            sb.append("Roll Number: ").append(tf3.getText()).append("\n");
            sb.append("Email ID: ").append(tf4.getText()).append("\n");
            sb.append("Contact Number: ").append(tf5.getText()).append("\n");
            sb.append("Address: ").append(area1.getText()).append("\n");
            sb.append("Gender: ").append(r5.isSelected() ? "Male" : r6.isSelected() ? "Female" : "N/A").append("\n");
            sb.append("Nationality: ").append(tf6.getText()).append("\n");
            sb.append("10th Year: ").append(cb1.getSelectedItem()).append("\n");
            sb.append("12th Year: ").append(cb2.getSelectedItem()).append("\n");
            sb.append("10th Points: ").append(tf7.getText()).append("\n");
            sb.append("12th Percentage: ").append(tf8.getText()).append("\n");

            if (rb1.isSelected()) sb.append("Department: SEAS\n");
            if (rb2.isSelected()) sb.append("Department: SLABS\n");
            if (rb3.isSelected()) sb.append("Stay: Hosteller\n");
            if (rb4.isSelected()) sb.append("Stay: Day Scholar\n");

            sb.append("Branch: ").append(cb.getSelectedItem()).append("\n");
            sb.append("Group Selected: ").append(list1.getSelectedValue()).append("\n");
            sb.append("Facility Selected: ").append(list2.getSelectedValue()).append("\n");

            int index = list2.getSelectedIndex();
            String[] fees = { "4 Lakhs", "3.9 Lakhs", "3.8 Lakhs", "3.7 Lakhs", "2.9 Lakhs" };
            if (index >= 0 && index < fees.length) {
                sb.append("Total Fee: ").append(fees[index]).append("\n");
            }

            area2.setText(sb.toString());

            try (FileWriter fw = new FileWriter("FeeReceipt.txt", true)) {
                fw.write(sb.toString() + "\n\n");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error saving file");
            }

            JOptionPane.showMessageDialog(null, "Receipt Generated & Saved");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Fee();
    }
}
