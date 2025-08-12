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
import dexcore.member.service.UserCompanyCertifiedService;
import dexcore.member.vo.UserCompanyCertifiedVO;

/**
 * 인증 및 기타 비즈니스
 */
@Service("userCompanyCertifiedService")
public class UserCompanyCertifiedServiceImpl extends EgovAbstractServiceImpl implements UserCompanyCertifiedService{

	@Autowired
	private FileProp fileProp;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	@Autowired
	private UserDAO userDAO;

	@Override
	public List<UserCompanyCertifiedVO> userCompanyCertifiedLst(UserCompanyCertifiedVO _userCompanyCertifiedVO){
		return userDAO.userCompanyCertifiedLst(_userCompanyCertifiedVO);
	}

	@Override
	public UserCompanyCertifiedVO userCompanyCertifiedSel(UserCompanyCertifiedVO _userCompanyCertifiedVO){
		return userDAO.userCompanyCertifiedSel(_userCompanyCertifiedVO);
	}

	@Override
	public int userCompanyCertifiedIns(UserCompanyCertifiedVO _userCompanyCertifiedVO, FileTempVO _fileTempVO){
		
		int result = 0;
		_userCompanyCertifiedVO.setCode(SecurityUtil.getUuid());
		_userCompanyCertifiedVO.setLinkId(SecurityUtil.getUuid());
		
		result = userDAO.userCompanyCertifiedIns(_userCompanyCertifiedVO);
		
		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyCertifiedVO.getLinkId());
		
		return result;
	}
	
	@Override
	public int userCompanyCertifiedUpd(UserCompanyCertifiedVO _userCompanyCertifiedVO, FileTempVO _fileTempVO, FileVO _fileVO){
		
		int result = 0;
		
		UserCompanyCertifiedVO userCompanyCertifiedSel = userDAO.userCompanyCertifiedSel(_userCompanyCertifiedVO);
		
		if(userCompanyCertifiedSel != null) {
			
			result = userDAO.userCompanyCertifiedUpd(_userCompanyCertifiedVO);
			
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanyCertifiedSel.getLinkId());

		}
		
		return result;
	}

	@Override
	public int userCompanyCertifiedDel(UserCompanyCertifiedVO _userCompanyCertifiedVO){
		return userDAO.userCompanyCertifiedDel(_userCompanyCertifiedVO);
	}

}
