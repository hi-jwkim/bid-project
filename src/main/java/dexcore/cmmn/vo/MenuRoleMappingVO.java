package dexcore.cmmn.vo;

public class MenuRoleMappingVO {

	private String securityPattern	= null;
	private String roleCd			= null;
	
	public MenuRoleMappingVO() {
	}
	
	public MenuRoleMappingVO(String _securityPattern, String _roleCd) {
		this.securityPattern = _securityPattern;
		this.roleCd = _roleCd;
	}
	
	public String getSecurityPattern() {
		return securityPattern;
	}
	public void setSecurityPattern(String securityPattern) {
		this.securityPattern = securityPattern;
	}
	
	
	public String getRoleCd() {
		return roleCd;
	}
	public void setRoleCd(String roleCd) {
		this.roleCd = roleCd;
	}
	
}
