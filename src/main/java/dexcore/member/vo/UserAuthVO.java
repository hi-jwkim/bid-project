package dexcore.member.vo;

import dexcore.common.vo.SearchVO;

public class UserAuthVO extends SearchVO{

	private int uno			= 0;	// 사용자 고유번호
	private String userId	= null;	// 사용자 아이디
	private String userName	= null;	// 사용자 이름
	private String userPwd	= null;	// 사용자 비밀번호
	private String teamName	= null;	// 팀명
	private String dutyName	= null;	// 직급
	private String email	= null;	// 이메일
	private String tel		= null;	// 전화
	private String cell		= null;	// 
	private String auth		= null;	// 구매프로그램 권한등급(등급이 없으면 일반직원)

	
	public int getUno() {
		return uno;
	}
	public void setUno(int uno) {
		this.uno = uno;
	}
	
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	public String getUserPwd() {
		return userPwd;
	}
	public void setUserPwd(String userPwd) {
		this.userPwd = userPwd;
	}
	
	
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	
	
	public String getDutyName() {
		return dutyName;
	}
	public void setDutyName(String dutyName) {
		this.dutyName = dutyName;
	}
	

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	
	
	public String getCell() {
		return cell;
	}
	public void setCell(String cell) {
		this.cell = cell;
	}

	
	public String getAuth() {
		return auth;
	}
	public void setAuth(String auth) {
		this.auth = auth;
	}
	
}