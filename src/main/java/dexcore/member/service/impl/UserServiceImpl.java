package dexcore.member.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import javax.annotation.Resource;

import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.cmmn.vo.MailVO;
import dexcore.member.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.member.dao.UserDAO;
import dexcore.member.service.UserService;
import dexcore.notification.dao.NotificationDAO;
import dexcore.notification.vo.NotificationVO;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service("userService")
public class UserServiceImpl extends EgovAbstractServiceImpl implements UserService{

	@Resource(name="userDAO")
	private UserDAO userDAO;

	@Resource(name="notificationDAO")
	private NotificationDAO notificationDAO;

	@Autowired private MailService mailService;
	@Autowired private MailQueueService mailQueueService;

	@Override
	public UserVO userSel(UserVO _userVO){
		return userDAO.userSel(_userVO);
	}
	
	@Override
	public int userCnt(UserVO _userVO){
		return userDAO.userCnt(_userVO);
	}
	
	@Override
	public int userIns(UserVO _userVO){
		return userDAO.userIns(_userVO);
	}
	
	@Override
	public int userPasswdUpd(UserVO _userVO){
		return userDAO.userPasswdUpd(_userVO);
	}

	@Override
	public int userLoginNumberInitUpd(UserVO _userVO){
		return userDAO.userLoginFailedCntInitUpd(_userVO);
	}

	@Override
	public int userLoginFailedCntUpd(UserVO _userVO){
		return userDAO.userLoginFailedCntUpd(_userVO);
	}

	@Override
	public int userLoginFailedCntInitUpd(UserVO _userVO){
		return userDAO.userLoginFailedCntInitUpd(_userVO);
	}

	@Override
	public UserApprovalDenyVO userApprovalDenyReasonLatestSel(UserVO _userVO) {
		return userDAO.userApprovalDenyReasonLatestSel(_userVO);
	}

	@Override
	public List<UserApprovalDenyVO> userApprovalDenyReasonLst(UserVO _userVO) {
		return userDAO.userApprovalDenyReasonLst(_userVO);
	}

	@Override
	public UserApprovalRefVO userApprovalRefReasonLatestSel(UserVO _userVO) {
		return userDAO.userApprovalRefReasonLatestSel(_userVO);
	}

	@Override
	public List<UserApprovalRefVO> userApprovalRefReasonLst(UserVO _userVO) {
		return userDAO.userApprovalRefReasonLst(_userVO);
	}

	/**
	 * 협력업체 승인
	 *
	 * @param _userVO
	 * @param regUserKey
	 * @param regUserTel
	 * @return
	 * @throws Exception
	 */
	@Override
	public int userApprovalUpd(UserVO _userVO, String regUserKey, String regUserName, String regUserTel) throws Exception{
		
		int result = 0;

		NotificationVO notificationVO = new NotificationVO();
		UserCompanyVO userCompanyVO = new UserCompanyVO();
		userCompanyVO.setUserKey(_userVO.getUserKey());
		
		UserCompanyVO userCompanySel = userDAO.userCompanySel(userCompanyVO);

		result += userDAO.userApprovalUpd(_userVO);

		if(_userVO.getApproval().equals("06")) {
			/**
			 * 추천인 요청 일 경우
			 */
			notificationVO.setUserIdKey(String.valueOf(_userVO.getRefUno()));
			notificationVO.setFromUserIdKey(userCompanySel.getUserKey());
			notificationVO.setMessage(
					"[ "
							+ userCompanySel.getCompanyKor()
							+ " ] 업체가 협력업체 추천인 승인을 요청하였습니다."
							+ "<br><a href="
							+ "/member/user/company/application/sel.do?userKey="
							+ userCompanySel.getUserKey()
							+ "&mnId=e715c56f-df51-43a9-8be9-5d847d9648e5"
							+ ">바로가기</a>"
			);
			notificationDAO.notificationIns(notificationVO);

		}

		if(_userVO.getApproval().equals("02")) {
			if(_userVO.getRefReason() == null || _userVO.getRefReason().trim().isEmpty()){
				/**
				 * 일반요청 일 경우
				 */
				notificationVO.setMessage(
						"[ "
								+ userCompanySel.getCompanyKor()
								+ " ] 업체가 협력업체 승인을 요청하였습니다."
								+ "<br><a href="
								+ "/member/user/company/application/sel.do?userKey="
								+ userCompanySel.getUserKey()
								+ "&mnId=e715c56f-df51-43a9-8be9-5d847d9648e5"
								+ ">바로가기</a>"
				);
			}else{
				/**
				 * 최종요청 일 경우
				 */
				_userVO.setReguser(regUserKey);
				userDAO.userApprovalRefReasonIns(_userVO);
				notificationVO.setMessage(
						"[ "
								+ userCompanySel.getCompanyKor()
								+ " ] 업체가 협력업체 최종 승인을 요청하였습니다."
								+ "<br><a href="
								+ "/member/user/company/application/sel.do?userKey="
								+ userCompanySel.getUserKey()
								+ "&mnId=e715c56f-df51-43a9-8be9-5d847d9648e5"
								+ ">바로가기</a>"
				);
			}
			notificationVO.setUserIdKey("ADMIN");
			notificationVO.setFromUserIdKey(userCompanySel.getUserKey());
			notificationDAO.notificationIns(notificationVO);
		}

		if(_userVO.getApproval().equals("03")) {
			/**
			 * 승인 처리 일 경우
			 */
			_userVO.setApprovalUno(Integer.valueOf(regUserKey));
			_userVO.setApprovalName(regUserName);
			userDAO.userFinalApprovalUpd(_userVO);

			notificationVO.setUserIdKey(userCompanySel.getUserKey());
			notificationVO.setFromUserIdKey(_userVO.getUserKey());
			notificationVO.setMessage("(주)하이테크엔지니어링 전자입찰시스템의 협력업체로 등록되었습니다.");
			notificationDAO.notificationIns(notificationVO);
		}

		if(_userVO.getApproval().equals("07")) {

			/**
			 * 추천인 반려 일 경우
			 */
			notificationVO.setUserIdKey(userCompanySel.getUserKey());
			notificationVO.setFromUserIdKey(regUserKey);
			// 실제로 협력업체 승인 전에는 알림이 가지 않음. 형식상으로 등록
			notificationVO.setMessage("요청하신 협력업체 추천인 승인 요청이 반려되었습니다. <br>사유:" + _userVO.getDenyReason());
			notificationDAO.notificationIns(notificationVO);
			// 반려사유 삽입
			_userVO.setReguser(regUserKey);
			userDAO.userApprovalDenyReasonIns(_userVO);

			HashMap<String, String> fileInfo =
					mailService.makeCompanyDenyNotifyForm(MailVO.builder()
							.createUno(regUserKey)
							.createTel(regUserTel)
							.companyKor(userCompanySel.getCompanyKor())
							.companyEmail(userCompanySel.getEmail())
							.denyRsn(_userVO.getDenyReason())
							.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
						.group(group)
						.subject("[ HTE ] 업체 정보 보완 요청 안내")
						.senderId(regUserKey)
						.receiverId(userCompanySel.getUserKey())
						.receiverEmail(userCompanySel.getEmail())
						.receiverType("TO")
						.opt1("INFO-01-00")
						.refDirPath(fileInfo.get("dirPath"))
						.refFileName(fileInfo.get("fileName"))
						.build());
			}
		}

		if(_userVO.getApproval().equals("08")) {

			/**
			 * 최종 반려 일 경우
			 */
			notificationVO.setUserIdKey(userCompanySel.getUserKey());
			notificationVO.setFromUserIdKey(regUserKey);
			// 실제로 협력업체 승인 전에는 알림이 가지 않음. 형식상으로 등록
			notificationVO.setMessage("요청하신 협력업체 최종 승인 요청이 반려되었습니다. <br>사유:" + _userVO.getDenyReason());
			notificationDAO.notificationIns(notificationVO);
			// 반려사유 삽입
			_userVO.setReguser(regUserKey);
			userDAO.userApprovalDenyReasonIns(_userVO);

			HashMap<String, String> fileInfo =
					mailService.makeCompanyDenyNotifyForm(MailVO.builder()
							.createUno(regUserKey)
							.createTel(regUserTel)
							.companyKor(userCompanySel.getCompanyKor())
							.companyEmail(userCompanySel.getEmail())
							.denyRsn(_userVO.getDenyReason())
							.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
						.group(group)
						.subject("[ HTE ] 업체 정보 보완 요청 안내")
						.senderId(regUserKey)
						.receiverId(userCompanySel.getUserKey())
						.receiverEmail(userCompanySel.getEmail())
						.receiverType("TO")
						.opt1("INFO-01-00")
						.refDirPath(fileInfo.get("dirPath"))
						.refFileName(fileInfo.get("fileName"))
						.build());
			}
		}

		if(_userVO.getApproval().equals("04")) {

			/**
			 * 반려 일 경우
			 */
			notificationVO.setUserIdKey(userCompanySel.getUserKey());
			notificationVO.setFromUserIdKey(regUserKey);
			// 실제로 협력업체 승인 전에는 알림이 가지 않음. 형식상으로 등록
			notificationVO.setMessage("요청하신 협력업체 승인 요청이 반려되었습니다. <br>사유:" + _userVO.getDenyReason());
			notificationDAO.notificationIns(notificationVO);
			// 반려사유 삽입
			_userVO.setReguser(regUserKey);
			userDAO.userApprovalDenyReasonIns(_userVO);

			HashMap<String, String> fileInfo =
					mailService.makeCompanyDenyNotifyForm(MailVO.builder()
									.createUno(regUserKey)
									.createTel(regUserTel)
									.companyKor(userCompanySel.getCompanyKor())
									.companyEmail(userCompanySel.getEmail())
									.denyRsn(_userVO.getDenyReason())
									.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] 업체 정보 보완 요청 안내")
								.senderId(regUserKey)
								.receiverId(userCompanySel.getUserKey())
								.receiverEmail(userCompanySel.getEmail())
								.receiverType("TO")
								.opt1("INFO-01-00")
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}
		}

		if(_userVO.getApproval().equals("03")) {

			/**
			 * GUEST -> COMPANY 권한 변경
			 * 기존 GUEST 삭제 -> COMPANY 등록
			 */
			UserRoleVO userRoleVO = new UserRoleVO();
			userRoleVO.setRoleCd("GUEST");
			userRoleVO.setReguser(_userVO.getUserKey());
			userRoleVO.setUserKey(_userVO.getUserKey());
			userDAO.userRoleDel(userRoleVO);
			userRoleVO.setRoleCd("COMPANY");
			userDAO.userRoleIns(userRoleVO);

		}

		return result;
	}

	/**
	 * (협력업체) 승인 요청 취소
	 *
	 * @param _userVO
	 * @return
	 * @throws Exception
	 */
	@Override
	public int userApprovalCancelUpd(UserVO _userVO) throws Exception{
		int result = 0;
		
		UserVO userSel = this.userSel(_userVO);
		
		if(userSel!=null) {
			if(userSel.getApproval().equals("06")){
				// 추천인 승인 요청 취소	ㅈㅈㅈㅁ
				_userVO.setApproval("05");
				result += userDAO.userApprovalUpd(_userVO);
			}else if(userSel.getApproval().equals("02")) {
				// 승인 요청 취소
				if(_userVO.getRefUno() != null) {
					// 추천인이 있는 경우
					_userVO.setApproval("05");
					result += userDAO.userApprovalUpd(_userVO);
				}else{
					// 추천인이 없는 경우
					_userVO.setApproval("01");
					result += userDAO.userApprovalUpd(_userVO);
				}
			}			
		}
		
		return result;
	}

	@Override
	public List<String> userManagerMailLst(String userId) throws Exception {
		return userDAO.userManagerMailLst(userId);
	}

	@Override
	public String passwordMailCodeCheck(String userId) throws Exception{
		return userDAO.passwordMailCodeCheck(userId);
	}

	@Override
	@Transactional
	public void insertMailCerti(String userId, String code) {
		userDAO.insertMailCerti(userId, code);
	}

	@Override
	@Transactional
	public int updateUserPassword(String passwd, String userId) throws Exception {
		return userDAO.updateUserPassword(passwd, userId);
	}
}
