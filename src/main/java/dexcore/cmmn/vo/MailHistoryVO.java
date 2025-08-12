package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.sql.Timestamp;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
/**
 * 메일 전송 이력 VO
 */
public class MailHistoryVO {

    private Integer idx;
    private String group;
    private String resultCode;
    private String failRsn;
    private Timestamp regDate;

    @Builder
    public MailHistoryVO(
        Integer idx,
        String group,
        String resultCode,
        String failRsn,
        Timestamp regDate
    ) {
        this.idx = idx;
        this.group = group;
        this.resultCode = resultCode;
        this.failRsn = failRsn;
        this.regDate = regDate;
    }
}
