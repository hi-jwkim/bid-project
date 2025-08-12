package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HandlingItemVO {


	private int lvl				= 0;	// 레벨
	private int isLeaf			= 0;	// 자식 유무
	private int orders			= 1;	// 순번
	private String ctgrId		= null;	// 분류 아이디
	private String ctgrUpId		= null;	// 분류 상위 아이디
	private String ctgrNm		= null;	// 분류명
	private String delYn		= null;	// 삭제유무
	private String ctgrNoPath	= null;	// 분류 번호 패스
	private String ctgrNmPath	= null;	// 분류 명 패스
	private String viewType		= null;	// 조회 구분
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 수정일자
	private Timestamp upddate	= null;	// 작성자
	private Timestamp regdate	= null;	// 작성일자

	private String[] arrCtgrId	= null;
	private String[] arrOrders	= null;

	private String pathNm = null; // 경로명
	private String pathId = null; // ID 경로명

	private List<HandlingItemVO> childList = new ArrayList<>();
}