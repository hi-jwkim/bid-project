package dexcore.cmmn.service;

import dexcore.cmmn.vo.LoginSessionVO;

public interface CmmnService {

	LoginSessionVO loginSessionSel(LoginSessionVO _vo1);

	int loginSessionIns(LoginSessionVO _vo1);

	int loginSessionDel(LoginSessionVO _vo1);

}
