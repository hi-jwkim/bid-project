package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@RequiredArgsConstructor
public class MailVO {

    private String group;           // 메일 그룹
    private String mailFormType;    // 메일 양식 코드
    private Integer projectNo;      // 프로젝트 번호
    private String projectName;     // 프로젝트명
    private Integer bidNo;          // 입찰 번호
    private String bidName;         // 입찰명
    private String bidType;         // 입찰 유형 (01-공개입찰, 02-지명입찰)
    private String bidState;        // 입찰 진행 상태 코드
    private Integer bidOrder;       // 최근 견적 차수
    private Integer estimateOrder;  // 최근 최종견적 차수
    private String bidBegin;        // 견적시작일
    private String bidEnd;          // 견적종료일
    private Integer contractNo;     // 계약 번호
    private String contractName;    // 계약명
    private String createUno;       // 구매담당자 uno
    private String createName;      // 구매담당자명
    private String createEmail;     // 구매담당자 email
    private String createTel;       // 구매담당자 연락처
    private String leUno;           // 기술담당자 uno
    private String leName;          // 기술담당자명
    private String leEmail;         // 기술담당자 email
    private String inappropriateYn; // 부적합 여부
    private Integer cno;            // 협력업체 cno
    private String userKey;         // 협력업체 userKey
    private String companyKor;      // 협력업체명
    private String companyEmail;    // 협력업체 대표 이메일
    private String staffName;       // 협력업체 담당자명
    private String staffEmail;      // 협력업체 담당자 이메일
    private String cnoState;        // 협력업체 입찰 상태
    private Integer compBidOrder;    // 협력업체가 가장 최근에 참여한 입찰 차수
    private Integer compEstimateOrder;// 협력업체가 가장 최근에 참여한 최종견적 차수
    private Long bidMoney;          // 견적/재견적/최종견적 금액
    private String bidMoneyUnit;    // 금액 단위
    private String denyRsn;         // 반려사유
    private String revenueStamp;    // 수입인지 여부
    private String isWin;           // 낙찰 여부

    private final String siteAdminEmail = "jwkim2412@htenc.co.kr";

    @Builder
    public MailVO(
        String group,
        String mailFormType,
        Integer projectNo,
        String projectName,
        Integer bidNo,
        String bidName,
        String bidType,
        String bidState,
        Integer bidOrder,
        Integer estimateOrder,
        String bidBegin,
        String bidEnd,
        Integer contractNo,
        String contractName,
        String createUno,
        String createName,
        String createEmail,
        String createTel,
        String leUno,
        String leName,
        String leEmail,
        String inappropriateYn,
        Integer cno,
        String userKey,
        String companyKor,
        String companyEmail,
        String cnoState,
        Long bidMoney,
        String bidMoneyUnit,
        String denyRsn,
        String staffName,
        String staffEmail,
        String revenueStamp
    ) {
        this.group = group;
        this.mailFormType = mailFormType;
        this.projectNo = projectNo;
        this.projectName = projectName;
        this.bidNo = bidNo;
        this.bidName = bidName;
        this.bidType = bidType;
        this.bidState = bidState;
        this.bidOrder = bidOrder;
        this.estimateOrder = estimateOrder;
        this.bidBegin = bidBegin;
        this.bidEnd = bidEnd;
        this.contractNo = contractNo;
        this.contractName = contractName;
        this.createUno = createUno;
        this.createName = createName;
        this.createEmail = createEmail;
        this.createTel = createTel;
        this.leUno = leUno;
        this.leName = leName;
        this.leEmail = leEmail;
        this.inappropriateYn = inappropriateYn;
        this.cno = cno;
        this.userKey = userKey;
        this.companyKor = companyKor;
        this.companyEmail = companyEmail;
        this.cnoState = cnoState;
        this.bidMoney = bidMoney;
        this.bidMoneyUnit = bidMoneyUnit;
        this.denyRsn = denyRsn;
        this.staffName = staffName;
        this.staffEmail = staffEmail;
        this.revenueStamp = revenueStamp;
    }
}
