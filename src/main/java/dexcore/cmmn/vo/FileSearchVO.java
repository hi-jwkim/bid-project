package dexcore.cmmn.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class FileSearchVO extends SearchVO{

	private static final long serialVersionUID = -3440926479173721732L;

	private long fileSize			= 0;	// 파일 사이즈
	private int download			= 0;	// 다운로드 횟수 (기능 사용안함)
	private String linkId			= null;	// 첨부파일 연결 아이디
	private String fileSn			= null;	// 파일 번호
	private String fileRootPath		= null;	// ROOT 경로
	private String fileTempPath		= null;	// 임시 경로
	private String fileRealPath		= null;	// 실제 경로
	private String fileExt			= null;	// 파일 확장자
	private String pfile			= null;	// 물리적 파일명
	private String lfile			= null;	// 논리적 파일명
	private String authority		= null;	// 권한(기능 사용안함)
	private String downloadYn		= null;	// 다운로드 사용유무(기능 사용안함)
	private String delYn 			= null;	// 삭제 유무
	private String inflowType		= null;	// 유입 경로(기능 사용안함)
	private String uploadType		= null;	// 업로드 경로(기능 사용안함)
	private String reguser			= null;	// 작성자
	private Timestamp regdate		= null;	// 작성일자
	private String arrFileSn[]		= null;
	private String arrDelFileSn[]	= null;
	
	public long getFileSize() {
		return fileSize;
	}
	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}
	
	
	public int getDownload() {
		return download;
	}
	public void setDownload(int download) {
		this.download = download;
	}
	
	
	public String getLinkId() {
		return linkId;
	}
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}
	
	
	public String getFileSn() {
		return fileSn;
	}
	public void setFileSn(String fileSn) {
		this.fileSn = fileSn;
	}
	
	
	public String getFileRootPath() {
		return fileRootPath;
	}
	public void setFileRootPath(String fileRootPath) {
		this.fileRootPath = fileRootPath;
	}

	
	public String getFileTempPath() {
		return fileTempPath;
	}
	public void setFileTempPath(String fileTempPath) {
		this.fileTempPath = fileTempPath;
	}
	
	
	public String getFileRealPath() {
		return fileRealPath;
	}
	public void setFileRealPath(String fileRealPath) {
		this.fileRealPath = fileRealPath;
	}

	
	public String getFileExt() {
		return fileExt;
	}
	public void setFileExt(String fileExt) {
		this.fileExt = fileExt;
	}
	
	
	public String getPfile() {
		return pfile;
	}
	public void setPfile(String pfile) {
		this.pfile = pfile;
	}
	
	
	public String getLfile() {
		return lfile;
	}
	public void setLfile(String lfile) {
		this.lfile = lfile;
	}
	
	
	public String getAuthority() {
		return authority;
	}
	public void setAuthority(String authority) {
		this.authority = authority;
	}
	
	
	public String getDownloadYn() {
		return downloadYn;
	}
	public void setDownloadYn(String downloadYn) {
		this.downloadYn = downloadYn;
	}

	
	public String getDelYn() {
		return delYn;
	}
	public void setDelYn(String delYn) {
		this.delYn = delYn;
	}
	
	
	public String getInflowType() {
		return inflowType;
	}
	public void setInflowType(String inflowType) {
		this.inflowType = inflowType;
	}
	

	public String getUploadType() {
		return uploadType;
	}
	public void setUploadType(String uploadType) {
		this.uploadType = uploadType;
	}

	
	public String getReguser() {
		return reguser;
	}
	public void setReguser(String reguser) {
		this.reguser = reguser;
	}
	
	
	public Timestamp getRegdate() {
		return regdate;
	}
	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}

	
	public String[] getArrFileSn() {
		return arrFileSn;
	}
	public void setArrFileSn(String[] arrFileSn) {
		this.arrFileSn = arrFileSn;
	}
	
	
	public String[] getArrDelFileSn() {
		return arrDelFileSn;
	}
	public void setArrDelFileSn(String[] arrDelFileSn) {
		this.arrDelFileSn = arrDelFileSn;
	}
	
}
