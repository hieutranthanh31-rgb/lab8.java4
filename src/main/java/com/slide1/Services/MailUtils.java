package com.slide1.Services;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class MailUtils {
    public static void send(String to, String subject, String body) throws Exception {
        // 1. Cấu hình Server Gmail (SMTP)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

        // 2. Thông tin tài khoản gửi (Dùng Gmail của Hiếu)
        // LƯU Ý: Phải dùng "Mật khẩu ứng dụng" 16 ký tự, không dùng mật khẩu chính
        final String username = "hieutranthanh31@gmail.com"; 
        final String password = "pbyw sixe xznj hvea"; 

        // 3. Tạo phiên làm việc
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        // 4. Soạn nội dung Mail
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(username));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        // Gửi dạng HTML để có thể xuống dòng hoặc in đậm
        message.setContent(body, "text/html; charset=utf-8");

        // 5. Gửi đi
        Transport.send(message);
    }
}