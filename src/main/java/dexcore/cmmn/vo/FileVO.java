package dexcore.cmmn.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileVO {

	private long fileSize			= 0;	// 파일 사이즈
	private int download			= 0;	// 다운로드 횟수
	private String linkId			= null;	// 연결 아이디
	private String fileSn			= null;	// 파일 번호
	private String gubun			= null;	// 파일 구분
	private String newFileSn		= null;	
	private String fileRootPath		= null;	// 파일 최상위 경로
	private String fileTempPath		= null;	// 파일 임시 경로
	private String fileRealPath		= null;	// 파일 경로
	private String fileExt			= null;	// 파일 확장자
	private String fileTitle		= null;	// 파일 제목
	private String fileNote			= null;	// 파일 주석
	private String pfile			= null;	// 물리적 파일명
	private String lfile			= null;	// 논리적 파일명
	private String authority		= null;	// 권한
	private String downloadYn		= null;	// 다운로드 가능 유무
	private String delYn 			= null;	// 삭제 유무
	private String inflowType		= null;	// 유입 경로
	private String uploadType		= null;	// 업로드 종류
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 작성자
	private Timestamp upddate		= null;	// 수정일자
	private Timestamp regdate		= null;	// 작성일자

	private String arrLinkId[]		= null;
	private String arrFileSn[]		= null;
	private String arrDelFileSn[]	= null;

	@Builder
	public FileVO(long fileSize,
				  int download,
				  String linkId,
				  String fileSn,
				  String gubun,
				  String newFileSn,
				  String fileRootPath,
				  String fileTempPath,
				  String fileRealPath,
				  String fileExt,
				  String fileTitle,
				  String fileNote,
				  String pfile,
				  String lfile,
				  String authority,
				  String downloadYn,
				  String delYn,
				  String inflowType,
				  String uploadType,
				  String upduser,
				  String reguser,
				  Timestamp upddate,
				  Timestamp regdate
	) {
		this.fileSize = fileSize;
		this.download = download;
		this.linkId = linkId;
		this.fileSn = fileSn;
		this.gubun = gubun;
		this.newFileSn = newFileSn;
		this.fileRootPath = fileRootPath;
		this.fileTempPath = fileTempPath;
		this.fileRealPath = fileRealPath;
		this.fileExt = fileExt;
		this.fileTitle = fileTitle;
		this.fileNote = fileNote;
		this.pfile = pfile;
		this.lfile = lfile;
		this.authority = authority;
		this.downloadYn = downloadYn;
		this.delYn = delYn;
		this.inflowType = inflowType;
		this.uploadType = uploadType;
		this.upduser = upduser;
		this.reguser = reguser;
		this.upddate = upddate;
		this.regdate = regdate;
	}


//	public FileVO() {
//	}
//
	public FileVO(String _linkId) {
		this.linkId = _linkId;
	}
//
//	public long getFileSize() {
//		return fileSize;
//	}
//	public void setFileSize(long fileSize) {
//		this.fileSize = fileSize;
//	}
//
//
//	public int getDownload() {
//		return download;
//	}
//	public void setDownload(int download) {
//		this.download = download;
//	}
//
//
//	public String getLinkId() {
//		return linkId;
//	}
//	public void setLinkId(String linkId) {
//		this.linkId = linkId;
//	}
//
//
//	public String getFileSn() {
//		return fileSn;
//	}
//	public void setFileSn(String fileSn) {
//		this.fileSn = fileSn;
//	}
//
//
//	public String getGubun() {
//		return gubun;
//	}
//	public void setGubun(String gubun) {
//		this.gubun = gubun;
//	}
//
//
//	public String getNewFileSn() {
//		return newFileSn;
//	}
//	public void setNewFileSn(String newFileSn) {
//		this.newFileSn = newFileSn;
//	}
//
//
//	public String getFileRootPath() {
//		return fileRootPath;
//	}
//	public void setFileRootPath(String fileRootPath) {
//		this.fileRootPath = fileRootPath;
//	}
//
//
//	public String getFileTempPath() {
//		return fileTempPath;
//	}
//	public void setFileTempPath(String fileTempPath) {
//		this.fileTempPath = fileTempPath;
//	}
//
//
//	public String getFileRealPath() {
//		return fileRealPath;
//	}
//	public void setFileRealPath(String fileRealPath) {
//		this.fileRealPath = fileRealPath;
//	}
//
//
//	public String getFileExt() {
//		return fileExt;
//	}
//	public void setFileExt(String fileExt) {
//		this.fileExt = fileExt;
//	}
//
//
//	public String getFileTitle() {
//		return fileTitle;
//	}
//	public void setFileTitle(String fileTitle) {
//		this.fileTitle = fileTitle;
//	}
//
//
//	public String getFileNote() {
//		return fileNote;
//	}
//	public void setFileNote(String fileNote) {
//		this.fileNote = fileNote;
//	}
//
//
//	public String getPfile() {
//		return pfile;
//	}
//	public void setPfile(String pfile) {
//		this.pfile = pfile;
//	}
//
//
//	public String getLfile() {
//		return lfile;
//	}
//	public void setLfile(String lfile) {
//		this.lfile = lfile;
//	}
//
//
//	public String getAuthority() {
//		return authority;
//	}
//	public void setAuthority(String authority) {
//		this.authority = authority;
//	}
//
//
//	public String getDownloadYn() {
//		return downloadYn;
//	}
//	public void setDownloadYn(String downloadYn) {
//		this.downloadYn = downloadYn;
//	}
//
//
//	public String getDelYn() {
//		return delYn;
//	}
//	public void setDelYn(String delYn) {
//		this.delYn = delYn;
//	}
//
//
//	public String getInflowType() {
//		return inflowType;
//	}
//	public void setInflowType(String inflowType) {
//		this.inflowType = inflowType;
//	}
//
//
//	public String getUploadType() {
//		return uploadType;
//	}
//	public void setUploadType(String uploadType) {
//		this.uploadType = uploadType;
//	}
//
//
//	public String getUpduser() {
//		return upduser;
//	}
//	public void setUpduser(String upduser) {
//		this.upduser = upduser;
//	}
//
//
//	public String getReguser() {
//		return reguser;
//	}
//	public void setReguser(String reguser) {
//		this.reguser = reguser;
//	}
//
//
//	public Timestamp getUpddate() {
//		return upddate;
//	}
//	public void setUpddate(Timestamp upddate) {
//		this.upddate = upddate;
//	}
//
//	public Timestamp getRegdate() {
//		return regdate;
//	}
//	public void setRegdate(Timestamp regdate) {
//		this.regdate = regdate;
//	}
//
//
//	public String[] getArrLinkId() {
//		return arrLinkId;
//	}
//	public void setArrLinkId(String[] arrLinkId) {
//		this.arrLinkId = arrLinkId;
//	}
//
//
//	public String[] getArrFileSn() {
//		return arrFileSn;
//	}
//	public void setArrFileSn(String[] arrFileSn) {
//		this.arrFileSn = arrFileSn;
//	}
//
//
//	public String[] getArrDelFileSn() {
//		return arrDelFileSn;
//	}
//	public void setArrDelFileSn(String[] arrDelFileSn) {
//		this.arrDelFileSn = arrDelFileSn;
//	}
	
}
