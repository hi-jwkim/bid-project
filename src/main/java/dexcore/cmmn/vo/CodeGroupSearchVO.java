package dexcore.cmmn.vo;

import java.sql.Timestamp;

import dexcore.common.vo.SearchVO;

public class CodeGroupSearchVO extends SearchVO{

	private static final long serialVersionUID = -6159751098214164783L;

	private int codeCnt			= 0 ;
	private String tblCd		= null;	// 테이블 코드
	private String grpCd		= null;	// 그룹 코드
	private String grpNm		= null;	// 그룹 명
	private String code			= null;	// 코드
	private String codeNm		= null;	// 코드 명
	private String memo			= null;	// 메모
	private String upduser		= null;	// 수정자
	private String reguser		= null;	// 수정일자
	private Timestamp upddate	= null;	// 작성자
	private Timestamp regdate	= null;	// 작성일자

	
	public int getCodeCnt() {
		return codeCnt;
	}
	public void setCodeCnt(int codeCnt) {
		this.codeCnt = codeCnt;
	}
	
	
	public String getTblCd() {
		return tblCd;
	}
	public void setTblCd(String tblCd) {
		this.tblCd = tblCd;
	}

	
	public String getGrpCd() {
		return grpCd;
	}
	public void setGrpCd(String grpCd) {
		this.grpCd = grpCd;
	}
	
	
	public String getGrpNm() {
		return grpNm;
	}
	public void setGrpNm(String grpNm) {
		this.grpNm = grpNm;
	}
	
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	
	public String getCodeNm() {
		return codeNm;
	}
	public void setCodeNm(String codeNm) {
		this.codeNm = codeNm;
	}
	
	
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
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