package dexcore.bbs.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.bbs.vo.BbsSearchVO;
import dexcore.bbs.vo.BbsTblVO;
import dexcore.bbs.vo.BbsVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("bbsDAO")
public class BbsDAO extends DefualtAbstractMapper{
	
	public BbsTblVO bbsTblSel(BbsTblVO _vo1){
		return selectOne("BbsDAO.bbsTblSel", _vo1);
	}

	public List<BbsSearchVO> bbsSearchLst(BbsSearchVO _vo1){
		return selectList("BbsDAO.bbsSearchLst", _vo1);
	}

	public BbsVO bbsSel(BbsVO _vo1){
		return selectOne("BbsDAO.bbsSel", _vo1);
	}
	
	public int bbsSearchCnt(BbsSearchVO _vo1){
		return selectOne("BbsDAO.bbsSearchCnt", _vo1);
	}

	public int bbsIns(BbsVO _vo1){
		return insert("BbsDAO.bbsIns", _vo1);
	}

	public int bbsUpd(BbsVO _vo1){
		return update("BbsDAO.bbsUpd", _vo1);
	}

	public int bbsInquiryPlusUpd(BbsVO _vo1){
		return update("BbsDAO.bbsInquiryPlusUpd", _vo1);
	}

	public int bbsDel(BbsVO _vo1){
		return update("BbsDAO.bbsDel", _vo1);
	}

}