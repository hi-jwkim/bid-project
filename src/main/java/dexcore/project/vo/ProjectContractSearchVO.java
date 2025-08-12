package dexcore.project.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class ProjectContractSearchVO extends SearchVO{

	private Long downPayment				= null;	// 계약금

	private Integer contractNo				= null;	// 전자계약번호
	private Integer contractOrder			= null;	// 차수
	private Integer bidNo					= null;	// 입찰 번호
	private Integer cno						= null;	// 업체
	private Integer reguser					= null;	// 작성자

	private String projectNo				= null;	// 프로젝트 번호
	private String finalOrderYn				= null;	// 최종 유무
	private String title					= null; // 계약 제목
	private String cnoManager				= null;	// 계약담당자
	private String contractDay				= null;	// 계약일
	private String contractFinalDay			= null;	// 계약 종료일
	private String monetaryUnit				= null;	// 화폐 단위
	private String pono						= null;	// pono
	private String files					= null;	// 첨부파일
	private String revenueStamp				= null;	// 수입인지 여부
	private String contractState			= null;	// 처리 상태
	private String gubun					= null;	// 구분
	private Timestamp regdate				= null;	// 작성일자

	private String jobName					= null; // 프로젝트 명
	private String userKey					= null;	// 사용자 고유 키
	private String userId					= null;	// 사용자 아이디
	private String companyKor				= null;	// 회사명(국문)
	private String cnoManagerNm				= null;	// 담당자 이름
	private String cnoManagerHp				= null;	// 담당자 휴대전화
	private String cnoManagerEmail			= null;	// 담당자 이메일
	private String reguserNm				= null;	// 작성자 이름
	private String inputGubun				= null;	// 입력 구분
	
	private String searchState				= null;
	private String searchDate				= null;
	private String searchStartDate			= null;
	private String searchEndDate			= null;
	

	private boolean searchAuthCheck			= false;
	private boolean searchManagerCheck		= false;
	private boolean searchCompanyCheck		= false;
	private String searchContractStateType	= null;
	private Integer uno						= null;
	
	private Integer settingJno				= null;
	
	public Integer getContractNo() {
		return contractNo;
	}
	public void setContractNo(Integer contractNo) {
		this.contractNo = contractNo;
	}
	
	
	public Integer getContractOrder() {
		return contractOrder;
	}
	public void setContractOrder(Integer contractOrder) {
		this.contractOrder = contractOrder;
	}
	
	
	public Integer getBidNo() {
		return bidNo;
	}
	public void setBidNo(Integer bidNo) {
		this.bidNo = bidNo;
	}
	
	
	public Integer getCno() {
		return cno;
	}
	public void setCno(Integer cno) {
		this.cno = cno;
	}

	
	public Long getDownPayment() {
		return downPayment;
	}
	public void setDownPayment(Long downPayment) {
		this.downPayment = downPayment;
	}
	
	
	public Integer getReguser() {
		return reguser;
	}
	public void setReguser(Integer reguser) {
		this.reguser = reguser;
	}
	
	
	public String getProjectNo() {
		return projectNo;
	}
	public void setProjectNo(String projectNo) {
		this.projectNo = projectNo;
	}
	
	
	public String getFinalOrderYn() {
		return finalOrderYn;
	}
	public void setFinalOrderYn(String finalOrderYn) {
		this.finalOrderYn = finalOrderYn;
	}
	
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	
	public String getCnoManager() {
		return cnoManager;
	}
	public void setCnoManager(String cnoManager) {
		this.cnoManager = cnoManager;
	}
	
	
	public String getContractDay() {
		return contractDay;
	}
	public void setContractDay(String contractDay) {
		this.contractDay = contractDay;
	}
	
	
	public String getContractFinalDay() {
		return contractFinalDay;
	}
	public void setContractFinalDay(String contractFinalDay) {
		this.contractFinalDay = contractFinalDay;
	}

	
	public String getMonetaryUnit() {
		return monetaryUnit;
	}
	public void setMonetaryUnit(String monetaryUnit) {
		this.monetaryUnit = monetaryUnit;
	}
	
	
	public String getPono() {
		return pono;
	}
	public void setPono(String pono) {
		this.pono = pono;
	}
	
	
	public String getFiles() {
		return files;
	}
	public void setFiles(String files) {
		this.files = files;
	}
	
	
	public String getRevenueStamp() {
		return revenueStamp;
	}
	public void setRevenueStamp(String revenueStamp) {
		this.revenueStamp = revenueStamp;
	}
	
	
	public String getContractState() {
		return contractState;
	}
	public void setContractState(String contractState) {
		this.contractState = contractState;
	}
	
	
	public String getGubun() {
		return gubun;
	}
	public void setGubun(String gubun) {
		this.gubun = gubun;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
	
	public String getJobName() {
		return jobName;
	}
	public void setJobName(String jobName) {
		this.jobName = jobName;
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

	
	public String getCompanyKor() {
		return companyKor;
	}
	public void setCompanyKor(String companyKor) {
		this.companyKor = companyKor;
	}

	
	public String getCnoManagerNm() {
		return cnoManagerNm;
	}
	public void setCnoManagerNm(String cnoManagerNm) {
		this.cnoManagerNm = cnoManagerNm;
	}
	

	public String getCnoManagerHp() {
		return cnoManagerHp;
	}
	public void setCnoManagerHp(String cnoManagerHp) {
		this.cnoManagerHp = cnoManagerHp;
	}

	
	public String getCnoManagerEmail() {
		return cnoManagerEmail;
	}
	public void setCnoManagerEmail(String cnoManagerEmail) {
		this.cnoManagerEmail = cnoManagerEmail;
	}

	
	public String getReguserNm() {
		return reguserNm;
	}
	public void setReguserNm(String reguserNm) {
		this.reguserNm = reguserNm;
	}
	

	public String getInputGubun() {
		return inputGubun;
	}
	public void setInputGubun(String inputGubun) {
		this.inputGubun = inputGubun;
	}


	public String getSearchState() {
		return searchState;
	}
	public void setSearchState(String searchState) {
		this.searchState = searchState;
	}
	
	
	public String getSearchDate() {
		return searchDate;
	}
	public void setSearchDate(String searchDate) {
		this.searchDate = searchDate;
	}

	
	public String getSearchStartDate() {
		return searchStartDate;
	}
	public void setSearchStartDate(String searchStartDate) {
		this.searchStartDate = searchStartDate;
	}
	
	
	public String getSearchEndDate() {
		return searchEndDate;
	}
	public void setSearchEndDate(String searchEndDate) {
		this.searchEndDate = searchEndDate;
	}
	
	
	public boolean isSearchAuthCheck() {
		return searchAuthCheck;
	}
	public void setSearchAuthCheck(boolean searchAuthCheck) {
		this.searchAuthCheck = searchAuthCheck;
	}

	
	public boolean isSearchManagerCheck() {
		return searchManagerCheck;
	}
	public void setSearchManagerCheck(boolean searchManagerCheck) {
		this.searchManagerCheck = searchManagerCheck;
	}

	
	public boolean isSearchCompanyCheck() {
		return searchCompanyCheck;
	}
	public void setSearchCompanyCheck(boolean searchCompanyCheck) {
		this.searchCompanyCheck = searchCompanyCheck;
	}
	

	public String getSearchContractStateType() {
		return searchContractStateType;
	}
	public void setSearchContractStateType(String searchContractStateType) {
		this.searchContractStateType = searchContractStateType;
	}

	
	public Integer getUno() {
		return uno;
	}
	public void setUno(Integer uno) {
		this.uno = uno;
	}
	
	
	public Integer getSettingJno() {
		return settingJno;
	}
	public void setSettingJno(Integer settingJno) {
		this.settingJno = settingJno;
	}
	
}