package org.key0.observator.Email;

public class Demo {
    public void config() {
        Editor editor = new Editor();

        LoggingListener logger = new LoggingListener(
                "log.txt",
                "Ktoś otworzył plik: %s");
        editor.events.subscribe("open", logger);

        EmailAlertsListener emailAlerts = new EmailAlertsListener(
                "bs316303@student.polsl.pl",
                "Ktoś zmodyfikował plik: %s");
        editor.events.subscribe("save", emailAlerts);

        editor.openFile("test.txt");
        editor.saveFile();
    }

    public static void main(String[] args) {
        new Demo().config();
    }
}
