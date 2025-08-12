package dexcore.cmmn.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.HandlingItemVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("handlingItemDAO")
public class HandlingItemDAO extends DefualtAbstractMapper{

	public List<HandlingItemVO> handlingItemLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemLst", _vo1);
	}

	public List<HandlingItemVO> handlingItemPathLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemPathLst", _vo1);
	}

	public List<HandlingItemVO> handlingItemEntiretyLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemEntiretyLst", _vo1);
	}

	public List<HandlingItemVO> handlingItemReverseEntiretyLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemReverseEntiretyLst", _vo1);
	}

	public List<HandlingItemVO> handlingItemDepthLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemDepthLst", _vo1);
	}
	
	public List<HandlingItemVO> handlingItemSubLst(HandlingItemVO _vo1){
		return selectList("HandlingItemDAO.handlingItemSubLst", _vo1);
	}
	
	public HandlingItemVO handlingItemSel(HandlingItemVO _vo1){
		return selectOne("HandlingItemDAO.handlingItemSel", _vo1);
	}

	public int handlingItemSubCnt(HandlingItemVO _vo1){
		return selectOne("HandlingItemDAO.handlingItemSubCnt", _vo1);
	}

	public int handlingItemIns(HandlingItemVO _vo1){
		return insert("HandlingItemDAO.handlingItemIns", _vo1);
	}
	
	public int handlingItemUpd(HandlingItemVO _vo1){
		return update("HandlingItemDAO.handlingItemUpd", _vo1);
	}
	
	public int handlingItemOrdersUpd(HandlingItemVO _vo1){
		return update("HandlingItemDAO.handlingItemOrdersUpd", _vo1);
	}
	
	public int handlingItemOrdersInitUpd(HandlingItemVO _vo1){
		return update("HandlingItemDAO.handlingItemOrdersInitUpd", _vo1);
	}
	
	public int handlingItemUseUpd(HandlingItemVO _vo1){
		return update("HandlingItemDAO.handlingItemUseUpd", _vo1);
	}

	public int handlingItemDel(HandlingItemVO _vo1){
		return update("HandlingItemDAO.handlingItemDel", _vo1);
	}

	public List<HandlingItemVO> handlingItemNewLst(HandlingItemVO _vo1) {return selectList("HandlingItemDAO.handlingItemNewLst", _vo1); }

	public List<HandlingItemVO> handlingItemHierLst() { return selectList("HandlingItemDAO.handlingItemHierLst"); }

	public Integer handlingItemHierLvl(String ctgrId) {
		return selectOne("HandlingItemDAO.handlingItemHierLvl", ctgrId);
	}

}