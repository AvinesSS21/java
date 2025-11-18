import java.awt.*;
import java.awt.event.*;

public class ComplaintRegisterSystem extends Frame implements ActionListener {

    Label title, nameLabel, emailLabel, phoneLabel, categoryLabel, complaintLabel, msgLabel, noteLabel;
    TextField nameField, emailField, phoneField;
    Choice categoryChoice, priorityChoice;
    TextArea complaintArea;
    Button submitBtn, clearBtn, exitBtn, viewBtn;

    public ComplaintRegisterSystem() {
        setTitle("Customer Complaint Register System");
        setSize(700, 600);
        setLayout(null);
        setBackground(new Color(230, 240, 255));

        // ----- Title -----
        title = new Label("Customer Complaint Register Form");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(140, 50, 450, 30);
        add(title);

        // ----- Customer Name -----
        nameLabel = new Label("Customer Name:");
        nameLabel.setBounds(100, 110, 150, 25);
        add(nameLabel);

        nameField = new TextField();
        nameField.setBounds(260, 110, 320, 25);
        add(nameField);

        // ----- Email -----
        emailLabel = new Label("Email Address:");
        emailLabel.setBounds(100, 150, 150, 25);
        add(emailLabel);

        emailField = new TextField();
        emailField.setBounds(260, 150, 320, 25);
        add(emailField);

        // ----- Phone -----
        phoneLabel = new Label("Phone Number:");
        phoneLabel.setBounds(100, 190, 150, 25);
        add(phoneLabel);

        phoneField = new TextField();
        phoneField.setBounds(260, 190, 320, 25);
        add(phoneField);

        // ----- Category -----
        categoryLabel = new Label("Complaint Category:");
        categoryLabel.setBounds(100, 230, 150, 25);
        add(categoryLabel);

        categoryChoice = new Choice();
        categoryChoice.add("Select Category");
        categoryChoice.add("Product Quality Issue");
        categoryChoice.add("Late or Damaged Delivery");
        categoryChoice.add("Billing / Payment Problem");
        categoryChoice.add("Rude Customer Service");
        categoryChoice.add("Website / App Issue");
        categoryChoice.add("Warranty / Replacement Request");
        categoryChoice.add("Technical Support");
        categoryChoice.add("Other");
        categoryChoice.setBounds(260, 230, 320, 25);
        add(categoryChoice);

        // ----- Priority -----
        Label priorityLabel = new Label("Priority Level:");
        priorityLabel.setBounds(100, 270, 150, 25);
        add(priorityLabel);

        priorityChoice = new Choice();
        priorityChoice.add("Select Priority");
        priorityChoice.add("Low - Minor Issue");
        priorityChoice.add("Medium - Needs Attention");
        priorityChoice.add("High - Urgent Problem");
        priorityChoice.setBounds(260, 270, 320, 25);
        add(priorityChoice);

        // ----- Complaint -----
        complaintLabel = new Label("Complaint Details:");
        complaintLabel.setBounds(100, 310, 150, 25);
        add(complaintLabel);

        complaintArea = new TextArea("Describe your issue here...");
        complaintArea.setBounds(260, 310, 320, 100);
        add(complaintArea);

        // ----- Note -----
        noteLabel = new Label("Note: All fields are mandatory. Please enter valid details before submitting.");
        noteLabel.setBounds(100, 420, 500, 25);
        noteLabel.setForeground(Color.DARK_GRAY);
        add(noteLabel);

        // ----- Buttons -----
        submitBtn = new Button("Submit");
        submitBtn.setBounds(130, 470, 100, 35);
        submitBtn.setBackground(new Color(0, 153, 76));
        submitBtn.setForeground(Color.white);
        add(submitBtn);

        clearBtn = new Button("Clear");
        clearBtn.setBounds(250, 470, 100, 35);
        clearBtn.setBackground(new Color(255, 140, 0));
        clearBtn.setForeground(Color.white);
        add(clearBtn);

        viewBtn = new Button("View Data");
        viewBtn.setBounds(370, 470, 100, 35);
        viewBtn.setBackground(new Color(0, 102, 204));
        viewBtn.setForeground(Color.white);
        add(viewBtn);

        exitBtn = new Button("Exit");
        exitBtn.setBounds(490, 470, 100, 35);
        exitBtn.setBackground(new Color(220, 20, 60));
        exitBtn.setForeground(Color.white);
        add(exitBtn);

        // ----- Message Label -----
        msgLabel = new Label("");
        msgLabel.setBounds(100, 520, 500, 25);
        msgLabel.setAlignment(Label.CENTER);
        add(msgLabel);

        // ----- Button Actions -----
        submitBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        viewBtn.addActionListener(this);

        // ----- Close Window -----
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            showDetails();
        } else if (e.getSource() == clearBtn) {
            clearFields();
        } else if (e.getSource() == viewBtn) {
            showExampleData();
        } else if (e.getSource() == exitBtn) {
            dispose();
        }
    }

    // ----- Show Entered Details -----
    private void showDetails() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String category = categoryChoice.getSelectedItem();
        String priority = priorityChoice.getSelectedItem();
        String complaint = complaintArea.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() ||
            category.equals("Select Category") || priority.equals("Select Priority") || complaint.isEmpty()) {
            msgLabel.setForeground(Color.red);
            msgLabel.setText("⚠ Please fill all fields before submitting!");
            return;
        }

        String details = "Complaint Submitted Successfully!\n\n" +
                         "Name: " + name + "\n" +
                         "Email: " + email + "\n" +
                         "Phone: " + phone + "\n" +
                         "Category: " + category + "\n" +
                         "Priority: " + priority + "\n" +
                         "Details: " + complaint + "\n";

        // Try to insert into DB
        boolean saved = DatabaseConnection.insertComplaint(name, email, phone, category, priority, complaint);

        if (saved) {
            showDialog("Complaint Confirmation", details + "\nStored to database successfully.");
            msgLabel.setForeground(Color.green);
            msgLabel.setText("✔ Complaint submitted and stored in DB.");
            clearFields();
        } else {
            showDialog("Complaint Confirmation", details + "\n\nWarning: Could not store complaint to database. See console for details.");
            msgLabel.setForeground(Color.red);
            msgLabel.setText("⚠ Complaint submitted but NOT stored in DB.");
        }
    }

    // ----- Show Example Data -----
    private void showExampleData() {
        String sample = "Example Complaints:\n\n" +
                        "1. [High] Product Quality Issue - Broken item received.\n" +
                        "2. [Medium] Delivery Delay - Package arrived 3 days late.\n" +
                        "3. [Low] Customer Service - Response was slow.\n" +
                        "4. [High] Payment Problem - Amount deducted twice.\n" +
                        "5. [Medium] Technical Support - App keeps crashing.\n";
        showDialog("Sample Complaints", sample);
    }

    // ----- Reusable Dialog -----
    private void showDialog(String title, String message) {
        Dialog dialog = new Dialog(this, title, true);
        dialog.setLayout(new BorderLayout());
        TextArea text = new TextArea(message);
        text.setEditable(false);
        dialog.add(text, BorderLayout.CENTER);
        Button ok = new Button("Close");
        ok.addActionListener(ev -> dialog.dispose());
        dialog.add(ok, BorderLayout.SOUTH);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ----- Clear Fields -----
    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        categoryChoice.select(0);
        priorityChoice.select(0);
        complaintArea.setText("");
        msgLabel.setText("");
    }

    public static void main(String[] args) {
        new ComplaintRegisterSystem();
    }
}
