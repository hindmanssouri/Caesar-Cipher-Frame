// Import all necessary Swing and AWT packages
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main class that extends JFrame (window)
public class CaesarFrame extends JFrame {

    // --- Caesar Cipher Method (Task 1) ---
    // This method shifts each capital letter by the offset (A–Z)
    private String caesarCode(String input, char offset) {
        // Convert input to uppercase (requirement in assignment)
        input = input.toUpperCase();

        // Calculate how many letters to shift based on the offset character
        // Example: if offset is 'K', then shift = 10
        int shift = offset - 'A';

        // StringBuilder is faster than String for building text
        StringBuilder encoded = new StringBuilder();

        // Loop through each character in the input string
        for (char c : input.toCharArray()) {
            // Only shift if it's an uppercase letter (A–Z)
            if (c >= 'A' && c <= 'Z') {
                // Shift the letter within A–Z range (wrap around with % 26)
                c = (char) ((c - 'A' + shift) % 26 + 'A');
            }
            // Append the (possibly shifted) character to the result
            encoded.append(c);
        }

        // Return the fully encoded text
        return encoded.toString();
    }

    // --- GUI COMPONENTS (Tasks 2 & 3) ---
    private final JTextField inputField;    // Top text field where user types text
    private final JTextField outputField;   // Bottom text field showing encoded output
    private final JComboBox<Character> offsetBox; // Dropdown with letters A–Z for offset

    // --- Constructor: Build the GUI ---
    public CaesarFrame() {
        // Set the window title
        super("SwingLab");

        // Exit program when user closes the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set size of the window (400x110 pixels)
        setSize(400, 110);

        // Prevent user from resizing the window
        setResizable(false);

        // Use BorderLayout to place panels (NORTH & SOUTH)
        setLayout(new BorderLayout());

        // === NORTH PANEL (Top) ===
        JPanel northPanel = new JPanel(new FlowLayout()); // Flow layout arranges items left to right

        // Create the alphabet array A–Z for JComboBox
        Character[] alphabet = new Character[26];
        for (int i = 0; i < 26; i++) {
            alphabet[i] = (char) ('A' + i); // fill array with A to Z
        }

        // Create JComboBox for offsets using the alphabet array
        offsetBox = new JComboBox<>(alphabet);
        northPanel.add(offsetBox); // add combo box to top panel

        // Create input text field (20-character width)
        inputField = new JTextField(20);
        northPanel.add(inputField); // add text field to panel

        // Create "Code!" button
        // Button to trigger encoding
        JButton codeButton = new JButton("Code!");
        northPanel.add(codeButton); // add button to panel

        // === SOUTH PANEL (Bottom) ===
        JPanel southPanel = new JPanel(new FlowLayout()); // another FlowLayout panel

        // Create a label for output text
        southPanel.add(new JLabel("Output:"));

        // Create output text field (20-character width)
        outputField = new JTextField(20);
        outputField.setEditable(false); // make it read-only
        southPanel.add(outputField); // add field to panel

        // === Add panels to the frame ===
        add(northPanel, BorderLayout.NORTH); // top part of window
        add(southPanel, BorderLayout.SOUTH); // bottom part of window

        // === LISTENER (Task 4) ===
        // Attach an ActionListener to the "Code!" button
        codeButton.addActionListener(new OkButtonActionListener());

        // Make window visible
        setVisible(true);
    }

    // --- Inner Class: Handles Button Click Events ---
    private class OkButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Get the text from input field
            String input = inputField.getText();

            // Get the selected letter (offset) from combo box
            char offset = (char) offsetBox.getSelectedItem();

            // Call the Caesar cipher function to encode the text
            String result = caesarCode(input, offset);

            // Display the encoded text in the output field
            outputField.setText(result);
        }
    }

    // --- Main Method: Program Entry Point ---
    static void main() {
        // Run GUI safely on the Event Dispatch Thread
        SwingUtilities.invokeLater(CaesarFrame::new);
    }
}
