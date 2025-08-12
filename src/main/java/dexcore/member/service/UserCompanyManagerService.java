package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserCompanyManagerVO;

public interface UserCompanyManagerService {

	List<UserCompanyManagerVO> userCompanyManagerLst(UserCompanyManagerVO _vo1);

	UserCompanyManagerVO userCompanyManagerSel(UserCompanyManagerVO _vo1);

    UserCompanyManagerVO userCompanyManagerEmailSel(String email);

    int userCompanyManagerSalesGubunCnt(UserCompanyManagerVO _vo1);

	int userCompanyManagerIns(UserCompanyManagerVO _vo1);

	int userCompanyManagerUpd(UserCompanyManagerVO _vo1);

	int userCompanyManagerDel(UserCompanyManagerVO _vo1);

}