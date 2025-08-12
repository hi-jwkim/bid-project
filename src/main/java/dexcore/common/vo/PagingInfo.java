package dexcore.common.vo;

import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import dexcore.common.util.PagingUtil;


@Slf4j
public class PagingInfo {

	private int totalRecord		= 0;	// 총 레코드 수
	private List<?> dataList	= null;
	
	private SearchVO searchVO	= null;
	private String action		= "";
	private String parameter	= "";
	
	public PagingInfo(SearchVO _searchVO) {
		searchVO	= _searchVO;
		this.setSearchSetting(_searchVO);
	}

	public String getParameter() {
		return parameter;
	}
	public void setParameter(String parameter) {
		this.parameter = parameter;
	}


	public int getTotalRecord() {
		return totalRecord;
	}
	public void setTotalRecord(int _totalRecord) {
		this.totalRecord = _totalRecord;
	}

	
	public List<?> getDataList() {
		return dataList;
	}
	public void setDataList(List<?> _dataList) {
		this.dataList = _dataList;
	}

	
	public SearchVO getSearchVO() {
		return searchVO;
	}
	public void setSearchVO(SearchVO searchVO) {
		this.searchVO = searchVO;
	}


	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	
	/**
	 * 페이징 설정
	 * @return
	 */
	public String pagingText() {
		
		int nowPage			= searchVO.getPageIndex();	// 현재 페이지
		int startPage		= 0;	// 시작 페이지
		int endPage			= 0;	// 마지막 페이지
		int movePage		= 0;	// 이동할 페이지
		int totalPage		= 0;	// 총페이지

		int unitScale		= searchVO.getUnitScale();
		int pageScale		= searchVO.getPageScale();

		String parameter	= this.parameterInfo(searchVO);
		StringBuffer text	= new StringBuffer();

		startPage	= ((nowPage - 1) / pageScale) * pageScale + 1;	//@@ 시작 페이지번호 구하기
		endPage		= (((startPage - 1) + pageScale) / pageScale * pageScale);	//@@ 마지막 페이지번호 구하기
		totalPage	= PagingUtil.totalPage(totalRecord, unitScale);	//@@ 총페이지 수
		
		// 총 페이지 수가 계산된 마지막페이지 번호보다 작을경우 총 페이지 수가 마지막페이지 번호가 됨
		if (totalPage <= endPage){
			endPage = totalPage;
		}

		text.append("<div class=\"d-flex justify-content-between align-items-center\">");
		text.append("<div></div>");
		text.append("<ul class=\"pagination pagination-flat align-self-center justify-content-center\">");
		
		// 첫번째 페이지 인덱스 화면이 아닌경우
		if (nowPage > pageScale){
			// 시작페이지 번호보다 1 적은 페이지로 이동
		    movePage = startPage - 1;
			text.append("	<li class=\"page-item\">");
		    text.append("<a href=\"");
		    text.append(action);
		    text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
		    text.append(movePage);
		    text.append("\" class=\"page-link white-space-nowrap\">이전</a>");
		    text.append("	</li>");
		}else{
			text.append("<li class=\"page-item disabled\">");
			text.append("	<a href=\"javascript:void(0)\" class=\"page-link white-space-nowrap\">이전</a>");
			text.append("</li>");
		}

		int lastBlock		= (int) Math.ceil((totalPage - 1) / pageScale);
		int currentBlock	= (int) Math.ceil(((nowPage - (nowPage != 0 ? 1 : 0)) / pageScale));

		if(currentBlock != 0) {
			text.append("<li class=\"page-item\">");
			text.append("	<a class=\"page-link\" href=\"");
			text.append(action);
			text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
			text.append(1);
			text.append("\" class=\"page-link\">");
			text.append(1);
			text.append("...</a>");
			text.append("</li>");
		}

		// 시작페이지 번호부터 마지막페이지 번호까지 화면에 표시
		movePage = startPage;
		while (movePage <= endPage){
		    
			if (movePage == nowPage){
				text.append("<li class=\"page-item active\">");
				text.append("	<a href=\"javascript:void(0)\" class=\"page-link\">");
				text.append(nowPage);
				text.append("	</a>");
				text.append("</li>");
			}else{
				text.append("<li class=\"page-item\">");
				text.append("	<a class=\"page-link\" href=\"");
				text.append(action);
				text.append("?");
				text.append(parameter);
				text.append("pageIndex=");
				text.append(movePage);
				text.append("\" class=\"page-link\">");
				text.append(movePage);
				text.append("	</a>");
				text.append("</li>");
			}
			
			movePage++;
		}

		if(currentBlock != lastBlock) {
			text.append("<li class=\"page-item\">");
			text.append("	<a class=\"page-link\" href=\"");
			text.append(action);
			text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
			text.append(totalPage);
			text.append("\" class=\"page-link\">...");
			text.append(totalPage);
			text.append("	</a>");
			text.append("</li>");
		}
		
		//@@ 뒤에 페이지가 더 있는경우
		if (totalPage > endPage){
			movePage = endPage + 1;  
			text.append("<li class=\"page-item\">");
			text.append("<a href=\"");
			text.append(action);
			text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
			text.append(movePage);
			text.append("\" class=\"page-link white-space-nowrap\">다음</a>");
			text.append("</li>");
		}else{
			text.append("<li class=\"page-item disabled\">");
			text.append("	<a href=\"javascript:void(0)\" class=\"page-link white-space-nowrap\">다음</a>");
			text.append("</li>");
		}

		text.append("	</ul>");
		text.append("</nav>");

		text.append("<div>");
		text.append(totalRecord);
		text.append(" 개 결과");
		text.append("</div>");
		text.append("</div>");

		return text.toString();
	}
	
	public String pagingTextAjax() {
		
		int nowPage			= searchVO.getPageIndex();	// 현재 페이지
		int startPage		= 0;	// 시작 페이지
		int endPage			= 0;	// 마지막 페이지
		int movePage		= 0;	// 이동할 페이지
		int totalPage		= 0;	// 총페이지

		int unitScale		= searchVO.getUnitScale();
		int pageScale		= searchVO.getPageScale();

		StringBuffer text	= new StringBuffer();

		startPage	= ((nowPage - 1) / pageScale) * pageScale + 1;	//@@ 시작 페이지번호 구하기
		endPage		= (((startPage - 1) + pageScale) / pageScale * pageScale);	//@@ 마지막 페이지번호 구하기
		totalPage	= PagingUtil.totalPage(totalRecord, unitScale);	//@@ 총페이지 수
		
		// 총 페이지 수가 계산된 마지막페이지 번호보다 작을경우 총 페이지 수가 마지막페이지 번호가 됨
		if (totalPage <= endPage){
			endPage = totalPage;
		}
		text.append("<div class=\"d-flex justify-content-between align-items-center\">");
		text.append("<div></div>");
		text.append("<input type=\"hidden\" name=\"pageIndex\" />");
		text.append("<ul class=\"pagination pagination-flat align-self-center justify-content-center\">");

		// 첫번째 페이지 인덱스 화면이 아닌경우
		if (nowPage > pageScale){
			// 시작페이지 번호보다 1 적은 페이지로 이동
		    movePage = startPage - 1;
			text.append("	<li class=\"page-item\">");
		    text.append("<span data-page=\""+movePage+"\" class=\"ajax-link page-link white-space-nowrap\" style=\"cursor:pointer\">이전</span>");
			text.append("	</li>");
		}else{
			text.append("<li class=\"page-item disabled\">");
			text.append("	<a href=\"javascript:void(0)\" class=\"page-link white-space-nowrap\">이전</a>");
			text.append("</li>");
		}

		int lastBlock		= (int) Math.ceil((totalPage - 1) / pageScale);
		int currentBlock	= (int) Math.ceil(((nowPage - (nowPage != 0 ? 1 : 0)) / pageScale));

		if(currentBlock != 0) {
			text.append("<li>");
			text.append("<span data-page=\"" + 1 + "\" class=\"ajax-link page-link\" style=\"cursor:pointer\">" + 1 + "...</span>");
			text.append("</li>");
		}

		// 시작페이지 번호부터 마지막페이지 번호까지 화면에 표시
		movePage = startPage;
		while (movePage <= endPage){
		    
			if (movePage == nowPage){
				text.append("<li class=\"page-item active\">");
				text.append("	<a href=\"javascript:void(0)\" class=\"page-link\">");
				text.append(nowPage);
				text.append("	</a>");
				text.append("</li>");
			}else{
				text.append("<li>");
				text.append("<span data-page=\""+movePage+"\" class=\"ajax-link page-link\" style=\"cursor:pointer\">"+movePage+"</span>");
				text.append("</li>");
			}
			
			movePage++;
		}

		if(currentBlock != lastBlock) {
			text.append("<li>");
			text.append("<span data-page=\"" + totalPage + "\" class=\"ajax-link page-link\" style=\"cursor:pointer\">..." + totalPage + "</span>");
			text.append("</li>");
		}

		//@@ 뒤에 페이지가 더 있는경우
		if (totalPage > endPage){
			movePage = endPage + 1;
			text.append("<span data-page=\""+movePage+"\" class=\"ajax-link page-link white-space-nowrap\" style=\"cursor:pointer\">다음</span>");
			text.append("</li>");
		}else{
			text.append("<li class=\"page-item disabled\">");
			text.append("	<a href=\"javascript:void(0)\" class=\"page-link white-space-nowrap\">다음</a>");
			text.append("</li>");
		}

		text.append("	</ul>");
		text.append("</nav>");

		text.append("<div>");
		text.append(totalRecord);
		text.append(" 개 결과");
		text.append("</div>");
		text.append("</div>");
		
		return text.toString();
	}

	/**
	 * 파라메터 설정
	 * @param _searchVO
	 * @return
	 */
	public String parameterInfo(SearchVO _searchVO) {
		StringBuffer parameter = new StringBuffer();
		
		/**
		 * Paging Default
		 */
		if(_searchVO.getDefUnitScale() != _searchVO.getUnitScale()) {
			parameter.append("unitScale=");
			parameter.append(_searchVO.getUnitScale());
			parameter.append("&amp;");
		}
		
		if(_searchVO.getDefPageScale() != _searchVO.getPageScale()) {
			parameter.append("pageScale=");
			parameter.append(_searchVO.getPageScale());
			parameter.append("&amp;");
		}

		/**
		 * Parmater ADD
		 */

		if(StringUtils.isNotEmpty(_searchVO.getMnId())) {
			parameter.append("mnId=");
			parameter.append(_searchVO.getMnId());
			parameter.append("&amp;");
		}
		
		if(StringUtils.isNotEmpty(_searchVO.getSchKeyWord())) {
			parameter.append("schKeyWord=");
			parameter.append(_searchVO.getSchKeyWord());
			parameter.append("&amp;");
		}
		
		if(StringUtils.isNotEmpty(_searchVO.getSchKeyValue())) {
			parameter.append("schKeyValue=");
			parameter.append(_searchVO.getSchKeyValue());
			parameter.append("&amp;");
		}

		if(StringUtils.isNotEmpty(this.parameter)) {
			parameter.append(this.parameter);
		}
		
		return parameter.toString();
	}


	/**
	 * 검색 조건 설정
	 * @param searchVO
	 */
	public void setSearchSetting(SearchVO searchVO){

		if(searchVO.getUnitScale() <= 0) {
			searchVO.setUnitScale(searchVO.getDefUnitScale());
		}
		
		// 현재 페이지의 게시물 시작 번호를 처리
		searchVO.setUnitNumber(PagingUtil.getStartUnitNumber(searchVO.getPageIndex(), searchVO.getUnitScale()));
		searchVO.setFirstIndex(PagingUtil.getStartUnitNumber(searchVO.getPageIndex(), searchVO.getUnitScale()));
		searchVO.setLastIndex(searchVO.getFirstIndex() + (searchVO.getUnitScale()-1));
	}

	/**
	 * 페이징 설정
	 * @return
	 */
	public String pagingTextTemp() {
		
		int nowPage			= searchVO.getPageIndex();	// 현재 페이지
		int startPage		= 0;	// 시작 페이지
		int endPage			= 0;	// 마지막 페이지
		int movePage		= 0;	// 이동할 페이지
		int totalPage		= 0;	// 총페이지

		int unitScale		= searchVO.getUnitScale();
		int pageScale		= searchVO.getPageScale();

		String parameter	= this.parameterInfo(searchVO);
		StringBuffer text	= new StringBuffer();

		startPage	= ((nowPage - 1) / pageScale) * pageScale + 1;	//@@ 시작 페이지번호 구하기
		endPage		= (((startPage - 1) + pageScale) / pageScale * pageScale);	//@@ 마지막 페이지번호 구하기
		totalPage	= PagingUtil.totalPage(totalRecord, unitScale);	//@@ 총페이지 수
		
		// 총 페이지 수가 계산된 마지막페이지 번호보다 작을경우 총 페이지 수가 마지막페이지 번호가 됨
		if (totalPage <= endPage){
			endPage = totalPage;
		}

		// 첫번째 페이지 인덱스 화면이 아닌경우
		if (nowPage > pageScale){
			// 시작페이지 번호보다 1 적은 페이지로 이동
		    movePage = startPage - 1;
		    text.append("<a href=\"");
		    text.append(action);
		    text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
		    text.append(movePage);
		    text.append("\">이전</a>");
		}else{
			text.append("이전");
		}

		// 시작페이지 번호부터 마지막페이지 번호까지 화면에 표시
		movePage = startPage;
		while (movePage <= endPage){
		    if (movePage == nowPage){
		    	text.append("<font color=\"red\"><b>"+nowPage+"</b></font>");
			}else{
				text.append("<a href=\"");
				text.append(action);
				text.append("?");
				text.append(parameter);
				text.append("pageIndex=");
				text.append(movePage);
				text.append("\"><b>");
				text.append(movePage);
				text.append("</b></a>");
			}
			movePage++;
		}
		
		// 뒤에 페이지가 더 있는경우
		if (totalPage > endPage){
			movePage = endPage + 1;  
			text.append("<a href=\"");
			text.append(action);
			text.append("?");
			text.append(parameter);
			text.append("pageIndex=");
			text.append(movePage);
			text.append("\">다음</a>");
		}else{
			text.append("다음");
		}
		
		return text.toString();
	}

	
}