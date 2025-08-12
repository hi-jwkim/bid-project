package dexcore.project.vo;

import java.sql.Timestamp;

public class ProjectBidVO {

	private Long bidPrice				= null;	// 실행금액
	private Integer totalCnt			= null;	// 
	private Integer totalOutCnt			= null;
	private Integer projectNo			= null;	// 프로젝트 JNO
	private String projectName			= null;	// 프로젝트명
	private Integer bidNo				= null;	// 입찰 NO
	private Integer bidOrder			= null;	// 입찰 차수
	private Integer estimateOrder		= null;	// 견적 차수
	private Integer createUno			= null;	// 구매담당자 UNO
	private Integer leUno				= null;	// 기술담당자 UNO
	private Integer procurementNo		= null;	// 구매번호
	
	private String bidTitle				= null;	// 입찰 게시글 제목
	private String bidType				= null;	// 공개입찰 / 지명입찰
	private String bidTbeYn				= null;	// TBE 포함여부
	private String showCnoManager		= null;	// 기술담당자에게 협력업체 영업담당자 공개 여부
	private String bidBegin				= null;	// 입찰시작일
	private String bidEnd				= null;	// 입찰종료일
	private String bidNote				= null;	// 입찰 게시글 내용
	private String files				= null;	// 첨부파일 경로

	private String createTel			= null;	// 구매담당자 연락처
	private String createEmail			= null;	// 구매담당자 이메일

	private String leTel				= null;	// 기술담당자 연락처
	private String leEmail				= null;	// 기술담당자 이메일
	
	private String loginCode			= null;
	private String bidState				= null;	// 상태
	
	private String bidIsWithinRange		= null;	// 입찰 기간 내 여부

	private String upduser				= null;	// 수정자
	private String reguser				= null;	// 작성자

	private Timestamp upddate			= null;	// 수정일자
	private Timestamp regdate			= null;	// 작성일자

	private String logincode			= null;	// 
	private String[] bidFiles			= null;	
	private String[] vendors			= null;
	
	
	public Long getBidPrice() {
		return bidPrice;
	}
	public void setBidPrice(Long bidPrice) {
		this.bidPrice = bidPrice;
	}
	
	
	public Integer getTotalCnt() {
		return totalCnt;
	}
	public void setTotalCnt(Integer totalCnt) {
		this.totalCnt = totalCnt;
	}
	

	public Integer getTotalOutCnt() {
		return totalOutCnt;
	}
	public void setTotalOutCnt(Integer totalOutCnt) {
		this.totalOutCnt = totalOutCnt;
	}

	
	public Integer getProjectNo() {
		return projectNo;
	}
	public void setProjectNo(Integer projectNo) {
		this.projectNo = projectNo;
	}
	
	
	public Integer getBidNo() {
		return bidNo;
	}
	public void setBidNo(Integer bidNo) {
		this.bidNo = bidNo;
	}
	

	public Integer getBidOrder() {
		return bidOrder;
	}
	public void setBidOrder(Integer bidOrder) {
		this.bidOrder = bidOrder;
	}


	public Integer getEstimateOrder() {
		return estimateOrder;
	}
	public void setEstimateOrder(Integer estimateOrder) {
		this.estimateOrder = estimateOrder;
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
	
	
	public String getBidTitle() {
		return bidTitle;
	}
	public void setBidTitle(String bidTitle) {
		this.bidTitle = bidTitle;
	}

	
	public String getBidType() {
		return bidType;
	}
	public void setBidType(String bidType) {
		this.bidType = bidType;
	}


	public String getBidTbeYn() {
		return bidTbeYn;
	}
	public void setBidTbeYn(String bidTbeYn) {
		this.bidTbeYn = bidTbeYn;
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

	
	public String getBidIsWithinRange() {
		return bidIsWithinRange;
	}
	public void setBidIsWithinRange(String bidIsWithinRange) {
		this.bidIsWithinRange = bidIsWithinRange;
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
	

	public String getLogincode() {
		return logincode;
	}
	public void setLogincode(String logincode) {
		this.logincode = logincode;
	}
	
	
	public String[] getBidFiles() {
		return bidFiles;
	}
	public void setBidFiles(String[] bidFiles) {
		this.bidFiles = bidFiles;
	}
	
	
	public String[] getVendors() {
		return vendors;
	}
	public void setVendors(String[] vendors) {
		this.vendors = vendors;
	}

	public String getShowCnoManager() {
		return showCnoManager;
	}

	public void setShowCnoManager(String showCnoManager) {
		this.showCnoManager = showCnoManager;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
}