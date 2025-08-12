package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@RequiredArgsConstructor
public class SmtpVO {

    private final String smtpServerHost = "htenc-co-kr.mail.protection.outlook.com";
    private final String smtpSenderId = "noreply@htenc.co.kr";
    private final String smtpSenderPw = "noreply00";

    private String group;                   // 메일 키값

    private List<String> toList;            // 수신자 리스트
    private List<String> ccList;            // 참조 리스트
    private List<String> bccList;           // 숨은참조 리스트

    private String mailSubject;             // 메일 제목
    private String content;                 // 메일 내용

    @Builder
    public SmtpVO(
        List<String> toList,
        List<String> ccList,
        List<String> bccList,
        String group,
        String mailSubject,
        String content
    ) {
        this.toList = toList;
        this.ccList = ccList;
        this.bccList = bccList;
        this.group = group;
        this.mailSubject = mailSubject;
        this.content = content;
    }
}
