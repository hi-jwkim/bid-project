package dexcore.cmmn.dao;


import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.LoginSessionVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("cmmnDAO")
public class CmmnDAO extends DefualtAbstractMapper{
	
	public LoginSessionVO loginSessionSel(LoginSessionVO _vo1){
		return selectOne("CmmnDAO.loginSessionSel", _vo1);
	}

	public int loginSessionIns(LoginSessionVO _vo1){
		return insert("CmmnDAO.loginSessionIns", _vo1);
	}

	public int loginSessionDel(LoginSessionVO _vo1){
		return delete("CmmnDAO.loginSessionDel", _vo1);
	}

}