package dexcore.member.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class UserCompanySearchVO extends SearchVO{
	
	private static final long serialVersionUID = 685669477133879859L;

	private int loginFailedCnt		= 0;	// 로그인 실패 횟수
	private String userId			= null;	// 사용자 아이디
	private String userKey			= null;	// 사용자 키
	private String companyKor		= null;	// 회사명(국문)
	private String companyEng		= null;	// 회사명(영문)
	private String ceo				= null; // 대표자명
	private String cno				= null;	// 협력업체 고유번호
	private String companyType		= null; // 업체 종류
	private String companyForegin	= null; // 국내외 구분
	private String tel				= null; // 대표 번호
	private String email			= null; // 대표 이메일
	private String approval			= null;	// 상태
	private String bizState			= null; // 업체 상태
	private String userState		= null;	// 사용자 상태
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 작성일자

	private String[] arrApproval	= null;
	private String[] arrCno			= null;

	private String managerInfo = null;

	private Integer refUno		= null;
	private String refName		= null;
	private String approvalName = null;

	public String getManagerInfo() {
		return managerInfo;
	}
	public void setManagerInfo(String managerInfo) {
		this.managerInfo = managerInfo;
	}
	
	public int getLoginFailedCnt() {
		return loginFailedCnt;
	}
	public void setLoginFailedCnt(int loginFailedCnt) {
		this.loginFailedCnt = loginFailedCnt;
	}
	
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	
	public String getUserKey() {
		return userKey;
	}
	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	
	
	public String getCompanyKor() {
		return companyKor;
	}
	public void setCompanyKor(String companyKor) {
		this.companyKor = companyKor;
	}
	
	
	public String getCompanyEng() {
		return companyEng;
	}
	public void setCompanyEng(String companyEng) {
		this.companyEng = companyEng;
	}

	
	public String getCeo() {
		return ceo;
	}
	public void setCeo(String ceo) {
		this.ceo = ceo;
	}
	
	
	public String getCno() {
		return cno;
	}
	public void setCno(String cno) {
		this.cno = cno;
	}

	
	public String getCompanyType() {
		return companyType;
	}
	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}
	
	
	public String getCompanyForegin() {
		return companyForegin;
	}
	public void setCompanyForegin(String companyForegin) {
		this.companyForegin = companyForegin;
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
	
	
	public String getApproval() {
		return approval;
	}
	public void setApproval(String approval) {
		this.approval = approval;
	}


	public String getBizState() {
		return bizState;
	}
	public void setBizState(String bizState) {
		this.bizState = bizState;
	}
	
	
	public String getUserState() {
		return userState;
	}
	public void setUserState(String userState) {
		this.userState = userState;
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
	
	
	public String[] getArrApproval() {
		return arrApproval;
	}
	public void setArrApproval(String[] arrApproval) {
		this.arrApproval = arrApproval;
	}
	
	
	public String[] getArrCno() {
		return arrCno;
	}
	public void setArrCno(String[] arrCno) {
		this.arrCno = arrCno;
	}

	public Integer getRefUno() {return refUno;}
	public void setRefUno(Integer refUno) {
		this.refUno = refUno;
	}

	public String getRefName() {
		return refName;
	}
	public void setRefName(String refName) {
		this.refName = refName;
	}
	public String getApprovalName() {
		return approvalName;
	}
	public void setApprovalName(String approvalName) {
		this.approvalName = approvalName;
	}
}
