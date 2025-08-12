package dexcore.member.vo;

import java.sql.Timestamp;

public class UserCompanyCertifiedVO {

	private String userKey			= null;	// 사용자 고유 키
	private String code				= null;	// 고유 코드
	private String certifiedNumber	= null;	// 인증번호
	private String certifiedName	= null;	// 인증명
	private String certifiedOrgan	= null;	// 인증 기관
	private String certifiedDate	= null;	// 인증일
	private String linkId			= null;	// 인증서 사본
	private String delYn			= null;	// 삭제 유무
	private String upduser			= null;	// 수정자
	private String reguser			= null;	// 수정일자
	private Timestamp upddate		= null;	// 작성자
	private Timestamp regdate		= null;	// 작성일자
	
	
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
	
	
	public String getCertifiedNumber() {
		return certifiedNumber;
	}
	public void setCertifiedNumber(String certifiedNumber) {
		this.certifiedNumber = certifiedNumber;
	}
	
	
	public String getCertifiedName() {
		return certifiedName;
	}
	public void setCertifiedName(String certifiedName) {
		this.certifiedName = certifiedName;
	}
	
	
	public String getCertifiedOrgan() {
		return certifiedOrgan;
	}
	public void setCertifiedOrgan(String certifiedOrgan) {
		this.certifiedOrgan = certifiedOrgan;
	}
	
	
	public String getCertifiedDate() {
		return certifiedDate;
	}
	public void setCertifiedDate(String certifiedDate) {
		this.certifiedDate = certifiedDate;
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