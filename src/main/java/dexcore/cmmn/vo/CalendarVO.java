package dexcore.cmmn.vo;

public class CalendarVO {

	private String searchYear	= null;	// 검색 년
	private String searchMonth	= null;	// 검색 월
	private String searchDay	= null;	// 검색 일
	private String formField	= null;
	private String options		= null;
	private String mindate		= null;
	
	public String getSearchYear() {
		return searchYear;
	}
	public void setSearchYear(String searchYear) {
		this.searchYear = searchYear;
	}
	
	
	public String getSearchMonth() {
		return searchMonth;
	}
	public void setSearchMonth(String searchMonth) {
		this.searchMonth = searchMonth;
	}
	
	
	public String getSearchDay() {
		return searchDay;
	}
	public void setSearchDay(String searchDay) {
		this.searchDay = searchDay;
	}
	
	
	public String getFormField() {
		return formField;
	}
	public void setFormField(String formField) {
		this.formField = formField;
	}

	
	public String getOptions() {
		return options;
	}
	public void setOptions(String options) {
		this.options = options;
	}
	
	
	public String getMindate() {
		return mindate;
	}
	public void setMindate(String mindate) {
		this.mindate = mindate;
	}
	
}