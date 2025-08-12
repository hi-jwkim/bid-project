package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserCompanyServiceVO;

public interface UserCompanyServiceService {

	List<UserCompanyServiceVO> userCompanyServiceLst(UserCompanyServiceVO _vo1);

	UserCompanyServiceVO userCompanyServiceSel(UserCompanyServiceVO _vo1);

	int userCompanyServiceIns(UserCompanyServiceVO _vo1);

	int userCompanyServiceUpd(UserCompanyServiceVO _vo1);

	int userCompanyServiceSave(UserCompanyServiceVO _vo1);

	int userCompanyServiceDel(UserCompanyServiceVO _vo1);

}