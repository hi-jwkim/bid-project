package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@SuperBuilder
public class MailQueueSearchVO extends MailQueueVO{

    private String dateType;
    private String searchDate;

    public MailQueueSearchVO(
        Integer idx,
        String group,
        String dateType,
        String searchDate
    ) {
        this.setIdx(idx);
        this.setGroup(group);
        this.dateType = dateType;
        this.searchDate = searchDate;
    }
}
