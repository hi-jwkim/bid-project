package dexcore.member.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyFacilitiesVO;

public interface UserCompanyFacilitiesService {

	List<UserCompanyFacilitiesVO> userCompanyFacilitiesLst(UserCompanyFacilitiesVO _vo1);

	UserCompanyFacilitiesVO userCompanyFacilitiesSel(UserCompanyFacilitiesVO _vo1);

	int userCompanyFacilitiesSave(UserCompanyFacilitiesVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int userCompanyFacilitiesDel(UserCompanyFacilitiesVO _vo1);

}