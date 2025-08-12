package dexcore.member.service.impl;

import java.util.List;

import javax.annotation.Resource;

import dexcore.erp.service.ErpService;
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
import dexcore.member.service.UserCompanyLicenseService;
import dexcore.member.vo.UserCompanyLicenseVO;

/**
 * 보유면허(공사) 비즈니스
 */
@Service("userCompanyLicenseService")
public class UserCompanyLicenseServiceImpl extends EgovAbstractServiceImpl implements UserCompanyLicenseService{
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private FileProp fileProp;

	@Autowired
	private ErpService erpService;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	
	@Override
	public List<UserCompanyLicenseVO> userCompanyLicenseLst(UserCompanyLicenseVO _userCompanyLicenseVO){
		return userDAO.userCompanyLicenseLst(_userCompanyLicenseVO);
	}

	@Override
	public UserCompanyLicenseVO userCompanyLicenseSel(UserCompanyLicenseVO _userCompanyLicenseVO){
		return userDAO.userCompanyLicenseSel(_userCompanyLicenseVO);
	}
	
	@Override
	public int userCompanyLicenseIns(UserCompanyLicenseVO _userCompanyLicenseVO, FileTempVO _fileTempVO){
		
		int result = 0;
		_userCompanyLicenseVO.setCode(SecurityUtil.getUuid());
		_userCompanyLicenseVO.setLinkId(SecurityUtil.getUuid());
		_userCompanyLicenseVO.setErpSeq(erpService.getErpSeqNextVal("license"));
		
		result = userDAO.userCompanyLicenseIns(_userCompanyLicenseVO);
		
		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyLicenseVO.getLinkId());
		
		return result;
		
	}
	
	@Override
	public int userCompanyLicenseUpd(UserCompanyLicenseVO _userCompanyLicenseVO, FileTempVO _fileTempVO, FileVO _fileVO){
		
		int result = 0;
		
		UserCompanyLicenseVO userCompanyLicenseSel = userDAO.userCompanyLicenseSel(_userCompanyLicenseVO);
		
		if(userCompanyLicenseSel != null) {
			
			result = userDAO.userCompanyLicenseUpd(_userCompanyLicenseVO);
			
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanyLicenseSel.getLinkId());

		}
		
		return result;
	}

	@Override
	public int userCompanyLicenseDel(UserCompanyLicenseVO _userCompanyLicenseVO){
		return userDAO.userCompanyLicenseDel(_userCompanyLicenseVO);
	}

}
