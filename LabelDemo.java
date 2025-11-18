import java.awt.*;
import java.awt.event.*;

public class LabelDemo {
    public static void main(String[] args) {
        // Create the window (again!)
        Frame frame = new Frame("Label Example");
        
        // Create a Label - It's like a sticker you put on your window
        Label label = new Label("Welcome to Java AWT!");
        
        // Position it: (x, y, width, height)
        // x=100, y=100 means "100 pixels from left, 100 pixels from top"
        label.setBounds(100, 100, 200, 30);
        
        // Add label to frame - Because labels don't float in mid-air
        frame.add(label);
        
        // Frame settings
        frame.setSize(400, 300);
        frame.setLayout(null);  // "null" = "I'll position things myself, thank you"
        frame.setVisible(true);
        
        // Close button (our old friend)
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
}
