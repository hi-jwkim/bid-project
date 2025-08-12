package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserCompanyCreditRatingService;
import dexcore.member.vo.UserCompanyCreditRatingVO;

/**
 * 신용평가 비즈니스
 */
@Service("userCompanyCreditRatingService")
public class UserCompanyCreditRatingServiceImpl extends EgovAbstractServiceImpl implements UserCompanyCreditRatingService{

	@Autowired
	private FileProp fileProp;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	@Autowired
	private UserDAO userDAO;

	@Override
	public List<UserCompanyCreditRatingVO> userCompanyCreditRatingLst(UserCompanyCreditRatingVO _userCompanyCreditRatingVO){
		return userDAO.userCompanyCreditRatingLst(_userCompanyCreditRatingVO);
	}

	@Override
	public UserCompanyCreditRatingVO userCompanyCreditRatingSel(UserCompanyCreditRatingVO _userCompanyCreditRatingVO){
		return userDAO.userCompanyCreditRatingSel(_userCompanyCreditRatingVO);
	}

	@Override
	public int userCompanyCreditYearCnt(UserCompanyCreditRatingVO _userCompanyCreditRatingVO){
		return userDAO.userCompanyCreditYearCnt(_userCompanyCreditRatingVO);
	}

	@Override
	public int userCompanyCreditRatingIns(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, FileTempVO _fileTempVO){

		int result = 0;

		_userCompanyCreditRatingVO.setCode(SecurityUtil.getUuid());
		_userCompanyCreditRatingVO.setLinkId(SecurityUtil.getUuid());

		result = userDAO.userCompanyCreditRatingIns(_userCompanyCreditRatingVO);

		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyCreditRatingVO.getLinkId());
		
		return result;
	}
	
	@Override
	public int userCompanyCreditRatingUpd(UserCompanyCreditRatingVO _userCompanyCreditRatingVO, FileTempVO _fileTempVO, FileVO _fileVO){

		int result = 0;

		UserCompanyCreditRatingVO userCompanyCreditRatingSel = userDAO.userCompanyCreditRatingSel(_userCompanyCreditRatingVO);
		
		if(userCompanyCreditRatingSel != null) {

			result =  userDAO.userCompanyCreditRatingUpd(_userCompanyCreditRatingVO);

			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanyCreditRatingSel.getLinkId());

		}
		
		return result;
	}

	@Override
	public int userCompanyCreditRatingDel(UserCompanyCreditRatingVO _userCompanyCreditRatingVO){
		return userDAO.userCompanyCreditRatingDel(_userCompanyCreditRatingVO);
	}
	
}
