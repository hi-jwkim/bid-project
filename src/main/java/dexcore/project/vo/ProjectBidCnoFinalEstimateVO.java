package dexcore.project.vo;

import java.sql.Timestamp;

public class ProjectBidCnoFinalEstimateVO {

	private Integer projectNo		= null;	// 프로젝트 번호
	private Integer bidNo			= null;	// 입찰 번호
	private Integer bidOrder		= null;	// 입찰 차수
	private Integer estimateOrder	= null;	// 최종견적 차수
	private Integer cno				= null;	// 업체 고유번호
	private Long bidMoney			= null;	// 투찰 금액
	
	private String estimateId		= null;	// 견적서 파일 아이디
	
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 작성자
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 작성일자
	
	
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
	

	public Integer getCno() {
		return cno;
	}
	public void setCno(Integer cno) {
		this.cno = cno;
	}
	
	
	public Long getBidMoney() {
		return bidMoney;
	}
	public void setBidMoney(Long bidMoney) {
		this.bidMoney = bidMoney;
	}
	
	
	public String getEstimateId() {
		return estimateId;
	}
	public void setEstimateId(String estimateId) {
		this.estimateId = estimateId;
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
}