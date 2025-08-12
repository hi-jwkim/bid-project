package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserAuthService;
import dexcore.member.vo.UserAuthVO;

@Service("userAuthService")
public class UserAuthServiceImpl extends EgovAbstractServiceImpl implements UserAuthService{

	@Resource(name="userDAO")
	private UserDAO userDAO;
	
	@Override
	public List<UserAuthVO> userAuthSearchLst(UserAuthVO _userAuthVO){
		return userDAO.userAuthSearchLst(_userAuthVO);
	}
	
	@Override
	public UserAuthVO userAuthSel(UserAuthVO _userAuthVO){
		return userDAO.userAuthSel(_userAuthVO);
	}

	@Override
	public UserAuthVO userAuthEmailSel(String email) {
		return userDAO.userAuthEmailSel(email);
	}

	@Override
	public UserAuthVO userAuthUnoSel(UserAuthVO _userAuthVO){
		return userDAO.userAuthUnoSel(_userAuthVO);
	}
	
	@Override
	public int userAuthCnt(UserAuthVO _userAuthVO){
		return userDAO.userAuthCnt(_userAuthVO);
	}


	@Override
	//윤리경영 실천 서약서 조회
	public String userEthicalOath() {
		return userDAO.userEthicalOath();
	};

	@Override
	//윤리경영 실천 서약서 동의 체크
	public int userEthicalOathChk(String userKey) {
		return userDAO.userEthicalOathChk(userKey);
	}

	@Override
	//윤리경영 실천 서양서 동의 처리
	public int userEthicalAgreeIns(String userKey) {
		return userDAO.userEthicalAgreeIns(userKey);
	}

	@Override
	//윤리경영 실천 서약서 조회
	public String userPrivacyPolicy() {
		return userDAO.userPrivacyPolicy();
	};

	@Override
	//윤리경영 실천 서약서 동의 체크
	public int userPrivacyPolicyChk(String userKey) {
		return userDAO.userPrivacyPolicyChk(userKey);
	}

	@Override
	//윤리경영 실천 서양서 동의 처리
	public int userPrivacyAgreeIns(String userKey) {
		return userDAO.userPrivacyAgreeIns(userKey);
	}
}
