package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserLoginHistoryService;
import dexcore.member.vo.UserLoginHistoryVO;

@Service("userLoginHistoryService")
public class UserLoginHistoryServiceImpl extends EgovAbstractServiceImpl implements UserLoginHistoryService{

	@Resource(name="userDAO")
	private UserDAO userDAO;
	
	@Override
	public List<UserLoginHistoryVO> userLoginHistorySearchLst(UserLoginHistoryVO _userLoginHistoryVO){
		return userDAO.userLoginHistorySearchLst(_userLoginHistoryVO);
	}
	
	@Override
	public int userLoginHistorySearchCnt(UserLoginHistoryVO _userLoginHistoryVO){
		return userDAO.userLoginHistorySearchCnt(_userLoginHistoryVO);
	}
	
}