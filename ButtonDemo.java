import java.awt.*;
import java.awt.event.*;

public class ButtonDemo extends Frame implements ActionListener {
    Label label;
    Button button;
    
    ButtonDemo() {
        // Create a label
        label = new Label("Click the button!");
        label.setBounds(100, 50, 200, 30);
        
        // Create a button - The moment we've been waiting for!
        button = new Button("Click Me");
        button.setBounds(120, 100, 100, 40);
        
        // Register event listener - This is where the magic happens
        button.addActionListener(this);
        
        // Add to frame
        add(label);
        add(button);
        
        // Frame settings
        setSize(400, 300);
        setLayout(null);
        setVisible(true);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
    
    // This method runs when button is clicked
    public void actionPerformed(ActionEvent e) {
        label.setText("Button Clicked! 🎉");
    }
    
    public static void main(String[] args) {
        new ButtonDemo();
    }
}
