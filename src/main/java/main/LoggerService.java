package main;

import java.io.IOException;
import java.util.logging.*;
import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class LoggerService {

    private static final Logger logger = Logger.getLogger("GameRoomLogger");

    static {
        try {
            FileHandler fileHandler = new FileHandler("app.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            System.err.println("Не вдалося ініціалізувати логгер: " + e.getMessage());
        }
    }

    public static void info(String msg) {
        logger.info(msg);
    }

    public static void warning(String msg) {
        logger.warning(msg);
    }

    public static void error(String msg, Exception e) {
        logger.severe(msg + " | " + e.getMessage());
        sendCriticalEmail(msg, e);
    }

    private static void sendCriticalEmail(String message, Exception ex) {
        String to = "viktoriastasyshynn@gmail.com";
        String from = "viktoriastasyshynn@gmail.com";
        String pass = "ojdrczgxlqyexfqn";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.put("mail.smtp.user", from);
        props.put("mail.smtp.password", pass);

        Session session = Session.getInstance(props,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, pass);
                    }
                });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(from));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            msg.setSubject("CRITICAL ERROR in GameRoom");
            msg.setText("Помилка: " + message + "\n\n" + "Виняток: " + ex.toString());

            Transport.send(msg);

        } catch (Exception e) {
            logger.severe("Не вдалося надіслати email: " + e.getMessage());
        }
    }
}
