package dexcore.project.vo;

import java.sql.Timestamp;

public class ProjectBidPeriodVO {
	
	Integer projectNo			= null;	// 프로젝트 번호
	Integer bidNo				= null;	// 입찰 번호
	Integer periodSeq			= null;	// 기간 일련번호
	private String bidBegin 	= null;	// 입찰 시작일자
	private String bidEnd		= null;	// 입찰 종료일자
	private Timestamp regdate	= null;	// 등록일

	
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
	
	
	public Integer getPeriodSeq() {
		return periodSeq;
	}
	public void setPeriodSeq(Integer periodSeq) {
		this.periodSeq = periodSeq;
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
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}
	
}