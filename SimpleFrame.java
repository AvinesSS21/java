import java.awt.*;
import java.awt.event.*;

public class SimpleFrame {
    public static void main(String[] args) {
        // Create a Frame (window) - Congratulations, you're now a window maker!
        Frame frame = new Frame("My First Window");
        
        // Set size (width, height) - Because tiny windows are for ants
        frame.setSize(400, 300);
        
        // Make it visible - Plot twist: Without this, you made an invisible window. Genius!
        frame.setVisible(true);
        
        // Close button functionality - Because clicking 'X' and having nothing happen is peak comedy
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);  // Bye bye, window!
            }
        });
    }
}
