package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class UserCompanyServiceVO {

	private String userKey				= null;	// 사용자 고유키
	private String code					= null;	// 고유코드
	private String ctgrId				= null;	// 분류 아이디
	private String manpower				= null;	// 인력현황(상시/가용)
	private String certified			= null;	// 면허(자격)현황
	private String equipment			= null;	// 보유장비(프로그램등)
	private String dateOfEstablishment	= null;	// 설립일자
	private String note					= null;	// 비고
	private String delYn				= null;	// 삭제유무
	private String upduser				= null;	// 수정자
	private String reguser				= null;	// 수정일자
	private Timestamp upddate			= null;	// 작성자
	private Timestamp regdate			= null;	// 작성일자
	private Integer erpSeq				= null;	// erp 관리 시퀀스

}