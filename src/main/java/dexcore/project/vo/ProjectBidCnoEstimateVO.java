package dexcore.project.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import dexcore.member.vo.UserCompanyManagerVO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.Timestamp;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProjectBidCnoEstimateVO {

	private Integer projectNo			= null;	// 프로젝트 번호
	private Integer bidNo				= null;	// 입찰 번호
	private Integer bidOrder			= null;	// 입찰 차수
	private Integer estimateOrder		= null;	// 최종견적 차수
	private Integer cno					= null;	// 업체 고유번호
	private String cnoManagerCode		= null;	// 영업담당자 고유번호
	private Long bidMoney				= null;	// 투찰 금액
	
	private String estimateId			= null;	// 견적서 파일 아이디
	private String resultId				= null;	// 결과서 파일 아이디

	private String inappropriateYn		= null;	// 부적합 유무
	
	private String upduser				= null;	// 수정자
	private String reguser				= null;	// 작성자
	private Timestamp upddate			= null;	// 수정일자
	private Timestamp regdate			= null;	// 작성일자

	private String cnoState				= null;	// 업체 상태
	private String tempCnoState			= null;	// 업체 상태 임시
	private String companyKor			= null;	// 업체명
	private String userKey				= null;	// 사용자 고유 키
	
	private String temp					= null;	// 임시 유무
	private String bidEnd				= null;
	
	private Integer[] arrCno			= null;
	private String[] arrFileSn			= null;	
	private String[] arrInappropriateYn	= null;
	private UserCompanyManagerVO cnoManager = null;
	
}