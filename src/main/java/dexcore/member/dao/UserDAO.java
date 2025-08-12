package dexcore.member.dao;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dexcore.member.vo.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import dexcore.common.dao.DefualtAbstractMapper;

@Repository("userDAO")
public class UserDAO extends DefualtAbstractMapper{
	
	/*************************************
	 ** USER
	 *************************************/
	public List<UserVO> userLst(UserVO _vo1){
		return selectList("UserDAO.userLst", _vo1);
	}
	
	public UserVO userSel(UserVO _vo1){
		return selectOne("UserDAO.userSel", _vo1);
	}
	
	public int userCnt(UserVO _vo1){
		return selectOne("UserDAO.userCnt", _vo1);
	}

	public int userIns(UserVO _vo1) {
		return insert("UserDAO.userIns", _vo1);
	};
	
	public int userUpd(UserVO _vo1) {
		return update("UserDAO.userUpd", _vo1);
	};
	
	public int userUpddateUpd(UserVO _vo1) {
		return update("UserDAO.userUpddateUpd", _vo1);
	};
	
	public int userPasswdUpd(UserVO _vo1){
		return update("UserDAO.userPasswdUpd", _vo1);
	}
	
	public int userLoginFailedCntUpd(UserVO _vo1){
		return update("UserDAO.userLoginFailedCntUpd", _vo1);
	}
	
	public int userLoginFailedCntInitUpd(UserVO _vo1){
		return update("UserDAO.userLoginFailedCntInitUpd", _vo1);
	}

	
	public int userApprovalUpd(UserVO _vo1) {
		return update("UserDAO.userApprovalUpd", _vo1);
	};

	public int userFinalApprovalUpd(UserVO _vo1) {
		return update("UserDAO.userFinalApprovalUpd", _vo1);
	}

	public int userApprovalDenyReasonIns(UserVO _vo1) {
		return insert("UserDAO.userApprovalDenyReasonIns", _vo1);
	}

	public int userApprovalRefReasonIns(UserVO _vo1) {
		return insert("UserDAO.userApprovalRefReasonIns", _vo1);
	}

	public UserApprovalDenyVO userApprovalDenyReasonLatestSel(UserVO _vo1) {
		return selectOne("UserDAO.userApprovalDenyReasonLatestSel", _vo1);
	}

	public List<UserApprovalDenyVO> userApprovalDenyReasonLst(UserVO _vo1) {
		return selectList("UserDAO.userApprovalDenyReasonLst", _vo1);
	}

	public UserApprovalRefVO userApprovalRefReasonLatestSel(UserVO _vo1) {
		return selectOne("UserDAO.userApprovalRefReasonLatestSel", _vo1);
	}

	public List<UserApprovalRefVO> userApprovalRefReasonLst(UserVO _vo1) {
		return selectList("UserDAO.userApprovalRefReasonLst", _vo1);
	}

	/*************************************
	 ** USER  USER COMPANY 
	 *************************************/
	public List<UserCompanySearchVO> userCompanySearchLst(UserCompanySearchVO _vo1){
		return selectList("UserDAO.userCompanySearchLst", _vo1);
	}
	
	public int userCompanySearchCnt(UserCompanySearchVO _vo1){
		return selectOne("UserDAO.userCompanySearchCnt", _vo1);
	}


	/*************************************
	 ** USER COMPANY 
	 *************************************/
	public List<UserCompanyVO> userCompanyLst(UserCompanyVO _vo1){
		return selectList("UserDAO.userCompanyLst", _vo1);
	}
	
	public UserCompanyVO userCompanySel(UserCompanyVO _vo1){
		return selectOne("UserDAO.userCompanySel", _vo1);
	}

	public UserCompanyVO userCompanyCnoSel(UserCompanyVO _vo1){
		return selectOne("UserDAO.userCompanyCnoSel", _vo1);
	}

	public UserCompanyVO userCompanyEmailSel(String email) {
		return selectOne("UserDAO.userCompanyEmailSel", email);
	}

	public int userCompanyIns(UserCompanyVO _vo1) {
		return insert("UserDAO.userCompanyIns", _vo1);
	}

	public int userCompanyUpd(UserCompanyVO _vo1) {
		return update("UserDAO.userCompanyUpd", _vo1);
	}

	public int userCompanyCnoUpd(UserCompanyVO _vo1) {
		return update("UserDAO.userCompanyCnoUpd", _vo1);
	}

	/*************************************
	 ** USER_ROLE 
	 *************************************/
	public List<UserRoleVO> userRoleLst(UserRoleVO _vo1){
		return selectList("UserDAO.userRoleLst", _vo1);
	}

	public UserRoleVO userRoleSel(UserRoleVO _vo1){
		return selectOne("UserDAO.userRoleSel", _vo1);
	}

	public int userRoleIns(UserRoleVO _vo1) {
		return insert("UserDAO.userRoleIns", _vo1);
	}

	public int userRoleDel(UserRoleVO _vo1) {
		return delete("UserDAO.userRoleDel", _vo1);
	}

	public int userRoleCdDel(UserRoleVO _vo1) {
		return delete("UserDAO.userRoleCdDel", _vo1);
	}

	/*************************************
	 ** USER_LOGIN_HISTORY
	 *************************************/
	public List<UserLoginHistoryVO> userLoginHistorySearchLst(UserLoginHistoryVO _vo1){
		return selectList("UserDAO.userLoginHistorySearchLst", _vo1);
	}
	
	public int userLoginHistorySearchCnt(UserLoginHistoryVO _vo1){
		return selectOne("UserDAO.userLoginHistorySearchCnt", _vo1);
	}

	public int userLoginHistoryIns(UserLoginHistoryVO _vo1) {
		return insert("UserDAO.userLoginHistoryIns", _vo1);
	}

	
	
	/*************************************
	 ** USER_COMPANY_MANAGER
	 *************************************/
	public List<UserCompanyManagerVO> userCompanyManagerLst(UserCompanyManagerVO _vo1){
		return selectList("UserDAO.userCompanyManagerLst", _vo1);
	}

	public UserCompanyManagerVO userCompanyManagerSel(UserCompanyManagerVO _vo1){
		return selectOne("UserDAO.userCompanyManagerSel", _vo1);
	}

	public UserCompanyManagerVO userCompanyManagerEmailSel(String email) {
		return selectOne("UserDAO.userCompanyManagerEmailSel", email);
	}

	public int userCompanyManagerSalesGubunCnt(UserCompanyManagerVO _vo1){
		return selectOne("UserDAO.userCompanyManagerSalesGubunCnt", _vo1);
	}

	public int userCompanyManagerIns(UserCompanyManagerVO _vo1) {
		return insert("UserDAO.userCompanyManagerIns", _vo1);
	}

	public int userCompanyManagerUpd(UserCompanyManagerVO _vo1) {
		return update("UserDAO.userCompanyManagerUpd", _vo1);
	}

	public int userCompanyManagerDel(UserCompanyManagerVO _vo1) {
		return update("UserDAO.userCompanyManagerDel", _vo1);
	}

	
	
	/*************************************
	 ** USER COMPANY SERVICE
	 *************************************/
	public List<UserCompanyServiceVO> userCompanyServiceLst(UserCompanyServiceVO _vo1){
		return selectList("UserDAO.userCompanyServiceLst", _vo1);
	}
	
	public UserCompanyServiceVO userCompanyServiceSel(UserCompanyServiceVO _vo1){
		return selectOne("UserDAO.userCompanyServiceSel", _vo1);
	}

	public int userCompanyServiceIns(UserCompanyServiceVO _vo1){
		return insert("UserDAO.userCompanyServiceIns", _vo1);
	}
	
	public int userCompanyServiceUpd(UserCompanyServiceVO _vo1){
		return update("UserDAO.userCompanyServiceUpd", _vo1);
	}
	
	public int userCompanyServiceDel(UserCompanyServiceVO _vo1){
		return update("UserDAO.userCompanyServiceDel", _vo1);
	}
	
	/*************************************
	 ** USER_COMPANY_FACILITIES
	 *************************************/
	public List<UserCompanyFacilitiesVO> userCompanyFacilitiesLst(UserCompanyFacilitiesVO _vo1){
		return selectList("UserDAO.userCompanyFacilitiesLst", _vo1);
	}
	
	public UserCompanyFacilitiesVO userCompanyFacilitiesSel(UserCompanyFacilitiesVO _vo1){
		return selectOne("UserDAO.userCompanyFacilitiesSel", _vo1);
	}

	public int userCompanyFacilitiesIns(UserCompanyFacilitiesVO _vo1){
		return insert("UserDAO.userCompanyFacilitiesIns", _vo1);
	}
	
	public int userCompanyFacilitiesUpd(UserCompanyFacilitiesVO _vo1){
		return update("UserDAO.userCompanyFacilitiesUpd", _vo1);
	}
	
	public int userCompanyFacilitiesDel(UserCompanyFacilitiesVO _vo1){
		return update("UserDAO.userCompanyFacilitiesDel", _vo1);
	}

	/*************************************
	 ** USER_COMPANY_CONSTURCT
	 *************************************/
	public List<UserCompanyConstructVO> userCompanyConstructLst(UserCompanyConstructVO _vo1){
		return selectList("UserDAO.userCompanyConstructLst", _vo1);
	}
	
	public UserCompanyConstructVO userCompanyConstructSel(UserCompanyConstructVO _vo1){
		return selectOne("UserDAO.userCompanyConstructSel", _vo1);
	}

	public int userCompanyConstructIns(UserCompanyConstructVO _vo1){
		return insert("UserDAO.userCompanyConstructIns", _vo1);
	}
	
	public int userCompanyConstructUpd(UserCompanyConstructVO _vo1){
		return update("UserDAO.userCompanyConstructUpd", _vo1);
	}
	
	public int userCompanyConstructDel(UserCompanyConstructVO _vo1){
		return update("UserDAO.userCompanyConstructDel", _vo1);
	}
	
	/*************************************
	 ** USER COMPANY CREDIT RATING
	 *************************************/
	public List<UserCompanyCreditRatingVO> userCompanyCreditRatingLst(UserCompanyCreditRatingVO _vo1){
		return selectList("UserDAO.userCompanyCreditRatingLst", _vo1);
	}
	
	public UserCompanyCreditRatingVO userCompanyCreditRatingSel(UserCompanyCreditRatingVO _vo1){
		return selectOne("UserDAO.userCompanyCreditRatingSel", _vo1);
	}

	public int userCompanyCreditYearCnt(UserCompanyCreditRatingVO _vo1){
		return selectOne("UserDAO.userCompanyCreditYearCnt", _vo1);
	}

	public int userCompanyCreditRatingIns(UserCompanyCreditRatingVO _vo1) {
		return insert("UserDAO.userCompanyCreditRatingIns", _vo1);
	}

	public int userCompanyCreditRatingUpd(UserCompanyCreditRatingVO _vo1) {
		return update("UserDAO.userCompanyCreditRatingUpd", _vo1);
	}

	public int userCompanyCreditRatingDel(UserCompanyCreditRatingVO _vo1) {
		return update("UserDAO.userCompanyCreditRatingDel", _vo1);
	}

	
	
	
	
	
	/*************************************
	 ** USER COMPANY LICENSE
	 *************************************/
	public List<UserCompanyLicenseVO> userCompanyLicenseLst(UserCompanyLicenseVO _vo1){
		return selectList("UserDAO.userCompanyLicenseLst", _vo1);
	}
	
	public UserCompanyLicenseVO userCompanyLicenseSel(UserCompanyLicenseVO _vo1){
		return selectOne("UserDAO.userCompanyLicenseSel", _vo1);
	}

	public int userCompanyLicenseIns(UserCompanyLicenseVO _vo1) {
		return insert("UserDAO.userCompanyLicenseIns", _vo1);
	}

	public int userCompanyLicenseUpd(UserCompanyLicenseVO _vo1) {
		return update("UserDAO.userCompanyLicenseUpd", _vo1);
	}

	public int userCompanyLicenseDel(UserCompanyLicenseVO _vo1) {
		return update("UserDAO.userCompanyLicenseDel", _vo1);
	}


	
	
	
	
	
	/*************************************
	 ** USER COMPANY CERTIFIED
	 *************************************/
	public List<UserCompanyCertifiedVO> userCompanyCertifiedLst(UserCompanyCertifiedVO _vo1){
		return selectList("UserDAO.userCompanyCertifiedLst", _vo1);
	}
	
	public UserCompanyCertifiedVO userCompanyCertifiedSel(UserCompanyCertifiedVO _vo1){
		return selectOne("UserDAO.userCompanyCertifiedSel", _vo1);
	}

	public int userCompanyCertifiedIns(UserCompanyCertifiedVO _vo1) {
		return insert("UserDAO.userCompanyCertifiedIns", _vo1);
	}

	public int userCompanyCertifiedUpd(UserCompanyCertifiedVO _vo1) {
		return update("UserDAO.userCompanyCertifiedUpd", _vo1);
	}

	public int userCompanyCertifiedDel(UserCompanyCertifiedVO _vo1) {
		return update("UserDAO.userCompanyCertifiedDel", _vo1);
	}
	
		
	
	/*************************************
	 ** USER AUTH
	 *************************************/
	public List<UserAuthVO> userAuthSearchLst(UserAuthVO _vo1){
		return selectList("UserDAO.userAuthSearchLst", _vo1);
	}

	public UserAuthVO userAuthSel(UserAuthVO _vo1){
		return selectOne("UserDAO.userAuthSel", _vo1);
	}

	public UserAuthVO userAuthEmailSel(String email) {
		return selectOne("UserDAO.userAuthEmailSel", email);
	}

	public UserAuthVO userAuthUnoSel(UserAuthVO _vo1){
		return selectOne("UserDAO.userAuthUnoSel", _vo1);
	}

	public int userAuthCnt(UserAuthVO _vo1){
		return selectOne("UserDAO.userAuthCnt", _vo1);
	}

	// 윤리경영 실천 서약서 조회
	public String userEthicalOath(){
		return selectOne("UserDAO.userEthicalOath");
	}

	// 윤리경영 실천 서약서 동의 체크
	public int userEthicalOathChk(String userKey) {
		return selectOne("UserDAO.userEthicalOathChk", userKey);
	}

	// 윤리경영 실천 서약서 동의 히스토리 저장
	public int userEthicalAgreeIns(String userKey) {
		return insert("UserDAO.userEthicalAgreeIns", userKey);
	}

	// 개인정보 방침 조회
	public String userPrivacyPolicy(){
		return selectOne("UserDAO.userPrivacyPolicy");
	}

	// 개인정보 방침 동의 체크
	public int userPrivacyPolicyChk(String userKey) {
		return selectOne("UserDAO.userPrivacyPolicyChk", userKey);
	}

	// 개인정보 방침 동의 히스토리 저장
	public int userPrivacyAgreeIns(String userKey) {
		return insert("UserDAO.userPrivacyAgreeIns", userKey);
	}
	
	/*************************************
	 ** LEGACY COMP
	 *************************************/
	public LegacyCompVO legacyCompSel(LegacyCompVO _vo1){
		return selectOne("UserDAO.legacyCompSel", _vo1);
	}

	/*************************************
	 ** SEQ_EBID_COMP
	 *************************************/
	public int seqEbidComp(){
		return selectOne("UserDAO.seqEbidComp");
	}


	/**************************************
	 * 협력업체 비밀번호 찾기 및 변경
	 *************************************/
	public List<String> userManagerMailLst(@Param("userId") String userID){
		return selectList("UserDAO.userManagerMailLst", userID);
	}

	public String passwordMailCodeCheck(@Param("userId") String userId) {
		return selectOne("UserDAO.passwordMailCodeCheck", userId);
	}

	public int insertMailCerti(String userId, String code) {
		Map<String, Object> param = new HashMap<>();
		param.put("userId", userId);
		param.put("certiCode", code);

		return insert("UserDAO.insertMailCerti", param);
	}

	public int updateUserPassword(String passwd, String userId) {
		Map<String, Object> param = new HashMap<>();
		param.put("userId", userId);
		param.put("passwd", passwd);

		return update("UserDAO.updateUserPassword", param);
	}
}