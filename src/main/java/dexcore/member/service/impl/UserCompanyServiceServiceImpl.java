package dexcore.member.service.impl;

import java.util.List;

import dexcore.erp.service.ErpService;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserCompanyServiceService;
import dexcore.member.vo.UserCompanyServiceVO;

	
@Service("userCompanyServiceService")
public class UserCompanyServiceServiceImpl extends EgovAbstractServiceImpl implements UserCompanyServiceService{
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private ErpService erpService;

	@Override
	public List<UserCompanyServiceVO> userCompanyServiceLst(UserCompanyServiceVO _userCompanyServiceVO){
		return userDAO.userCompanyServiceLst(_userCompanyServiceVO);
	}

	@Override
	public UserCompanyServiceVO userCompanyServiceSel(UserCompanyServiceVO _userCompanyServiceVO){
		return userDAO.userCompanyServiceSel(_userCompanyServiceVO);
	}

	@Override
	public int userCompanyServiceIns(UserCompanyServiceVO _userCompanyServiceVO){
		return userDAO.userCompanyServiceIns(_userCompanyServiceVO);
	}

	@Override
	public int userCompanyServiceUpd(UserCompanyServiceVO _userCompanyServiceVO){
		return userDAO.userCompanyServiceUpd(_userCompanyServiceVO);
	}

	@Override
	public int userCompanyServiceSave(UserCompanyServiceVO _userCompanyServiceVO){
		if(StringUtils.defaultString(_userCompanyServiceVO.getCode()).equals("")) {
			_userCompanyServiceVO.setCode(SecurityUtil.getUuid());
			_userCompanyServiceVO.setErpSeq(erpService.getErpSeqNextVal("service"));
			return userDAO.userCompanyServiceIns(_userCompanyServiceVO);
		}else {
			return userDAO.userCompanyServiceUpd(_userCompanyServiceVO);
		}
	}

	@Override
	public int userCompanyServiceDel(UserCompanyServiceVO _userCompanyServiceVO){
		return userDAO.userCompanyServiceDel(_userCompanyServiceVO);
	}

}
