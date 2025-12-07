package com.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailUtil {
    public static void sendEmail(String to, String subject, String body) {
        // 配置邮件服务器信息
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.qq.com"); // QQ 邮箱 SMTP 服务器地址
        props.put("mail.smtp.port", "587"); // QQ 邮箱 SMTP 端口
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // 强制使用 TLSv1.2

        // 创建 Authenticator 对象
        Authenticator authenticator = new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("1769738487@qq.com", "xmpxdyoljbxpcbji"); // 替换为你的邮箱和授权码
            }
        };

        // 创建会话
        Session session = Session.getInstance(props, authenticator);

        try {
            // 创建邮件
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("1769738487@qq.com")); // 替换为你的邮箱
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);

            // 发送邮件
            Transport.send(message);
            System.out.println("邮件发送成功！");
        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("邮件发送失败：" + e.getMessage());
        }
    }
}