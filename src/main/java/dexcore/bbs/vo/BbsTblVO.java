package dexcore.bbs.vo;

import java.sql.Timestamp;

public class BbsTblVO {

	private int scale			= 20;	// 게시물 출력 수
	private int pdsFileSize		= 0;	// 파일 사이즈
	private String tbl			= null;	// 게시판 고유코드
	private String title		= null;	// 게시판 제목
	private String pdsYn		= null;	// 첨부파일 사용 유무
	private String pdsFileType	= null;	// 첨부파일 확장자
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 등록자
	private Timestamp upddate	= null;	// 수정일자
	private Timestamp regdate	= null;	// 작성일자

	
	public int getScale() {
		return scale;
	}
	public void setScale(int scale) {
		this.scale = scale;
	}

	
	public int getPdsFileSize() {
		return pdsFileSize;
	}
	public void setPdsFileSize(int pdsFileSize) {
		this.pdsFileSize = pdsFileSize;
	}
	
	
	public String getTbl() {
		return tbl;
	}
	public void setTbl(String tbl) {
		this.tbl = tbl;
	}
	
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	
	public String getPdsYn() {
		return pdsYn;
	}
	public void setPdsYn(String pdsYn) {
		this.pdsYn = pdsYn;
	}
	
	
	public String getPdsFileType() {
		return pdsFileType;
	}
	public void setPdsFileType(String pdsFileType) {
		this.pdsFileType = pdsFileType;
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
