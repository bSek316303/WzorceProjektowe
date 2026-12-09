package org.key0.observator.Email;

public class EmailAlertsListener implements EventListener {
    private String email;
    private String message;
    private EmailService emailService;

    public EmailAlertsListener(String email, String message) {
        this.email = email;
        this.message = message;
        emailService = new EmailService();
    }

    @Override
    public void update(String filename) {
        String emailMessage = message.replace("%s", filename);
        System.out.println("Wysyłanie e-maila do: " + email);
        System.out.println("Treść: " + emailMessage);
        emailService.sendEmail(email, "zmiana w pliku", emailMessage);
    }
}