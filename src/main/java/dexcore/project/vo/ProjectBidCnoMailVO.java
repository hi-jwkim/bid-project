package dexcore.project.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProjectBidCnoMailVO extends ProjectBidCnoVO{

    private String submitted;           // 견적 제출 여부
    private String email;               // 대표 이메일

    private String inappropriateYn;     // 부적합 여부
    private String isWin;               // 낙찰 여부
    private Long bidMoney;              // 견적 금액

}
