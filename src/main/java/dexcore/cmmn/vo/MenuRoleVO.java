package dexcore.cmmn.vo;

import java.sql.Timestamp;

public class MenuRoleVO{

	private String menuId		= null;	// 메뉴 아이디
	private String roleCd		= null;	// 권한 코드
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 작성자
	private Timestamp upddate	= null;	// 수정일자
	private Timestamp regdate	= null;	// 작성일자

	private String[] arrMenuId	= null;
	private String[] arrUseYn	= null;
	private String[] arrRoles	= null;
	
	
	public String getMenuId() {
		return menuId;
	}
	public void setMenuId(String menuId) {
		this.menuId = menuId;
	}
	
	
	public String getRoleCd() {
		return roleCd;
	}
	public void setRoleCd(String roleCd) {
		this.roleCd = roleCd;
	}
	
	
	public String getUpduser() {
		return upduser;
	}
	public void setUpduser(String upduser) {
		this.upduser = upduser;
	}
	
	
	public String getReguser() {
		return reguser;
	}
	public void setReguser(String reguser) {
		this.reguser = reguser;
	}
	
	
	public Timestamp getUpddate() {
		return upddate;
	}
	public void setUpddate(Timestamp upddate) {
		this.upddate = upddate;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
	
	public String[] getArrMenuId() {
		return arrMenuId;
	}
	public void setArrMenuId(String[] arrMenuId) {
		this.arrMenuId = arrMenuId;
	}
	
	
	public String[] getArrUseYn() {
		return arrUseYn;
	}
	public void setArrUseYn(String[] arrUseYn) {
		this.arrUseYn = arrUseYn;
	}
	
	
	public String[] getArrRoles() {
		return arrRoles;
	}
	public void setArrRoles(String[] arrRoles) {
		this.arrRoles = arrRoles;
	}
	
}