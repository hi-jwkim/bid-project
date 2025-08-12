package dexcore.member.service.impl;

import java.util.List;
import java.util.Optional;

import dexcore.erp.service.ErpService;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.vo.UserCompanyManagerVO;

/**
 * 협력업체 (영업)담당자 비즈니스
 */
	
@Service("userCompanyManagerService")
public class UserCompanyManagerServiceImpl extends EgovAbstractServiceImpl implements UserCompanyManagerService{
	
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private ErpService erpService;

	@Override
	public List<UserCompanyManagerVO> userCompanyManagerLst(UserCompanyManagerVO _userCompanyManagerVO){
		return userDAO.userCompanyManagerLst(_userCompanyManagerVO);
	}
	
	@Override
	public UserCompanyManagerVO userCompanyManagerSel(UserCompanyManagerVO _userCompanyManagerVO){
		return userDAO.userCompanyManagerSel(_userCompanyManagerVO);
	}

	@Override
	public UserCompanyManagerVO userCompanyManagerEmailSel(String email) {
		return userDAO.userCompanyManagerEmailSel(email);
	}

	@Override
	public int userCompanyManagerSalesGubunCnt(UserCompanyManagerVO _userCompanyManagerVO){
		return userDAO.userCompanyManagerSalesGubunCnt(_userCompanyManagerVO);
	}

	@Override
	public int userCompanyManagerIns(UserCompanyManagerVO _userCompanyManagerVO){
		
		int result = 0;
		if(Optional.ofNullable(_userCompanyManagerVO.getSalesGubun()).isEmpty()) {
			_userCompanyManagerVO.setSalesGubun("N");
		}
		_userCompanyManagerVO.setCode(SecurityUtil.getUuid());
		_userCompanyManagerVO.setErpManagerCno(erpService.getErpSeqNextVal("emp"));

		result += userDAO.userCompanyManagerIns(_userCompanyManagerVO);
		
		return result;
	}
	
	@Override
	public int userCompanyManagerUpd(UserCompanyManagerVO _userCompanyManagerVO){
		if(Optional.ofNullable(_userCompanyManagerVO.getSalesGubun()).isEmpty()) {
			_userCompanyManagerVO.setSalesGubun("N");
		}
		return userDAO.userCompanyManagerUpd(_userCompanyManagerVO);
	}

	@Override
	public int userCompanyManagerDel(UserCompanyManagerVO _userCompanyManagerVO){
		
		int result = 0;
		
		UserCompanyManagerVO userCompanyManagerSel = userDAO.userCompanyManagerSel(_userCompanyManagerVO);
		
		if(userCompanyManagerSel != null) {
			
			if(StringUtils.defaultString(userCompanyManagerSel.getSalesGubun()).equals("Y")) {
				
				/*
				 * 영업이 한건만 있을 경우 삭제 불가
				 */

				int salesGubunCnt = userDAO.userCompanyManagerSalesGubunCnt(_userCompanyManagerVO);

				if(salesGubunCnt > 1) {

					/*
					 * 한개 이상만 삭제 가능
					 */
					result = userDAO.userCompanyManagerDel(_userCompanyManagerVO);
				}

			}else {
				
				/*
				 * 영업을 삭제 하지 않을 경우, 그냥 삭제
				 */
				
				result = userDAO.userCompanyManagerDel(_userCompanyManagerVO);
				
			}
		}
		
		return result;
	}
	

}
