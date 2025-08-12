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
import dexcore.member.service.UserCompanyFacilitiesService;
import dexcore.member.vo.UserCompanyFacilitiesVO;

/**
 * 품목 & 공종 & 주요거래처(설비) 비즈니스
 */
@Service("userCompanyFacilitiesService")
public class UserCompanyFacilitiesServiceImpl extends EgovAbstractServiceImpl implements UserCompanyFacilitiesService{
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private FileProp fileProp;

	@Autowired private ErpService erpService;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	
	@Override
	public List<UserCompanyFacilitiesVO> userCompanyFacilitiesLst(UserCompanyFacilitiesVO _userCompanyFacilitiesVO){
		return userDAO.userCompanyFacilitiesLst(_userCompanyFacilitiesVO);
	}

	@Override
	public UserCompanyFacilitiesVO userCompanyFacilitiesSel(UserCompanyFacilitiesVO _userCompanyFacilitiesVO){
		return userDAO.userCompanyFacilitiesSel(_userCompanyFacilitiesVO);
	}
	
	@Override
	public int userCompanyFacilitiesSave(UserCompanyFacilitiesVO _userCompanyFacilitiesVO, FileTempVO _fileTempVO, FileVO _fileVO){
		int result = 0;
		if(StringUtils.defaultString(_userCompanyFacilitiesVO.getCode()).equals("")) {
			_userCompanyFacilitiesVO.setCode(SecurityUtil.getUuid());
			_userCompanyFacilitiesVO.setLinkId(SecurityUtil.getUuid());
			_userCompanyFacilitiesVO.setErpSeq(erpService.getErpSeqNextVal("facilities"));
			result = userDAO.userCompanyFacilitiesIns(_userCompanyFacilitiesVO); 
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyFacilitiesVO.getLinkId());
		}else {
			UserCompanyFacilitiesVO userCompanyFacilitiesSel = userDAO.userCompanyFacilitiesSel(_userCompanyFacilitiesVO);
			if(userCompanyFacilitiesSel!=null) {
				result = userDAO.userCompanyFacilitiesUpd(_userCompanyFacilitiesVO);
				FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanyFacilitiesSel.getLinkId());
			}
		}
		return result;
	}

	@Override
	public int userCompanyFacilitiesDel(UserCompanyFacilitiesVO _userCompanyFacilitiesVO){
		
		int result = 0;
		UserCompanyFacilitiesVO userCompanyFacilitiesSel = userDAO.userCompanyFacilitiesSel(_userCompanyFacilitiesVO);
		if(userCompanyFacilitiesSel!=null) {
			result = userDAO.userCompanyFacilitiesDel(_userCompanyFacilitiesVO);
		}
		return result;
	}
}
