package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.bouncycastle.util.Times;

import java.sql.Timestamp;

@Getter
@Setter
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@SuperBuilder
public class MailQueueVO {

    private Integer idx;                // 큐 인덱스
    private String group;               // 큐 그룹
    private String subject;             // 메일 제목
    private String senderId;            // 발신자 키값
    private String senderEmail;         // 발신자 이메일 주소
    private String receiverId;          // 수신자 키값
    private String receiverEmail;       // 수신자 이메일 주소
    private String receiverType;        // 수신자 타입
    private String sendYn;              // 발송 여부 ( "S", "F", "N" )
    private String failRsn;             // 발송 실패 사유
    private Timestamp sendTime;         // 발송 시도 시간
    private String opt1;                // 옵션1
    private String opt2;                // 옵션2
    private String opt3;                // 옵션1
    private String opt4;                // 옵션4
    private String opt5;                // 옵션5
    private String opt6;                // 옵션6
    private String refDirPath;          // 참조파일 디렉토리 경로
    private String refFileName;         // 참조파일 이름
    private Timestamp regTime;          // 큐 등록시간

    public MailQueueVO(
        Integer idx,
        String group,
        String subject,
        String senderId,
        String receiverId,
        String receiverType,
        String sendYn,
        String failRsn,
        Timestamp sendTime,
        String opt1,
        String opt2,
        String opt3,
        String opt4,
        String opt5,
        String opt6,
        String refDirPath,
        String refFileName,
        Timestamp regTime
    ) {
        this.idx = idx;
        this.group = group;
        this.subject = subject;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.receiverType = receiverType;
        this.sendYn = sendYn;
        this.failRsn = failRsn;
        this.sendTime = sendTime;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.opt5 = opt5;
        this.opt6 = opt6;
        this.refDirPath = refDirPath;
        this.refFileName = refFileName;
        this.regTime = regTime;
    }
}
