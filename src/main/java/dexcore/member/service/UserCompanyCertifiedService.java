package dexcore.member.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyCertifiedVO;

public interface UserCompanyCertifiedService {

	List<UserCompanyCertifiedVO> userCompanyCertifiedLst(UserCompanyCertifiedVO _vo1);

	UserCompanyCertifiedVO userCompanyCertifiedSel(UserCompanyCertifiedVO _vo1);

	int userCompanyCertifiedIns(UserCompanyCertifiedVO _vo1, FileTempVO _vo2);

	int userCompanyCertifiedUpd(UserCompanyCertifiedVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int userCompanyCertifiedDel(UserCompanyCertifiedVO _vo1);

}