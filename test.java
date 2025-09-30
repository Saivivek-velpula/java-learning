import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalWatch extends JFrame {

    private JLabel timeLabel;

    public DigitalWatch() {
        // Set up the frame
        setTitle("Digital Watch");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Initialize the time label
        timeLabel = new JLabel("", JLabel.CENTER);
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 48));
        timeLabel.setForeground(Color.BLACK);
        add(timeLabel, BorderLayout.CENTER);
        
        // Start the clock update thread
        startClock();
    }

    private void startClock() {
        // Timer to update the time every second
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
    }

    private void updateTime() {
        // Get the current time in HH:mm:ss format
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String time = sdf.format(new Date());
        
        // Update the label with the current time
        timeLabel.setText(time);
    }

    public static void main(String[] args) {
        // Set the look and feel of the application
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Run the application
        SwingUtilities.invokeLater(() -> {
            DigitalWatch watch = new DigitalWatch();
            watch.setVisible(true);
        });
    }
}
