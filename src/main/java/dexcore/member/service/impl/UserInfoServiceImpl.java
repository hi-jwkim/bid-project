package dexcore.member.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserInfoService;
import dexcore.member.vo.UserInfoVO;
import dexcore.member.vo.UserCompanyVO;
import dexcore.member.vo.UserVO;

@Service
public class UserInfoServiceImpl implements UserInfoService{

	@Autowired
	private UserDAO userDAO;
	
	@Override
	public List<UserInfoVO> userInfoLst(List<String> _userKeyLst){
		
		UserVO userVO								= null;
		UserInfoVO userInfoVO						= null;
		UserCompanyVO userProfileVO					= null;
		List<UserVO> userLst						= null;
		List<UserInfoVO> userInfoLst				= null;
		List<String> userProfileUserKeyLst			= null;
		List<UserCompanyVO> userProfileLst			= null;

		if(_userKeyLst.size() > 0) {

			userVO					= new UserVO();
			userVO.setArrUserKey(_userKeyLst.toArray(new String[_userKeyLst.size()]));
			userLst					= userDAO.userLst(userVO);
			userInfoLst				= new ArrayList<UserInfoVO>();
			userProfileUserKeyLst	= new ArrayList<String>();
			
			for(int i=0;i<userLst.size();i++) {
				
				/**
				 * 사용자 구분 ( 일반, 관리자 등등 ) 조회
				 * 사용자 구분에 따라 ROLE 역할 지정 가능
				 */
				
				userVO = userLst.get(i);
				if(userVO!=null) {

					userInfoVO = new UserInfoVO();
					userInfoVO.setUserKey(userVO.getUserKey());
					userInfoVO.setUserId(userVO.getUserId());
					userInfoLst.add(userInfoVO);
					
				}
			}

			if(userProfileUserKeyLst.size() > 0) {
				userProfileVO = new UserCompanyVO();
				userProfileVO.setArrUserKey(userProfileUserKeyLst.toArray(new String[userProfileUserKeyLst.size()]));
				userProfileLst = userDAO.userCompanyLst(userProfileVO);			
				for(int i=0;i<userInfoLst.size();i++) {
					userInfoVO = userInfoLst.get(i);
					if(userInfoVO!=null) {
						for(int j=0;j<userProfileLst.size();j++) {
							userProfileVO = userProfileLst.get(j);
							if(userInfoVO.getUserKey().equals(userProfileVO.getUserKey())) {
								userInfoVO.setUsernm(userProfileVO.getCeo());
							}
						}
					}
				}
			}
			
		}
		
		
		return userInfoLst;
	}
	
}
