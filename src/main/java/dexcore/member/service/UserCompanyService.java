package dexcore.member.service;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;

public interface UserCompanyService {

	UserCompanyVO userCompanySel(UserCompanyVO _vo1);

    UserCompanyVO userCompanyEmailSel(String email);

    int userCompanyIns(UserCompanyVO _vo1, UserCompanyManagerVO _vo2, FileTempVO _vo3);

	int userCompanyUpd(UserCompanyVO _vo1, FileTempVO _vo2, FileVO _vo3);

}
