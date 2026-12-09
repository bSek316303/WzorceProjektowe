package org.key0.observator.Email;

import io.mailtrap.client.MailtrapClient;
import io.mailtrap.config.MailtrapConfig;
import io.mailtrap.factory.MailtrapClientFactory;
import io.mailtrap.model.request.emails.Address;
import io.mailtrap.model.request.emails.MailtrapMail;

import java.util.List;

public class EmailService {

    private static final String TOKEN = "1b6c945e94d1d81884a6a6a5b3df6d9e";
    private final MailtrapClient client;

    public EmailService() {
        final MailtrapConfig config = new MailtrapConfig.Builder()
                .token(TOKEN)
                .build();
        this.client = MailtrapClientFactory.createMailtrapClient(config);
    }

    public void sendEmail(String recipientEmail, String subject, String bodyText) {
        try {
            final MailtrapMail mail = MailtrapMail.builder()
                    .from(new Address("hello@demomailtrap.co", "Observer System"))
                    .to(List.of(new Address(recipientEmail)))
                    .subject(subject)
                    .text(bodyText)
                    .category("System Alert")
                    .build();

            System.out.println(client.send(mail));
            System.out.println("E-mail został pomyślnie wysłany przez Mailtrap do: " + recipientEmail);

        } catch (Exception e) {
            System.err.println("Błąd podczas wysyłania e-maila przez Mailtrap: " + e);
        }
    }
}
