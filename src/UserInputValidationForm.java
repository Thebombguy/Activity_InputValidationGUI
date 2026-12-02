import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserInputValidationForm extends JFrame {

    private JLabel txtUsername;
    private JTextField txtAge;
    private JButton testButton;
    private JLabel rspLabel;
    private JPanel panelMain;

    public UserInputValidationForm() {

        setTitle("My User Input Validation GUI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 200);
        setContentPane(panelMain);

        testButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = txtUsername.getText().trim();
                String ageText = txtAge.getText().trim();

                // Username validation
                if (username.isEmpty()) {
                    rspLabel.setText("Error: Username cannot be empty.");
                    return;
                }

                if (username.length() < 5) {
                    rspLabel.setText("Error: Username must be at least 5 characters.");
                    return;
                }

                if (username.length() > 20) {
                    rspLabel.setText("Error: Username cannot exceed 20 characters.");
                    return;
                }

                // Age validation
                try {
                    int age = Integer.parseInt(ageText);

                    if (age < 18 || age > 99) {
                        rspLabel.setText("Error: Age must be between 18 and 99.");
                        return;
                    }

                    rspLabel.setText("Validation Passed!");

                } catch (NumberFormatException ex) {
                    rspLabel.setText("Error: Age must be a valid number.");
                }
            }
        });
    }
}
