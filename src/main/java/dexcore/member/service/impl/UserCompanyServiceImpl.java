package dexcore.member.service.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

import javax.annotation.Resource;

import dexcore.erp.service.ErpService;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.exception.CmmnException;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.common.util.HttpUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserCompanyService;
import dexcore.member.vo.LegacyCompVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;
import dexcore.member.vo.UserRoleVO;

	
@Service("userCompanyService")
public class UserCompanyServiceImpl extends EgovAbstractServiceImpl implements UserCompanyService{
	
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private FileProp fileProp;

	@Autowired ErpService erpService;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;
	
	@Override
	public UserCompanyVO userCompanySel(UserCompanyVO _userProfileVO){
		return userDAO.userCompanySel(_userProfileVO);
	}

	@Override
	public UserCompanyVO userCompanyEmailSel(String email) {
		return userDAO.userCompanyEmailSel(email);
	}
	
	@Override
	// 협력업체 등록
	public int userCompanyIns(UserCompanyVO _userCompanyVO, UserCompanyManagerVO _userCompanyManagerVO, FileTempVO _fileTempVO){
		
		int result = 0;
				
		String userKey = SecurityUtil.getUuid();
		
		_userCompanyVO.setUserKey(userKey);
		if(_userCompanyVO.getRefUno() != null){
			// 추천인 가입
			_userCompanyVO.setApproval("05");
		}else{
			// 일반 가입
			_userCompanyVO.setApproval("01");
		}
		_userCompanyVO.setUserState("01");
		_userCompanyVO.setBizState("01");
		_userCompanyVO.setUpduser(userKey);
		_userCompanyVO.setReguser(userKey);
		_userCompanyVO.setLinkId(SecurityUtil.getUuid());

		_userCompanyManagerVO.setUserKey(userKey);
		_userCompanyManagerVO.setCode(SecurityUtil.getUuid());
		_userCompanyManagerVO.setSalesGubun("Y");
		_userCompanyManagerVO.setTel(_userCompanyManagerVO.getManagerTel());
		_userCompanyManagerVO.setEmail(_userCompanyManagerVO.getManagerEmail());
		_userCompanyManagerVO.setUpduser(userKey);
		_userCompanyManagerVO.setReguser(userKey);
		
		_fileTempVO.setReguser(userKey);

		UserRoleVO userRoleVO = new UserRoleVO();
		userRoleVO.setUserKey(userKey);
		userRoleVO.setReguser(userKey);
		userRoleVO.setRoleCd("GUEST");

		if(_userCompanyVO.getCompanyType()!=null) {
			_userCompanyVO.setCompanyType(_userCompanyVO.getCompanyType().replace(",", "@_@"));
		}

		LegacyCompVO legacyCompVO = new LegacyCompVO();
		legacyCompVO.setCompRegNo(_userCompanyVO.getUserId());
		LegacyCompVO legacyCompSel = userDAO.legacyCompSel(legacyCompVO);
		if(legacyCompSel==null) {
			/**
			 * 뷰 테이블에서 사업자 번호가 존재 하지 않을 경우, 아무것도 하지 않음
			 * 가입 후 승인 요청 했을 경우 CNO 적용
			 */
			
			int seqEbidComp = userDAO.seqEbidComp();
			
			_userCompanyVO.setCno(seqEbidComp);
			
			String logincode	= "xxx";
			String compcno		= String.valueOf(_userCompanyVO.getCno());
			String compnamekr	= "";
			String compceoname	= "";;
			try {
				compnamekr = URLEncoder.encode(_userCompanyVO.getCompanyKor(), "utf-8");
				compceoname = URLEncoder.encode(_userCompanyVO.getCeo(), "utf-8");
			} catch (UnsupportedEncodingException e1) {
				e1.printStackTrace();
			}

			String compregno	= _userCompanyVO.getUserId();
			String json			= "{\"logincode\":\""+logincode+"\",\"compcno\":"+compcno+",\"compnamekr\":\""+compnamekr+"\",\"compceoname\":\""+compceoname+"\",\"compregno\":\""+compregno+"\"}";
			
			HashMap<String, Object> data = HttpUtil.createCnoApi("https://wcfservice.htenc.co.kr/apipcs/createsubcon", json); 
		
			if(data!=null) {

				if(!String.valueOf(data.get("ResultType")).equals("Success")) {
					try {
						CmmnException.Exception("createCnoApi Error");
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}else {
				try {
					CmmnException.Exception("createCnoApi Error");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			
		}else {
			/**
			 * 뷰 테이블에서 사업자 번호가 존재 할 경우, 뷰 CNO 정보를 넣어준다. 
			 */
			_userCompanyVO.setCno(legacyCompSel.getCno());
		}

		_userCompanyVO.setVendorId(String.valueOf(erpService.postVendorNextVal(_userCompanyVO.getUserId().replace("-", ""))));
//		_userCompanyVO.setVendorId(String.valueOf(erpService.postVendorNextValWithCurl(_userCompanyVO.getUserId().replace("-", ""))));
		_userCompanyManagerVO.setErpManagerCno(erpService.getErpSeqNextVal("emp"));
		
		result = userDAO.userIns(_userCompanyVO);
		result += userDAO.userCompanyIns(_userCompanyVO);
		result += userDAO.userCompanyManagerIns(_userCompanyManagerVO);
		result += userDAO.userRoleIns(userRoleVO);
		result += userDAO.userEthicalAgreeIns(userKey);
		
		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _userCompanyVO.getLinkId());

		return result == 5 ? 1 : 0;

	}
	
	@Override
	public int userCompanyUpd(UserCompanyVO _userCompanyVO, FileTempVO _fileTempVO, FileVO _fileVO){

		int result = 0;

		UserCompanyVO userCompanySel = userDAO.userCompanySel(_userCompanyVO);
		
		if(userCompanySel!=null) {		
		
			if(_userCompanyVO.getCompanyType()!=null) {
				_userCompanyVO.setCompanyType(_userCompanyVO.getCompanyType().replace(",", "@_@"));
			}
	
			result += userDAO.userUpddateUpd(_userCompanyVO);
			
			result += userDAO.userCompanyUpd(_userCompanyVO);

			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, userCompanySel.getLinkId());

		}
			
		return result;
	}

}
