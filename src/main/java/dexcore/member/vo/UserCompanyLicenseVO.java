package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class UserCompanyLicenseVO {

	private String userKey				= null;	// 사용자 고유 키
	private String code					= null;	// 고유 코드
	private String business				= null;	// 업종명
	private String mainField			= null;	// 주력분야
	private String registerNumber		= null;	// 등록번호
	private String registerDate			= null;	// 등록일자
	private String issuingInstitution	= null;	// 발행기관
	private String linkId				= null;	// 사본파일
	private String delYn				= null;	// 삭제유무
	private String upduser				= null;	// 수정자
	private String reguser				= null;	// 수정일자
	private Timestamp upddate			= null;	// 작성자
	private Timestamp regdate			= null;	// 작성일자
	private Integer erpSeq				= null; // erp 관리 시퀀스
	
}