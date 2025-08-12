package dexcore.project.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.sql.Timestamp;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProjectContractVO {

	private Long downPayment		= null;	// 계약금
	private Integer contractNo		= null;	// 전자계약번호
	private Integer contractOrder	= null;	// 차수
	private Integer bidNo			= null;	// 입찰 번호
	private Integer cno				= null;	// 업체
	private	Integer upduser			= null;	// 수정자
	private Integer reguser			= null;	// 작성자

	private String projectNo		= null;	// 프로젝트 번호
	private String finalOrderYn		= null;	// 최종 유무
	private String title			= null; // 계약 제목
	private String cnoManager		= null;	// 계약담당자
	private String contractDay		= null;	// 계약일
	private String contractFinalDay	= null;	// 계약 종료일
	private String monetaryUnit		= null;	// 화폐 단위
	private String pono				= null;	// pono
	private String files			= null;	// 첨부파일
	private String revenueStamp		= null;	// 수입인지 여부
	private String contractState	= null;	// 처리 상태
	private String inputGubun		= null;	// 구분
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 작성일자

	
	private String issueContractNo		= null; // 거래(계약) 번호
	private String issueContractTitle	= null;	// 거래(계약) 명
	private String issueContractDate	= null;	// 거래(계약) 체결일 
	private String issueContractAmount	= null; // 거래(계약) 금액
	
	private String contractFiles		= null;	
	private String logincode			= null;
	private Timestamp sigdate				= null;
	private String isSignProcess		= null;
	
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
	
	
	public Integer getUpduser() {
		return upduser;
	}
	public void setUpduser(Integer upduser) {
		this.upduser = upduser;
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
	
	
	public String getInputGubun() {
		return inputGubun;
	}
	public void setInputGubun(String inputGubun) {
		this.inputGubun = inputGubun;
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
	
	
	public String getIssueContractNo() {
		return issueContractNo;
	}
	public void setIssueContractNo(String issueContractNo) {
		this.issueContractNo = issueContractNo;
	}
	
	
	public String getIssueContractTitle() {
		return issueContractTitle;
	}
	public void setIssueContractTitle(String issueContractTitle) {
		this.issueContractTitle = issueContractTitle;
	}
	
	
	public String getIssueContractDate() {
		return issueContractDate;
	}
	public void setIssueContractDate(String issueContractDate) {
		this.issueContractDate = issueContractDate;
	}
	
	
	public String getIssueContractAmount() {
		return issueContractAmount;
	}
	public void setIssueContractAmount(String issueContractAmount) {
		this.issueContractAmount = issueContractAmount;
	}
	
	
	public String getContractFiles() {
		return contractFiles;
	}
	public void setContractFiles(String contractFiles) {
		this.contractFiles = contractFiles;
	}
	
	
	public String getLogincode() {
		return logincode;
	}
	public void setLogincode(String logincode) {
		this.logincode = logincode;
	}
	public Timestamp getSigdate() {
		return sigdate;
	}

	public void setSigdate(Timestamp sigdate) {
		this.sigdate = sigdate;
	}

	public String getIsSignProcess() {
		return isSignProcess;
	}

	public void setIsSignProcess(String isSignProcess) {
		this.isSignProcess = isSignProcess;
	}
}