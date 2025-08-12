package dexcore.common.util;

import dexcore.cmmn.service.MailHistoryService;
import dexcore.cmmn.vo.MailHistoryVO;
import dexcore.cmmn.vo.SmtpVO;
import dexcore.member.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.MimeMessageHelper;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.Random;

@Slf4j
public class SmtpUtil {

    private static MailHistoryService mailHistoryService =
            (MailHistoryService) BeanUtils.getBean("mailHistoryService");

    private static UserService userService =
            (UserService) BeanUtils.getBean("userService");

    public static boolean sendMail(SmtpVO smtpVO) {
        boolean result = true;
        String resultCode = "F";
        StringBuilder failRsn = new StringBuilder();

        try {
            String smtpServerHost = smtpVO.getSmtpServerHost();
            String smtpSenderId = smtpVO.getSmtpSenderId();
            String smtpSenderPw = smtpVO.getSmtpSenderPw();

            /* smtp properties 객체 생성 start */
            Properties smtpProps = new Properties();
            smtpProps.put("mail.smtp.auth", "true");
            smtpProps.put("mail.smtp.host", smtpServerHost);
            smtpProps.put("mail.smtp.port", 25);
            if(System.getProperty("spring.profiles.active").equals("prod")) {
                smtpProps.put("mail.smtp.starttls.enable", "true");
                smtpProps.put("mail.smtp.socketFactory.fallback", "true");
                smtpProps.put("mail.smtp.ssl.protocols", "TLSv1.2");
                smtpProps.put("mail.smtp.ssl.trust", smtpServerHost);
            } else {
                smtpProps.put("mail.debug", true);
            }
            /* smtp properties 객체 설정 end */

            /* smtp 세션 생성 start */
            Session smtpSession = Session.getInstance(smtpProps, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(smtpSenderId, smtpSenderPw);
                }
            });
            /* smtp 세션 생성 end */

            /* MIME 객체 생성 start */
            Message msg = new MimeMessage(smtpSession);
            msg.setContent(smtpVO.getContent(),"text/html;charset=UTF-8");
            msg.setSubject(smtpVO.getMailSubject());
            msg.setFrom(new InternetAddress(smtpSenderId));

            msg.addRecipients(Message.RecipientType.TO, InternetAddress.parse(String.join(",", smtpVO.getToList())));
            Optional.ofNullable(smtpVO.getCcList()).ifPresent(ccList -> {
                if(!ccList.isEmpty()) {
                    try {
                        msg.addRecipients(Message.RecipientType.CC, InternetAddress.parse(String.join(",", ccList)));
                        // 참조 추가
                    } catch (Exception e) {
                        failRsn.append(e.getMessage());
                        failRsn.append(";");
                        e.printStackTrace();
                    }
                }
            });
            Optional.ofNullable(smtpVO.getBccList()).ifPresent(bccList -> {
                if(!bccList.isEmpty()) {
                    try {
                        // 숨긴참조 추가
                        msg.addRecipients(Message.RecipientType.BCC, InternetAddress.parse(String.join(",", bccList)));
                    } catch (Exception e) {
                        failRsn.append(e.getMessage());
                        failRsn.append(";");
                        e.printStackTrace();
                    }
                }
            });
            /* MIME 객체 생성 end */

            /* 전송 start */
            Transport.send(msg);
            /* 전송 end */

            resultCode = "S";

        } catch (Exception e) {
            failRsn.append(e.getMessage());
            failRsn.append(";");
            e.printStackTrace();
            result = false;
        } finally {
            mailHistoryService.historyIns(
                    MailHistoryVO.builder().group(String.valueOf(smtpVO.getGroup())).resultCode(resultCode).failRsn(failRsn.toString()).build()
            );
        }

        return result;
    }

    public static boolean sendPasswordMail(String userId, List<String> mailLst) {
        // 사용자 이메일 계정 정보
        final String smtpServerHost = "htenc-co-kr.mail.protection.outlook.com";
        final String smtpSenderId = "noreply@htenc.co.kr";
        final String smtpSenderPw = "noreply00";

        /* smtp properties 객체 생성 start */
        Properties smtpProps = new Properties();
        smtpProps.put("mail.smtp.auth", "true");
        smtpProps.put("mail.smtp.host", smtpServerHost);
        smtpProps.put("mail.smtp.port", 25);
        if(System.getProperty("spring.profiles.active").equals("prod")) {
            smtpProps.put("mail.smtp.starttls.enable", "true");
            smtpProps.put("mail.smtp.socketFactory.fallback", "true");
            smtpProps.put("mail.smtp.ssl.protocols", "TLSv1.2");
            smtpProps.put("mail.smtp.ssl.trust", smtpServerHost);
        } else {
            smtpProps.put("mail.debug", true);
        }
        /* smtp properties 객체 설정 end */

        /* smtp 세션 생성 start */
        Session smtpSession = Session.getInstance(smtpProps, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(smtpSenderId, smtpSenderPw);
            }
        });
        /* smtp 세션 생성 end */

        try {
            String subject = "전자입찰시스템 비밀번호 찾기 인증번호";
            // 수신자에게 보낼 인증번호 생성
            String verificationCode = generateRandomString();
            // 인증번호 저장
            userService.insertMailCerti(userId, verificationCode);
            // 각각의 수신자에 대해 이메일을 발송
            for(String mail: mailLst){
                // 새로운 MimeMessage 인스턴스 생성
                Message message = new MimeMessage(smtpSession);
                // 보내는 사람 설정
                message.setFrom(new InternetAddress(smtpSenderId));
                // 받는 사람 주소 설정 (단일 수신자)
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(mail));
                // 제목 설정
                message.setSubject(subject);

                // HTML 형식 본문 생성 (인증번호 부분은 파란색 표시)
                String htmlContent = "<p>아래의 인증번호를 입력하여 주세요.</p>" +
                        "<p>인증번호: <span style='color:blue;'>" + verificationCode + "</span></p>";

                // HTML 내용 지정 (두 번째 인자 true : HTML 형식)
                message.setContent(htmlContent, "text/html;charset=UTF-8");

                // 메일 전송
                Transport.send(message);
            }

            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String generateRandomString() {
        final String CHARACTERS = "123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        final int LENGTH = 6;

        Random random = new Random();
        StringBuilder sb = new StringBuilder(LENGTH);

        for (int i = 0; i < LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }
}
