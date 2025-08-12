package dexcore.member.service;

import dexcore.member.vo.UserApprovalDenyVO;
import dexcore.member.vo.UserApprovalRefVO;
import dexcore.member.vo.UserVO;

import java.util.List;

public interface UserService {

	UserVO userSel(UserVO _vo1);

	int userCnt(UserVO _vo1);

	int userIns(UserVO _vo1);

	int userPasswdUpd(UserVO _vo1);

	int userLoginNumberInitUpd(UserVO _vo1);

	int userLoginFailedCntUpd(UserVO _vo1);

	int userLoginFailedCntInitUpd(UserVO _vo1);

	UserApprovalDenyVO userApprovalDenyReasonLatestSel(UserVO _userVO);

	List<UserApprovalDenyVO> userApprovalDenyReasonLst(UserVO _userVO);

	UserApprovalRefVO userApprovalRefReasonLatestSel(UserVO _userVO);

	List<UserApprovalRefVO> userApprovalRefReasonLst(UserVO _userVO);

	int userApprovalUpd(UserVO _vo1, String regUserKey, String regUserName, String regUserTel) throws Exception;

	int userApprovalCancelUpd(UserVO _vo1) throws Exception;

	List<String> userManagerMailLst(String userId) throws Exception;

	String passwordMailCodeCheck(String userId) throws Exception;

	void insertMailCerti(String userId, String code);

	int updateUserPassword(String passwd, String userId) throws Exception;
}
