package dexcore.notification.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@RequiredArgsConstructor
public class NotificationReadVO {

    private Integer idx;
    private Integer notiId;
    private String readUserKey;
    private Timestamp readDate;

    @Builder
    public NotificationReadVO(
        Integer idx,
        Integer notiId,
        String readUserKey,
        Timestamp readDate
    ) {
        this.idx = idx;
        this.notiId = notiId;
        this.readUserKey = readUserKey;
        this.readDate = readDate;
    }

}
