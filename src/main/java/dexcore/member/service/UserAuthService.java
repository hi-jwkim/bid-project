package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserAuthVO;

public interface UserAuthService {

	List<UserAuthVO> userAuthSearchLst(UserAuthVO _vo1);

	UserAuthVO userAuthSel(UserAuthVO _vo1);

    UserAuthVO userAuthEmailSel(String email);

    UserAuthVO userAuthUnoSel(UserAuthVO _vo1);

	int userAuthCnt(UserAuthVO _vo1);

	String userEthicalOath();

	int userEthicalOathChk(String userKey);

	int userEthicalAgreeIns(String userKey);

	String userPrivacyPolicy();

	int userPrivacyPolicyChk(String userKey);

	int userPrivacyAgreeIns(String userKey);
}