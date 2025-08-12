package dexcore.project.vo;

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
public class ProjectBidCnoVO {

	private Integer projectNo		= null;	// 프로젝트 번호
	private Integer bidNo			= null;	// 입찰 번호
	private Integer bidOrder		= null;	// 입찰 차수
	private Integer estimateOrder	= null;	// 최종견적 차수
	private Integer cno				= null;	// 업체 번호

	private String cnoState			= null;	// 업체 처리 상태 
	private String userId			= null;	// 사업자 번호
	private String userKey			= null;	// 사용자 고유키
	private String companyKor		= null;	// 회사명(국문)
	private String ceo				= null;	// 대표자명
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 작성자
	private String giveupReason		= null; // 포기 사유
	private Timestamp upddate		= null;	// 수정 일자
	private Timestamp regdate		= null;	// 업체 추가 시간
	private Timestamp giveupRegdate	= null;	// 포기 일자
	
	private Integer[] arrCno		= null;

	@Builder
	public ProjectBidCnoVO(
		Integer projectNo,
		Integer bidNo,
		Integer bidOrder,
		Integer estimateOrder,
		Integer cno,
		String cnoState,
		String userId,
		String userKey,
		String companyKor,
		String ceo,
		String upduser,
		String reguser,
		String giveupReason,
		Timestamp upddate,
		Timestamp regdate,
		Timestamp giveupRegdate
	) {
		this.projectNo = projectNo;
		this.bidNo = bidNo;
		this.bidOrder = bidOrder;
		this.estimateOrder = estimateOrder;
		this.cno = cno;
		this.cnoState = cnoState;
		this.userId = userId;
		this.userKey = userKey;
		this.companyKor = companyKor;
		this.ceo = ceo;
		this.upduser = upduser;
		this.reguser = reguser;
		this.giveupReason = giveupReason;
		this.upddate = upddate;
		this.regdate = regdate;
		this.giveupRegdate = giveupRegdate;

	}
	
}