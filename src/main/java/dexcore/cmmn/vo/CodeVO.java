package dexcore.cmmn.vo;

import dexcore.common.vo.SearchVO;

public class CodeVO extends SearchVO{

	private static final long serialVersionUID = -4487094731685948572L;

	private int orders			= 0;	// 순서
	private String tblCd		= null;	// 테이블 코드
	private String grpCd		= null;	// 그룹 코드
	private String code			= null;	// 코드
	private String codeNm		= null;	// 코드 명
	private String val1			= null;	// 변수명 1
	private String val2			= null;	// 변수명 2
	private String val3			= null;	// 변수명 3
	private String val4			= null;	// 변수명 4
	private String memo			= null;	// 메모
	private String useYn		= null;	// 사용 유무
	private String delYn		= null;	// 삭제 유무
	private String upduser		= null;	// 수정자
	private String upddate		= null;	// 수정일자
	private String reguser		= null;	// 등록자
	private String regdate		= null;	// 등록일자
	private String arrTbl[]		= null;	// 배열 테이블 코드
	private String arrGrp[]		= null;	// 배열 그룹 코드
	private String arrCode[]	= null;	// 배열 코드
	private String arrOrders[]	= null;	// 배열 순서

	public CodeVO() {
	}

	public CodeVO(String[] arrTbl, String[] arrGrp) {
		this.arrTbl = arrTbl;
		this.arrGrp = arrGrp;
	}

	public CodeVO(String[] arrCode) {
		this.arrCode = arrCode;
	}
	
	public int getOrders() {
		return orders;
	}
	public void setOrders(int orders) {
		this.orders = orders;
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
	
	
	public String getVal1() {
		return val1;
	}
	public void setVal1(String val1) {
		this.val1 = val1;
	}
	
	
	public String getVal2() {
		return val2;
	}
	public void setVal2(String val2) {
		this.val2 = val2;
	}

	
	public String getVal3() {
		return val3;
	}
	public void setVal3(String val3) {
		this.val3 = val3;
	}

	
	public String getVal4() {
		return val4;
	}
	public void setVal4(String val4) {
		this.val4 = val4;
	}


	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}
	
	
	public String getUseYn() {
		return useYn;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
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
	
	
	public String getUpddate() {
		return upddate;
	}
	public void setUpddate(String upddate) {
		this.upddate = upddate;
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
	
	
	public String[] getArrTbl() {
		return arrTbl;
	}
	public void setArrTbl(String[] arrTbl) {
		this.arrTbl = arrTbl;
	}
	

	public String[] getArrGrp() {
		return arrGrp;
	}
	public void setArrGrp(String[] arrGrp) {
		this.arrGrp = arrGrp;
	}

	
	public String[] getArrCode() {
		return arrCode;
	}
	public void setArrCode(String[] arrCode) {
		this.arrCode = arrCode;
	}

	
	public String[] getArrOrders() {
		return arrOrders;
	}

	public void setArrOrders(String[] arrOrders) {
		this.arrOrders = arrOrders;
	}
	
	

}