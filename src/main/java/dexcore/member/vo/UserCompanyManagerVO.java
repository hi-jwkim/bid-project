package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class UserCompanyManagerVO {

	private String userKey		= null;	// 사용자 고유키
	private String code			= null;	// 고유코드
	private String userName		= null; // 이름
	private String duty			= null; // 직함
	private String task			= null; // 담당
	private String salesGubun	= null;	// 영업 구분
	private String tel			= null; // 전화
	private String managerTel	= null;	// 전화(협력업체가입시 필요)
	private String hp			= null; // 휴대전화
	private String email		= null; // 이메일
	private String managerEmail	= null;	// 이메일(협력업체가입시 필요)
	private String note			= null; // 메모
	private String delYn		= null;	// 삭제유무
	private String upduser		= null; // 수정자

	private String reguser		= null; // 작성자
	private Timestamp upddate	= null; // 수정일자
	private Timestamp regdate	= null; // 작성일자

	private Integer cno = null;
	private Integer erpManagerCno = null;

}
