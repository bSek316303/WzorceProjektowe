package org.key0.observator.Email;

import io.mailtrap.client.MailtrapClient;
import io.mailtrap.config.MailtrapConfig;
import io.mailtrap.factory.MailtrapClientFactory;
import io.mailtrap.model.request.emails.Address;
import io.mailtrap.model.request.emails.MailtrapMail;

import java.util.List;

// KOD TESTOWY, KTÓRY UDOSTĘPNIA PLATFORMA.
public class MailtrapJavaSDKTest {

    private static final String TOKEN = "1b6c945e94d1d81884a6a6a5b3df6d9e";

    public static void main(String[] args) {
        final MailtrapConfig config = new MailtrapConfig.Builder()
                .token(TOKEN)
                .build();

        final MailtrapClient client = MailtrapClientFactory.createMailtrapClient(config);

        final MailtrapMail mail = MailtrapMail.builder()
                .from(new Address("hello@demomailtrap.co", "Mailtrap Test"))
                .to(List.of(new Address("bs316303@student.polsl.pl")))
                .subject("You are awesome!")
                .text("Congrats for sending test email with Mailtrap!")
                .category("Integration Test")
                .build();

        try {
            System.out.println(client.send(mail));
        } catch (Exception e) {
            System.out.println("Caught exception : " + e);
        }
    }
}
