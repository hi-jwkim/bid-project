package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserLoginHistoryVO;

public interface UserLoginHistoryService {

	List<UserLoginHistoryVO> userLoginHistorySearchLst(UserLoginHistoryVO _vo1);

	int userLoginHistorySearchCnt(UserLoginHistoryVO _vo1);

}
