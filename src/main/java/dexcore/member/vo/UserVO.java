package dexcore.member.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserVO  {

	private int loginFailedCnt		= 0;	// 로그인 실패 횟수
	private String userKey			= null;	// 사용자 키
	private String userId			= null;	// 아이디
	private String passwd			= null;	// 비밀번호
	private String passwdRe			= null;	// 비밀번호 확인
	private String approval			= null;	// 승인 여부
	private String userState		= null;	// 사용자 상태
	private String passwdUpduser	= null;	// 비밀번호 최종 수정자
	private String passwdUpddate	= null;	// 비밀번호 최종 수정일자
	private String managerYn		= null;	// 운영자 유무
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 작성자
	private String staff			= null;	// 본사직원 유무
	private String staffRole		= null;	// 본사직원 권한
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 작성일자

	private String[] arrUserKey		= null;

	private Integer idx = null;
	private String denyReason = null;
	private String refReason = null;

	private Integer refUno			= null; // 추천인 번호
	private String refName			= null; // 추천인 이름
	private String refEmail			= null; // 추천인 이메일
	
	private Integer approvalUno = null;	// 최종승인자 번호
	private String approvalName		= null; // 최종승인자 이름

	@Builder
	public UserVO(
		int loginFailedCnt,
		String userKey,
		String userId,
		String passwd,
		String passwdRe,
		String approval,
		String userState,
		String passwdUpduser,
		String passwdUpddate,
		String managerYn,
		String upduser,
		String reguser,
		String staff,
		String staffRole,
		Timestamp upddate,
		Timestamp regdate,
		Integer idx,
		String denyReason,
		Integer refUno,
		String refName,
		String refEmail
	) {
		this.loginFailedCnt = loginFailedCnt;
		this.userKey = userKey;
		this.userId = userId;
		this.passwd = passwd;
		this.passwdRe = passwdRe;
		this.approval = approval;
		this.userState = userState;
		this.passwdUpduser = passwdUpduser;
		this.passwdUpddate = passwdUpddate;
		this.managerYn = managerYn;
		this.upduser = upduser;
		this.reguser = reguser;
		this.staff = staff;
		this.staffRole = staffRole;
		this.upddate = upddate;
		this.regdate = regdate;
		this.idx = idx;
		this.denyReason = denyReason;
		this.refUno = refUno;
		this.refName = refName;
		this.refEmail = refEmail;
	}

}