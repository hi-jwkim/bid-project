package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import dexcore.erp.service.ErpService;
import org.apache.commons.lang3.StringUtils;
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
import dexcore.member.service.UserCompanyConstructService;
import dexcore.member.vo.UserCompanyConstructVO;
import dexcore.member.vo.UserCompanyFacilitiesVO;

/**
 * 품목 & 공종 & 주요거래처(공사) 비즈니스
 */
@Service("userCompanyConstructService")
public class UserCompanyConstructServiceImpl extends EgovAbstractServiceImpl implements UserCompanyConstructService{
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private FileProp fileProp;

	@Autowired
	private ErpService erpService;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	
	@Override
	public List<UserCompanyConstructVO> userCompanyConstructLst(UserCompanyConstructVO _userCompanyConstructVO){
		return userDAO.userCompanyConstructLst(_userCompanyConstructVO);
	}

	@Override
	public UserCompanyConstructVO userCompanyConstructSel(UserCompanyConstructVO _userCompanyConstructVO){
		return userDAO.userCompanyConstructSel(_userCompanyConstructVO);
	}
	
	@Override
	public int userCompanyConstructSave(UserCompanyConstructVO _userCompanyConstructVO, FileTempVO _fileTempVO, FileVO _fileVO){
		int result = 0;
		if(StringUtils.defaultString(_userCompanyConstructVO.getCode()).equals("")) {
			_userCompanyConstructVO.setCode(SecurityUtil.getUuid());
			_userCompanyConstructVO.setLinkId(SecurityUtil.getUuid());
			_userCompanyConstructVO.setErpSeq(erpService.getErpSeqNextVal("construction"));
			result = userDAO.userCompanyConstructIns(_userCompanyConstructVO); 
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyConstructVO.getLinkId());
		}else {
			UserCompanyConstructVO userCompanyConstructSel = userDAO.userCompanyConstructSel(_userCompanyConstructVO);
			if(userCompanyConstructSel!=null) {
				result = userDAO.userCompanyConstructUpd(_userCompanyConstructVO);
				FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanyConstructSel.getLinkId());
			}
		}
		return result;
	}

	@Override
	public int userCompanyConstructDel(UserCompanyConstructVO _userCompanyConstructVO){
		int result = 0;
		UserCompanyConstructVO userCompanyConstructSel = userDAO.userCompanyConstructSel(_userCompanyConstructVO);
		if(userCompanyConstructSel!=null) {
			result = userDAO.userCompanyConstructDel(_userCompanyConstructVO);
		}
		return result;
	}
}
