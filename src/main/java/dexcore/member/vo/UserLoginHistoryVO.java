package dexcore.member.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class UserLoginHistoryVO extends SearchVO {

	
	private static final long serialVersionUID = -5922257964802524338L;

	private String lhId			= null;	// 히스토리 아이디
	private String userKey		= null;	// 사용자 고유키
	private String userId		= null;	// 로그인 아이디
	private String loginSuccess	= null;	// 로그인 성공유무
	private String loginFailed	= null;	// 실패 사유
	private String ip			= null;	// 아이피
	private Timestamp regdate	= null;	// 작성일자
	
	public UserLoginHistoryVO() {
		super();
	}

	
	public String getLhId() {
		return lhId;
	}
	public void setLhId(String lhId) {
		this.lhId = lhId;
	}

	
	public String getUserKey() {
		return userKey;
	}
	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getLoginSuccess() {
		return loginSuccess;
	}
	public void setLoginSuccess(String loginSuccess) {
		this.loginSuccess = loginSuccess;
	}
	
	
	public String getLoginFailed() {
		return loginFailed;
	}
	public void setLoginFailed(String loginFailed) {
		this.loginFailed = loginFailed;
	}


	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}

}