package dexcore.bbs.service.impl;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.bbs.dao.BbsDAO;
import dexcore.bbs.service.BbsTblService;
import dexcore.bbs.vo.BbsTblVO;

@Service("bbsTblService")
public class BbsTblServiceImpl extends EgovAbstractServiceImpl implements BbsTblService{

	@Autowired
	private BbsDAO bbsDAO;
	
	@Override
	public BbsTblVO bbsTblSel(BbsTblVO _bbsTblVO){
		return bbsDAO.bbsTblSel(_bbsTblVO);
	}
	
}
