package dexcore.member.vo;

import java.sql.Timestamp;

public class UserCompanyCreditRatingVO {

	private String userKey		= null;	// 사용자 고유 키
	private String code			= null;	// 고유 코드
	private String creditYear	= null;	// 신용 평가 년도
	private String sales		= null;	// 매출액
	private String creditRank	= null;	// 신용 등급
	private String moneyRank	= null;	// 현금 흐름 등급
	private String note			= null;	// 기타
	private String linkId		= null;	// 증빙서류 연결 아이디
	private String delYn		= null;	// 삭제 유무
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 수정일자
	private Timestamp upddate	= null;	// 작성자
	private Timestamp regdate	= null;	// 작성일자

	
	public String getUserKey() {
		return userKey;
	}
	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	
	public String getCreditYear() {
		return creditYear;
	}
	public void setCreditYear(String creditYear) {
		this.creditYear = creditYear;
	}
	
	
	public String getSales() {
		return sales;
	}
	public void setSales(String sales) {
		this.sales = sales;
	}


	public String getCreditRank() {
		return creditRank;
	}
	public void setCreditRank(String creditRank) {
		this.creditRank = creditRank;
	}
	
	
	public String getMoneyRank() {
		return moneyRank;
	}
	public void setMoneyRank(String moneyRank) {
		this.moneyRank = moneyRank;
	}
	
	
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
	
	
	public String getLinkId() {
		return linkId;
	}
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}


	public String getDelYn() {
		return delYn;
	}
	public void setDelYn(String delYn) {
		this.delYn = delYn;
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