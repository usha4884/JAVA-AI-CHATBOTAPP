import javax.swing.*;
import java.awt.*;

public class ChatbotApp extends JFrame {

    JTextArea chatArea;
    JTextField inputField;

    public ChatbotApp() {

        setTitle("AI Chatbot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        inputField = new JTextField();
        JButton sendButton = new JButton("Send");
        JButton clearButton = new JButton("Clear Chat");

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        bottomPanel.add(clearButton, BorderLayout.WEST);

        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! Welcome to AI Chatbot.\n");
        chatArea.append("Bot: Ask me anything!\n\n");

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> {
            chatArea.setText("Bot: Chat cleared!\n\n");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String reply = getResponse(message.toLowerCase());

        chatArea.append("Bot: " + reply + "\n\n");

        inputField.setText("");
    }

    String getResponse(String msg) {

        if (msg.contains("hello") || msg.contains("hi")
                || msg.contains("hey")) {
            return "Hello! How can I help you?";
        }

        else if (msg.contains("your name")
                || msg.contains("who are you")) {
            return "I am your Java AI Chatbot.";
        }

        else if (msg.contains("how are you")) {
            return "I am doing great! Thank you for asking.";
        }

        else if (msg.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }

        else if (msg.contains("python")) {
            return "Python is a simple and powerful programming language.";
        }

        else if (msg.contains("ai")
                || msg.contains("artificial intelligence")) {
            return "AI means Artificial Intelligence.";
        }

        else if (msg.contains("college")) {
            return "College is a place to learn and develop skills.";
        }
else if (msg.contains("yes")) {
    return "Great! How can I help you?";
}
else if (msg.contains("bye")) {
    return "Goodbye! Have a nice day!";
}
else if (msg.contains("no")) {
    return "Okay, no problem!";
}
else if (msg.contains("ok")) {
    return "Okay! Let me know if you need anything.";
}
else if (msg.contains("how are you")) {
    return "I am fine! Thank you for asking.";
}
else if (msg.contains("your name")) {
    return "My name is AI Chatbot. Nice to meet you!";
}
else if (msg.contains("good morning")) {
    return "Good morning! Have a wonderful day!";
}

        else if (msg.contains("thank")) {
            return "You're welcome! Happy to help.";
        }

        else if (msg.contains("time")) {
            return "Please check your device clock for the current time.";
        }

        else if (msg.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand. Please ask another question.";
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ChatbotApp();
        });
    }
}