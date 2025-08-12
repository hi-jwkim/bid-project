package dexcore.common.vo;


import java.io.Serializable;

public class SearchVO implements Serializable {

	
	private static final long serialVersionUID = 4706080011885989643L;
	private final int defUnitScale		= 10;
	private final int defPageScale		= 10;
	private final int defUnitMaxScale	= 200;
	
	private int pageIndex				= 1;			// 현재 페이지
	private int firstIndex				= 1;			// 첫페이지 번호
	private int lastIndex				= 1;			// 마지막 페이지 번호
	private int pageScale				= defPageScale;	// 한 페이지당 목록에 표시되는 페이지 갯수, default 10개
	private int unitScale				= 0;			// 게시물 출력 갯수, default 10개
	private int unitNumber				= 1;
	private String schKeyWord			= null;			// 검색 키워드
	private String schKeyValue			= null;			// 검색 값
	private String schArray				= null;			// 정렬 컬럼
	private String schSort				= null;			// 정렬 방법
	private String parameter			= null;			// 파라메터
	private String mnId					= null;			// 메뉴 아이디

	
	public int getPageIndex() {
		return pageIndex;
	}
	public void setPageIndex(int pageIndex) {
		this.pageIndex = pageIndex;
	}

	
	public int getFirstIndex() {
		return firstIndex;
	}
	public void setFirstIndex(int firstIndex) {
		this.firstIndex = firstIndex;
	}
	
	
	public int getLastIndex() {
		return lastIndex;
	}
	public void setLastIndex(int lastIndex) {
		this.lastIndex = lastIndex;
	}
	
	
	public int getPageScale() {
		return pageScale;
	}
	public void setPageScale(int pageScale) {
		this.pageScale = pageScale;
	}
	
	
	public int getUnitScale() {
		return unitScale;
	}
	public void setUnitScale(int unitScale) {
		this.unitScale = unitScale;
	}
	
	
	public int getUnitNumber() {
		return unitNumber;
	}
	public void setUnitNumber(int unitNumber) {
		this.unitNumber = unitNumber;
	}
	
	
	public String getSchKeyWord() {
		return schKeyWord;
	}
	public void setSchKeyWord(String schKeyWord) {
		this.schKeyWord = schKeyWord;
	}
	
	
	public String getSchKeyValue() {
		return schKeyValue;
	}
	public void setSchKeyValue(String schKeyValue) {
		this.schKeyValue = schKeyValue;
	}
	
	
	public String getSchArray() {
		return schArray;
	}
	public void setSchArray(String schArray) {
		this.schArray = schArray;
	}
	
	
	public String getSchSort() {
		return schSort;
	}
	public void setSchSort(String schSort) {
		this.schSort = schSort;
	}
	
	
	public int getDefUnitScale() {
		return defUnitScale;
	}

	
	public int getDefPageScale() {
		return defPageScale;
	}
	

	public int getDefUnitMaxScale() {
		return defUnitMaxScale;
	}

	
	public String getParameter() {
		return parameter;
	}
	public void setParameter(String parameter) {
		this.parameter = parameter;
	}

	
	public String getMnId() {
		return mnId;
	}
	public void setMnId(String mnId) {
		this.mnId = mnId;
	}

}
