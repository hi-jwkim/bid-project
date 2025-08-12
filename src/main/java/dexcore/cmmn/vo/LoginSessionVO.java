package dexcore.cmmn.vo;

import java.sql.Timestamp;

public class LoginSessionVO {

	private String userId		= null;	// 사용자 아이디
	private String sessionId	= null;	// 세션 아이디
	private Timestamp regdate	= null;	// 일자

	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
}