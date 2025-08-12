package dexcore.project.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class ProjectBidSearchVO extends SearchVO{

	private int giveupCount					= 0;
	private int estimateCount				= 0;
	private int cnoCount					= 0;
	private int participationCount			= 0;
	
	private Long bidPrice					= null;	// 실행금액
	private Integer jno						= null;
	private Integer jobYear					= null;
	private Integer projectNo				= null;	// 프로젝트 JNO
	private Integer createUno				= null;	// 구매담당자 UNO
	private Integer leUno					= null;	// 기술담당자 UNO
	private Integer procurementNo			= null;	// 구매번호
	private Integer bidNo					= null;	// 입찰 번호
	private Integer cno						= null;	// 업체 일련번호
	private Integer uno						= null;	// 본사 직원 일련번호
	
	private String jobNo					= null;	// 프로젝트 NO
	private String jobName					= null;	// 프로젝트명
	private String compName					= null;	// 클라이언트
	private String orderCompName			= null; // 발주처
	private String jobPmName				= null;	// 프로젝트 PM
	private String jobSd					= null;	// 프로젝트 시작일
	private String jobEd					= null;	// 프로젝트 종료일
	private String jobState					= null;

	
	private String bidTitle					= null;	// 입찰 게시글 제목
	private String bidType					= null;	// 공개입찰 / 지명입찰
	private String bidBegin					= null;	// 입찰시작일
	private String bidEnd					= null;	// 입찰종료일
	private String bidNote					= null;	// 입찰 게시글 내용
	private String files					= null;	// 첨부파일 경로

	
	private String createTel				= null;	// 구매담당자 연락처
	private String createEmail				= null;	// 구매담당자 이메일

	private String leTel					= null;	// 기술담당자 연락처
	private String leEmail					= null;	// 기술담당자 이메일
	private String loginCode				= null;
	private String bidState					= null;	// 입찰 상태
	private String sbCompany				= null;
	private String myCompany				= null;
	
	private String searchCno				= null;
	private String searchLeUno				= null;
	private String searchCreateUno			= null;
	private String searchStartDate			= null;
	private String searchEndDate			= null;
	private String searchDate				= null;
	private String searchBidState			= null;
	private String searchBidStateType		= null;
	
	private String searchManagerProject		= null;
	private boolean searchAuthCheck			= false;
	private boolean searchManagerCheck		= false;
	private boolean searchCompanyCheck		= false;
	
	private Integer settingJno			= null;
	
	private Timestamp regdate		= null;	// 작성일자


	public int getGiveupCount() {
		return giveupCount;
	}
	public void setGiveupCount(int giveupCount) {
		this.giveupCount = giveupCount;
	}

	
	public int getEstimateCount() {
		return estimateCount;
	}
	public void setEstimateCount(int estimateCount) {
		this.estimateCount = estimateCount;
	}
	
	
	public int getCnoCount() {
		return cnoCount;
	}
	public void setCnoCount(int cnoCount) {
		this.cnoCount = cnoCount;
	}


	public int getParticipationCount() {
		return participationCount;
	}
	public void setParticipationCount(int participationCount) {
		this.participationCount = participationCount;
	}

	
	public Long getBidPrice() {
		return bidPrice;
	}
	public void setBidPrice(Long bidPrice) {
		this.bidPrice = bidPrice;
	}
	
	
	public Integer getJno() {
		return jno;
	}
	public void setJno(Integer jno) {
		this.jno = jno;
	}
	
	
	public Integer getJobYear() {
		return jobYear;
	}
	public void setJobYear(Integer jobYear) {
		this.jobYear = jobYear;
	}
	
	
	public Integer getProjectNo() {
		return projectNo;
	}
	public void setProjectNo(Integer projectNo) {
		this.projectNo = projectNo;
	}
	
	
	public Integer getCreateUno() {
		return createUno;
	}
	public void setCreateUno(Integer createUno) {
		this.createUno = createUno;
	}
	
	
	public Integer getLeUno() {
		return leUno;
	}
	public void setLeUno(Integer leUno) {
		this.leUno = leUno;
	}
	
	
	public Integer getProcurementNo() {
		return procurementNo;
	}
	public void setProcurementNo(Integer procurementNo) {
		this.procurementNo = procurementNo;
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


	public Integer getUno() {
		return uno;
	}
	public void setUno(Integer uno) {
		this.uno = uno;
	}

	
	public String getJobNo() {
		return jobNo;
	}
	public void setJobNo(String jobNo) {
		this.jobNo = jobNo;
	}
	
	
	public String getJobName() {
		return jobName;
	}
	public void setJobName(String jobName) {
		this.jobName = jobName;
	}
	
	
	public String getCompName() {
		return compName;
	}
	public void setCompName(String compName) {
		this.compName = compName;
	}
	
	
	public String getOrderCompName() {
		return orderCompName;
	}
	public void setOrderCompName(String orderCompName) {
		this.orderCompName = orderCompName;
	}
	
	
	public String getJobPmName() {
		return jobPmName;
	}
	public void setJobPmName(String jobPmName) {
		this.jobPmName = jobPmName;
	}
	
	
	public String getJobSd() {
		return jobSd;
	}
	public void setJobSd(String jobSd) {
		this.jobSd = jobSd;
	}
	
	
	public String getJobEd() {
		return jobEd;
	}
	public void setJobEd(String jobEd) {
		this.jobEd = jobEd;
	}
	
	
	public String getJobState() {
		return jobState;
	}
	public void setJobState(String jobState) {
		this.jobState = jobState;
	}

	
	public String getBidType() {
		return bidType;
	}
	public void setBidType(String bidType) {
		this.bidType = bidType;
	}


	public String getBidTitle() {
		return bidTitle;
	}
	public void setBidTitle(String bidTitle) {
		this.bidTitle = bidTitle;
	}

	
	public String getBidBegin() {
		return bidBegin;
	}
	public void setBidBegin(String bidBegin) {
		this.bidBegin = bidBegin;
	}
	
	
	public String getBidEnd() {
		return bidEnd;
	}
	public void setBidEnd(String bidEnd) {
		this.bidEnd = bidEnd;
	}

	
	public String getBidNote() {
		return bidNote;
	}
	public void setBidNote(String bidNote) {
		this.bidNote = bidNote;
	}
	
	
	public String getFiles() {
		return files;
	}
	public void setFiles(String files) {
		this.files = files;
	}
	
	
	public String getCreateTel() {
		return createTel;
	}
	public void setCreateTel(String createTel) {
		this.createTel = createTel;
	}
	
	
	public String getCreateEmail() {
		return createEmail;
	}
	public void setCreateEmail(String createEmail) {
		this.createEmail = createEmail;
	}
	
	
	public String getLeTel() {
		return leTel;
	}
	public void setLeTel(String leTel) {
		this.leTel = leTel;
	}
	
	
	public String getLeEmail() {
		return leEmail;
	}
	public void setLeEmail(String leEmail) {
		this.leEmail = leEmail;
	}

	
	public String getLoginCode() {
		return loginCode;
	}
	public void setLoginCode(String loginCode) {
		this.loginCode = loginCode;
	}

	
	public String getBidState() {
		return bidState;
	}
	public void setBidState(String bidState) {
		this.bidState = bidState;
	}
	

	public String getSbCompany() {
		return sbCompany;
	}
	public void setSbCompany(String sbCompany) {
		this.sbCompany = sbCompany;
	}

	
	public String getMyCompany() {
		return myCompany;
	}
	public void setMyCompany(String myCompany) {
		this.myCompany = myCompany;
	}
	
	
	public String getSearchCno() {
		return searchCno;
	}
	public void setSearchCno(String searchCno) {
		this.searchCno = searchCno;
	}
	

	public String getSearchLeUno() {
		return searchLeUno;
	}
	public void setSearchLeUno(String searchLeUno) {
		this.searchLeUno = searchLeUno;
	}

	
	public String getSearchCreateUno() {
		return searchCreateUno;
	}
	public void setSearchCreateUno(String searchCreateUno) {
		this.searchCreateUno = searchCreateUno;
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
	
	
	public String getSearchDate() {
		return searchDate;
	}
	public void setSearchDate(String searchDate) {
		this.searchDate = searchDate;
	}


	public String getSearchBidState() {
		return searchBidState;
	}
	public void setSearchBidState(String searchBidState) {
		this.searchBidState = searchBidState;
	}

	
	public String getSearchBidStateType() {
		return searchBidStateType;
	}
	public void setSearchBidStateType(String searchBidStateType) {
		this.searchBidStateType = searchBidStateType;
	}


	public String getSearchManagerProject() {
		return searchManagerProject;
	}
	public void setSearchManagerProject(String searchManagerProject) {
		this.searchManagerProject = searchManagerProject;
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

	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
	
	public Integer getSettingJno() {
		return settingJno;
	}
	public void setSettingJno(Integer settingJno) {
		this.settingJno = settingJno;
	}
	
}