package dexcore.cmmn.service.impl;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.CmmnDAO;
import dexcore.cmmn.service.CmmnService;
import dexcore.cmmn.vo.LoginSessionVO;

@Service("cmmnService")
public class CmmnServiceImpl extends EgovAbstractServiceImpl implements CmmnService{

	@Autowired
	private CmmnDAO cmmnDAO;

	@Override
	public LoginSessionVO loginSessionSel(LoginSessionVO _loginSessionVO){
		return cmmnDAO.loginSessionSel(_loginSessionVO);
	}

	@Override
	public int loginSessionIns(LoginSessionVO _loginSessionVO){
		return cmmnDAO.loginSessionIns(_loginSessionVO);
	}
	
	@Override
	public int loginSessionDel(LoginSessionVO _loginSessionVO){
		return cmmnDAO.loginSessionDel(_loginSessionVO);
	}

}
