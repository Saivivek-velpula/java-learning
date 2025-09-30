import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    // Declare components
    private JTextField display;
    private StringBuilder currentInput;
    private double result;
    private String lastOperator;
    
    public Calculator() {
        // Set up the frame
        setTitle("Simple Calculator");
        setSize(400,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize components
        currentInput = new StringBuilder();
        result = 0;
        lastOperator = "=";
        
        // Display Panel
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display, BorderLayout.NORTH);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        
        // Create and add buttons to the panel
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.addActionListener(new ButtonClickListener());
            buttonPanel.add(button);
        }
        
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    // Action listener for button clicks
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            
            // If a number or decimal point is pressed
            if (command.matches("[0-9]") || command.equals(".")) {
                currentInput.append(command);
                display.setText(currentInput.toString());
            }
            // If an operator is pressed (+, -, *, /, or =)
            else if (command.equals("=")) {
                calculate();
                lastOperator = "=";
                currentInput.setLength(0);  // Clear input for the next calculation
            }
            else {
                // Handle other operators
                if (!currentInput.toString().isEmpty()) {
                    calculate();
                    currentInput.setLength(0);
                }
                lastOperator = command;
            }
        }
    }
    
    // Perform the calculation based on the operator
    private void calculate() {
        double currentNumber = 0;
        
        try {
            currentNumber = Double.parseDouble(currentInput.toString());
        } catch (NumberFormatException e) {
            currentInput.setLength(0);
            return;
        }
        
        switch (lastOperator) {
            case "+":
                result += currentNumber;
                break;
            case "-":
                result -= currentNumber;
                break;
            case "*":
                result *= currentNumber;
                break;
            case "/":
                if (currentNumber != 0) {
                    result /= currentNumber;
                } else {
                    result = 0; // Handle divide by zero case
                    JOptionPane.showMessageDialog(this, "Error: Division by Zero!", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "=":
                result = currentNumber;
                break;
        }
        
        display.setText(String.valueOf(result));
    }
    
    public static void main(String[] args) {
        // Set up the Swing application
        SwingUtilities.invokeLater(() -> {
            Calculator calc = new Calculator();
            calc.setVisible(true);
        });
    }
}
