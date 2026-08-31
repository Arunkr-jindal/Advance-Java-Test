import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentRegistrationForm extends JFrame {

    private JTextField tfName, tfEmail;
    private JRadioButton rbMale, rbFemale;
    private JComboBox<String> cbCourse;
    private JButton btnSubmit;
    private JTextArea taDisplay;
    private ButtonGroup genderGroup;

    public StudentRegistrationForm() {
        setTitle("Student Registration Form");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Using null layout for absolute positioning

        JLabel lblTitle = new JLabel("Student Registration");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(130, 10, 200, 30);
        add(lblTitle);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(40, 60, 100, 25);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(150, 60, 200, 25);
        add(tfName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 100, 100, 25);
        add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(150, 100, 200, 25);
        add(tfEmail);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 140, 100, 25);
        add(lblGender);

        rbMale = new JRadioButton("Male");
        rbMale.setBounds(150, 140, 70, 25);
        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(230, 140, 80, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        add(rbMale);
        add(rbFemale);

        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setBounds(40, 180, 100, 25);
        add(lblCourse);

        String[] courses = {"B.Tech", "BCA", "M.Tech", "MCA", "B.Sc"};
        cbCourse = new JComboBox<>(courses);
        cbCourse.setBounds(150, 180, 200, 25);
        add(cbCourse);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(150, 225, 100, 30);
        add(btnSubmit);

        taDisplay = new JTextArea();
        taDisplay.setEditable(false);
        taDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(taDisplay);
        scrollPane.setBounds(40, 280, 350, 180);
        add(scrollPane);

        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = tfName.getText().trim();
                String email = tfEmail.getText().trim();
                String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "Not Selected";
                String course = (String) cbCourse.getSelectedItem();

                if (name.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all text fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                taDisplay.setText("--- Submitted Student Details ---\n\n"
                        + "Name   : " + name + "\n"
                        + "Email  : " + email + "\n"
                        + "Gender : " + gender + "\n"
                        + "Course : " + course + "\n");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        // Run UI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm());
    }
}