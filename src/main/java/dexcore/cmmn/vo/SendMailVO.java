package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.BeanUtils;
import dexcore.common.util.FileUtil;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Getter
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SendMailVO {

    private String kind;            // 메일 양식 유형
    private String sendTime;        // 발송 시간
    private String receiverEmail;   // 수신자 이메일
    private List<String> ccList;    // 참조 리스트
    private List<String> bccList;   // 숨은참조 리스트
    private final String siteAdminEmail = "jwkim2412@htenc.co.kr";
    private String mailForm = "";

    @Builder
    public SendMailVO(String kind, String receiverEmail, List<String> ccList, List<String> bccList, String mailFormFileName) {
        FileProp fileProp = (FileProp) BeanUtils.getBean("fileProp");

        this.kind = kind;
        this.sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.receiverEmail = receiverEmail;
        this.ccList = ccList;
        this.bccList = bccList;
        try {
            this.mailForm = FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), Optional.ofNullable(mailFormFileName).orElse("common_form.htm") ));
        } catch (Exception e) {
            this.mailForm = "";
            e.printStackTrace();
        }
    }

}
