package dexcore.member.vo;

public class UserInfoVO {

	private Integer uno				= null;	// 직원 일련번호
	private Integer cno				= null;	// 회사 일련번호
	private String userKey			= null;	// 사용자 고유 키
	private String userId			= null;	// 사용자 아이디
	private String usernm			= null;	// 사용자 이름
	private String userType			= null;	// 사용자 구분
	
	private String tel				= null;	// 전화번호
	private String email			= null;	// 이메일
	
	private String[] arrUserKey		= null;
	private String[] arrUserRole	= null;
	

	public Integer getUno() {
		return uno;
	}
	public void setUno(Integer uno) {
		this.uno = uno;
	}

	
	public Integer getCno() {
		return cno;
	}
	public void setCno(Integer cno) {
		this.cno = cno;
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
	
	
	public String getUsernm() {
		return usernm;
	}
	public void setUsernm(String usernm) {
		this.usernm = usernm;
	}
	
	
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	

	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	
	public String[] getArrUserKey() {
		return arrUserKey;
	}
	public void setArrUserKey(String[] arrUserKey) {
		this.arrUserKey = arrUserKey;
	}
	
	
	public String[] getArrUserRole() {
		return arrUserRole;
	}
	public void setArrUserRole(String[] arrUserRole) {
		this.arrUserRole = arrUserRole;
	}
	
}