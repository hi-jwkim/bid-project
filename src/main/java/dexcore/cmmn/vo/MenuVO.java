package dexcore.cmmn.vo;

import java.sql.Timestamp;

public class MenuVO {

	private int lvl					= 0;	// 레벨
	private int orders				= 0;	// 메뉴 순서
	private int isLeaf				= 0;	// 자식 유무
	private String mnId				= null;	// 메뉴 아이디(메뉴에서 사용할려고 mId 생성 [mId = menuId])
	private String menuId			= null;	// 메뉴 아이디
	private String menuUpId			= null;	// 메뉴 상위 아이디
	private String menuNm			= null;	// 메뉴 명
	private String icon				= null;	// 아이콘
	private String url				= null;	// 링크 url
	private String param			= null;	// 링크 파라메터
	private String securityPattern	= null;	// 보안 패턴
	private String separatorYn		= null;	// 구분선 사용 유무
	private String useYn			= null;	// 사용 유무
	private String menuNoPath		= null;	// 메뉴 번호 패스
	private String menuNmPath		= null;	// 메뉴 이름 패스
	private String viewType			= null;	// 조회 구분
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 등록자
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 등록일자
	
	private String[] arrMenuId		= null;
	private String[] arrOrders		= null;
	private String[] arrRoles		= null;
	
	public int getLvl() {
		return lvl;
	}
	public void setLvl(int lvl) {
		this.lvl = lvl;
	}

	
	public int getOrders() {
		return orders;
	}
	public void setOrders(int orders) {
		this.orders = orders;
	}
	
	
	public int getIsLeaf() {
		return isLeaf;
	}
	public void setIsLeaf(int isLeaf) {
		this.isLeaf = isLeaf;
	}

	
	public String getMnId() {
		return mnId;
	}
	public void setMnId(String mnId) {
		this.mnId = mnId;
	}

	public String getMenuId() {
		return menuId;
	}
	public void setMenuId(String menuId) {
		this.menuId = menuId;
	}
	
	
	public String getMenuUpId() {
		return menuUpId;
	}
	public void setMenuUpId(String menuUpId) {
		this.menuUpId = menuUpId;
	}
	
	
	public String getMenuNm() {
		return menuNm;
	}
	public void setMenuNm(String menuNm) {
		this.menuNm = menuNm;
	}
	
	
	public String getIcon() {
		return icon;
	}
	public void setIcon(String icon) {
		this.icon = icon;
	}

	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	
	
	public String getParam() {
		return param;
	}
	public void setParam(String param) {
		this.param = param;
	}
	
	
	public String getSecurityPattern() {
		return securityPattern;
	}
	public void setSecurityPattern(String securityPattern) {
		this.securityPattern = securityPattern;
	}

	
	public String getSeparatorYn() {
		return separatorYn;
	}
	public void setSeparatorYn(String separatorYn) {
		this.separatorYn = separatorYn;
	}

	
	public String getUseYn() {
		return useYn;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
	}
	
	
	public String getMenuNoPath() {
		return menuNoPath;
	}
	public void setMenuNoPath(String menuNoPath) {
		this.menuNoPath = menuNoPath;
	}

	
	public String getMenuNmPath() {
		return menuNmPath;
	}
	public void setMenuNmPath(String menuNmPath) {
		this.menuNmPath = menuNmPath;
	}
	
	
	public String getViewType() {
		return viewType;
	}
	public void setViewType(String viewType) {
		this.viewType = viewType;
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
	
	
	public String[] getArrOrders() {
		return arrOrders;
	}
	public void setArrOrders(String[] arrOrders) {
		this.arrOrders = arrOrders;
	}
	
	
	public String[] getArrRoles() {
		return arrRoles;
	}
	public void setArrRoles(String[] arrRoles) {
		this.arrRoles = arrRoles;
	}
	
}