package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class UserCompanyFacilitiesVO {

	private String userKey			= null;	// 사용자 고유키
	private String code				= null;	// 고유코드
	private String ctgrId			= null;	// 분류 아이디
	private String itemMaker		= null;	// 취급 ITEM MAKER
	private String majorClient		= null;	// 주요거래처
	private String majorDelivery	= null;	// 주요납품실적
	private String linkId			= null;	// PQ자료첨부
	private String note				= null;	// 비고
	private String delYn			= null;	// 삭제유무
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 수정일자
	private Timestamp upddate		= null;	// 작성자
	private Timestamp regdate		= null;	// 작성일자
	private Integer erpSeq			= null;	// erp 관리 시퀀스
	
}