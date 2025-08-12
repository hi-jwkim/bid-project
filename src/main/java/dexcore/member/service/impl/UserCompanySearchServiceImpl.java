package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserCompanySearchService;
import dexcore.member.vo.UserCompanySearchVO;

/**
 * 협력업체 조회 비즈니스
 */
@Service("userCompanySearchService")
public class UserCompanySearchServiceImpl extends EgovAbstractServiceImpl implements UserCompanySearchService{
	
	@Resource(name="userDAO")
	private UserDAO userDAO;
	
	@Override
	public List<UserCompanySearchVO> userCompanySearchLst(UserCompanySearchVO _userCompanySearchVO){
		return userDAO.userCompanySearchLst(_userCompanySearchVO);
	}
	
	@Override
	public int userCompanySearchCnt(UserCompanySearchVO _userCompanySearchVO){
		return userDAO.userCompanySearchCnt(_userCompanySearchVO);
	}

}
