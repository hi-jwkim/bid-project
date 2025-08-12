package dexcore.bbs.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class BbsSearchVO extends SearchVO{
	
	private int inquiry			= 0;	// 조회수
	private String tbl			= null;	// 게시판 고유코드
	private String code			= null;	// 게시물 고유코드
	private String noticeYn		= null;	// 공지사항 사용 유무
	private String title		= null;	// 제목
	private String userName		= null;	// 작성자
	private String detail		= null;	// 내용
	private String linkId		= null;	// 연결 아이디
	private String ip			= null;	// 아이피
	private String delYn		= null;	// 삭제 유무
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 작성자
	private Timestamp upddate	= null;	// 수정일자
	private Timestamp regdate	= null;	// 작성일자

	
	public int getInquiry() {
		return inquiry;
	}
	public void setInquiry(int inquiry) {
		this.inquiry = inquiry;
	}
	
	
	public String getTbl() {
		return tbl;
	}
	public void setTbl(String tbl) {
		this.tbl = tbl;
	}
	
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	
	public String getNoticeYn() {
		return noticeYn;
	}
	public void setNoticeYn(String noticeYn) {
		this.noticeYn = noticeYn;
	}
	
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	public String getDetail() {
		return detail;
	}
	public void setDetail(String detail) {
		this.detail = detail;
	}
	
	
	public String getLinkId() {
		return linkId;
	}
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}
	
	
	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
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
