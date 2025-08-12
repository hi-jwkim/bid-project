package dexcore.member.vo;

import java.sql.Timestamp;

public class UserRoleVO {
	
	private String userKey		= "";	// 사용자 키
	private String roleCd		= "";	// Role
	private String reguser		= "";	// 작성자
	private Timestamp regdate	= null;	// 작성일자

	
	public String getUserKey() {
		return userKey;
	}
	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	
	
	public String getRoleCd() {
		return roleCd;
	}
	public void setRoleCd(String roleCd) {
		this.roleCd = roleCd;
	}
	
	
	public String getReguser() {
		return reguser;
	}
	public void setReguser(String reguser) {
		this.reguser = reguser;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
}