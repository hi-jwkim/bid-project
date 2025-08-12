package dexcore.cmmn.service;

import java.util.List;
import java.util.Map;

import dexcore.cmmn.vo.HandlingItemVO;

public interface HandlingItemService {

	List<HandlingItemVO> handlingItemLst(HandlingItemVO _vo1);

	List<HandlingItemVO> handlingItemPathLst(HandlingItemVO _vo1);

	List<HandlingItemVO> handlingItemEntiretyLst(HandlingItemVO _vo1);
	
	List<HandlingItemVO> handlingItemReverseEntiretyLst(HandlingItemVO _vo1);
	
	HandlingItemVO handlingItemSel(HandlingItemVO _vo1);

	int handlingItemIns(HandlingItemVO _vo1);

	int handlingItemUpd(HandlingItemVO _vo1);

	int handlingItemOrdersUpd(HandlingItemVO _vo1);
	
	int handlingItemDel(HandlingItemVO _vo1);

	List<HandlingItemVO> handlingItemHierLst(String _str1);

	Integer handlingItemHierLvl(String ctgrId);
}