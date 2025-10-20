// Import necessary Swing and AWT libraries for GUI components and events
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main class
public class Main {
    public static void main(String[] args) {
        // Create a new window (JFrame) with a title
        JFrame frame = new JFrame("Simple Java GUI");

        // Set the window size (width x height)
        frame.setSize(300, 200);

        // Close the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel to hold the components
        JPanel panel = new JPanel();

        // Add the panel to the frame
        frame.add(panel);

        // Call a method that places and configures the components on the panel
        placeComponents(panel);

        // Make the frame visible on the screen
        frame.setVisible(true);
    }

    // This method adds and positions components on the panel
    private static void placeComponents(JPanel panel) {
        // We are using absolute positioning (no layout manager)
        panel.setLayout(null);

        // Create a label prompting the user to enter their name
        JLabel label = new JLabel("Enter your name:");
        label.setBounds(10, 20, 120, 25); // x, y, width, height
        panel.add(label);

        // Create a text field for user input
        JTextField userText = new JTextField(20);
        userText.setBounds(130, 20, 150, 25);
        panel.add(userText);

        // Create a button that says "Say Hello"
        JButton button = new JButton("Say Hello");
        button.setBounds(90, 60, 100, 25);
        panel.add(button);

        // Create a label to display the message after the button is clicked
        JLabel messageLabel = new JLabel("");
        messageLabel.setBounds(10, 100, 250, 25);
        panel.add(messageLabel);

        // Add an event listener to the button
        // When the button is clicked, this code runs
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Get the text the user entered
                String name = userText.getText();

                // Display a greeting message in the label
                messageLabel.setText("Hello, " + name + "!");
            }
        });
    }
}
