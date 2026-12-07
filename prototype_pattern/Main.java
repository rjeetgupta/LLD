import java.util.*;
// interface EmailTemplate {
//     void setContent(String content);
//     void send(String to);
// }

// class WelcomeEmail implements EmailTemplate {
//     private String content;
//     private String subject;

//     public WelcomeEmail() {
//         this.subject = "Welcome!";
//         this.content = "Hi, there, Thanks for joining us!";
//     }

//     @Override
//     public void setContent(String content) {
//         this.content = content;
//     }

//     @Override
//     public void send(String to) {
//         System.out.println("Sending to " + to + ": [" + subject + "] " + content);
//     }
// }


interface EmailTemplate extends Cloneable {
    EmailTemplate clone(); // Deep copy recommended
    void setContent(String content);
    void send(String to);
}

class WelcomeEmail implements EmailTemplate {
    private String content;
    private String subject;

    public WelcomeEmail() {
        this.subject = "Welcome!";
        this.content = "Hi, there, Thanks for joining us!";
    }

    @Override
    public EmailTemplate clone() {
        try {
            return (EmailTemplate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void send(String to) {
        System.out.println("Sending to " + to + ": [" + subject + "] " + content);
    }
}

class EmailTemplateRegistry {
    private static final Map<String, EmailTemplate> templates = new HashMap<>();

    static {
        templates.put("welcome", new WelcomeEmail());
        // Add more templates like "discount", 'feature update' etc
    }

    public static EmailTemplate getTemplate(String type) {
        return templates.get(type).clone(); // clone avoids modifying the original template
    }
}


public class Main {
    public static void main(String[] args) {
        EmailTemplate welcomeEmail = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail.setContent("Hi John, Thanks for joining us!");
        EmailTemplate welcomeEmail2 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail2.setContent("Hi Alice, Welcome aboard!");
        welcomeEmail.send("john@example.com");
        welcomeEmail2.send("alice@example.com");
    }
}