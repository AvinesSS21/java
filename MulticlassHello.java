class Greeter {
    // A method to return a greeting message
    public String getGreeting(String name) {
        return "Hello, " + name + "! Welcome to Java.";
    }
}

// MainApp.java
public class MulticlassHello {
    public static void main(String[] args) {
        // Create an object of Greeter class
        Greeter greeter = new Greeter();
        
        // Call the getGreeting method
        String message = greeter.getGreeting("Junior");
        
        // Print the message
        System.out.println(message);
    }
}