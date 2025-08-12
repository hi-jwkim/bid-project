package dexcore.cmmn.vo;

public class FileTempVO {

	private long fileSize			= 0;	// 파일 사이즈
	private String fileSn			= null;	// 파일 번호
	private String gubun			= null;	// 구분
	private String fileRootPath		= null;	// ROOT 경로
	private String fileTempPath		= null;	// 임시 경로
	private String fileRealPath		= null;	// 실제 경로
	private String fileExt			= null;	// 파일 확장자
	private String fileTitle		= null;	// 파일 제목(기능 사용안함)
	private String fileNote			= null;	// 파일 설명(기능 사용안함)
	private String pfile			= null;	// 물리적 파일명
	private String lfile			= null;	// 논리적 파일명
	private String inflowType		= null;	// 유입 경로(기능 사용안함)
	private String uploadType		= null;	// 업로드 경로(기능 사용안함)
	private String reguser			= null;	// 작성자
	private String regdate			= null;	// 작성일자

	private String[] arrTempFileSn	= null;
	private String[] arrFileSn		= null;
	private String[] arrFileId		= null;
	
	private String[] arrTitle		= null;
	private String[] arrNote		= null;
	
	
	public FileTempVO() {
	}
	
	public FileTempVO(String _fileSn) {
		this.fileSn = _fileSn;
	}
	
	public long getFileSize() {
		return fileSize;
	}
	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}
	
	
	public String getFileSn() {
		return fileSn;
	}
	public void setFileSn(String fileSn) {
		this.fileSn = fileSn;
	}
	
	
	public String getGubun() {
		return gubun;
	}
	public void setGubun(String gubun) {
		this.gubun = gubun;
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
	
	
	public String getFileTitle() {
		return fileTitle;
	}
	public void setFileTitle(String fileTitle) {
		this.fileTitle = fileTitle;
	}

	
	public String getFileNote() {
		return fileNote;
	}
	public void setFileNote(String fileNote) {
		this.fileNote = fileNote;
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
	
	
	public String getRegdate() {
		return regdate;
	}
	public void setRegdate(String regdate) {
		this.regdate = regdate;
	}
	
	
	public String[] getArrTempFileSn() {
		return arrTempFileSn;
	}
	public void setArrTempFileSn(String[] arrTempFileSn) {
		this.arrTempFileSn = arrTempFileSn;
	}

	
	public String[] getArrFileSn() {
		return arrFileSn;
	}
	public void setArrFileSn(String[] arrFileSn) {
		this.arrFileSn = arrFileSn;
	}
	
	
	public String[] getArrFileId() {
		return arrFileId;
	}
	public void setArrFileId(String[] arrFileId) {
		this.arrFileId = arrFileId;
	}
	
	
	public String[] getArrTitle() {
		return arrTitle;
	}
	public void setArrTitle(String[] arrTitle) {
		this.arrTitle = arrTitle;
	}
	
	
	public String[] getArrNote() {
		return arrNote;
	}
	public void setArrNote(String[] arrNote) {
		this.arrNote = arrNote;
	}
	
}
