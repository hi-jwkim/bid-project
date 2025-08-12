package dexcore.member.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyConstructVO;

public interface UserCompanyConstructService {
	
	List<UserCompanyConstructVO> userCompanyConstructLst(UserCompanyConstructVO _vo1);

	UserCompanyConstructVO userCompanyConstructSel(UserCompanyConstructVO _vo1);

	int userCompanyConstructSave(UserCompanyConstructVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int userCompanyConstructDel(UserCompanyConstructVO _vo1);

}