package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserCompanySearchVO;

public interface UserCompanySearchService {

	List<UserCompanySearchVO> userCompanySearchLst(UserCompanySearchVO _vo1);

	int userCompanySearchCnt(UserCompanySearchVO _vo1);

}
