package dexcore.common.taglib;

import dexcore.common.vo.PagingInfo;

public class PagingTaglib{

	public static int listNumber(PagingInfo _pagingVO, int _count){
		return _pagingVO.getTotalRecord() + 1 - ((_pagingVO.getSearchVO().getPageIndex() - 1) * _pagingVO.getSearchVO().getUnitScale() + _count);
	}
	
	public static String pagingText(PagingInfo _pagingVO){
		return _pagingVO.pagingText();
	}

	public static String pagingTextAjax(PagingInfo _pagingVO){
		return _pagingVO.pagingTextAjax();
	}

}