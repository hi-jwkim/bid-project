package dexcore.notification.web;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Optional;

import com.google.gson.Gson;
import dexcore.notification.vo.NotificationReadVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dexcore.common.security.SecurityUser;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.vo.PagingInfo;
import dexcore.notification.service.NotificationService;
import dexcore.notification.vo.NotificationSearchVO;
import dexcore.notification.vo.NotificationVO;

@Controller
@Slf4j
public class NotificationController {

	@Autowired
	private NotificationService notificationService;


	/**
	 * 알림 조회
	 * @param _notificationSearchVO
	 * @param _model
	 * @param _securityUser
	 * @return
	 */
	@GetMapping("/notification/lst.do")
	public String notificationLst(NotificationSearchVO _notificationSearchVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {

		try {
			var arrUserRole = _securityUser.getUserInfoVO().getArrUserRole();
			boolean isSuperAdmin = Arrays.stream(arrUserRole).anyMatch("SUPERADMIN"::equals);
			boolean isAdmin = Arrays.stream(arrUserRole).anyMatch("ADMIN"::equals);
			boolean isManager = Arrays.stream(arrUserRole).anyMatch("MANAGER"::equals);

			_notificationSearchVO.setIsAdmin(isSuperAdmin || isAdmin);
			_notificationSearchVO.setIsManager(isManager);
			_notificationSearchVO.setUserIdKey(_securityUser.getUserInfoVO().getUserKey());

			PagingInfo pagingInfo = new PagingInfo(_notificationSearchVO);
			pagingInfo.setTotalRecord(notificationService.notificationSearchCnt(_notificationSearchVO));
			pagingInfo.setDataList(notificationService.notificationSearchLst(_notificationSearchVO));
			pagingInfo.setAction("/notification/lst.do");

			_model.addAttribute("pagingInfo",	pagingInfo);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "notification.lst";
	}

	/************************************************************
	 ************************************************************
	 ** REST API
	 ************************************************************
	 ************************************************************/
	@RestController
	public class RestNotificationController {

		/**
		 * 알림 조회
		 * @param _notificationVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/notification/lst.do")
		public HashMap<String, Object> notificationLstAJAX(NotificationVO _notificationVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			var arrUserRole = _securityUser.getUserInfoVO().getArrUserRole();
			boolean isSuperAdmin = Arrays.stream(arrUserRole).anyMatch("SUPERADMIN"::equals);
			boolean isAdmin = Arrays.stream(arrUserRole).anyMatch("ADMIN"::equals);
			boolean isManager = Arrays.stream(arrUserRole).anyMatch("MANAGER"::equals);

			_notificationVO.setIsAdmin(isSuperAdmin || isAdmin);
			_notificationVO.setIsManager(isManager);
			_notificationVO.setUserIdKey(_securityUser.getUserInfoVO().getUserKey());
			HashMap<String, Object> dataMap = new HashMap<>();
			
			int notificationCnt = notificationService.notificationReadNoneCnt(_notificationVO);

			if(notificationCnt > 0) {
				dataMap.put("notificationLst", notificationService.notificationReadNoneLst(_notificationVO));
			}
			dataMap.put("notificationCnt", notificationCnt);
		
			return ValidatorUtil.resultSuccess(1, dataMap);
		}

		/**
		 * 알림 상세
		 * @param _notificationVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/notification/sel.do")
		public NotificationVO notificationSelAJAX(NotificationVO _notificationVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			var arrUserRole = _securityUser.getUserInfoVO().getArrUserRole();
			boolean isSuperAdmin = Arrays.stream(arrUserRole).anyMatch("SUPERADMIN"::equals);
			boolean isAdmin = Arrays.stream(arrUserRole).anyMatch("ADMIN"::equals);
			boolean isManager = Arrays.stream(arrUserRole).anyMatch("MANAGER"::equals);

			_notificationVO.setIsAdmin(isSuperAdmin || isAdmin);
			_notificationVO.setIsManager(isManager);
			_notificationVO.setUserIdKey(_securityUser.getUserInfoVO().getUserKey());
			NotificationVO notificationSel = notificationService.notificationSel(_notificationVO);

			NotificationReadVO readSearchParam = NotificationReadVO.builder()
					.notiId(notificationSel.getNotiId())
					.readUserKey(_securityUser.getUserInfoVO().getUserKey())
					.build();

			NotificationReadVO notificationReadSel = notificationService.notificationReadSel(readSearchParam);

			if(notificationReadSel == null) {
				notificationService.notificationReadIns(readSearchParam);
			}

			int notificationCnt = notificationService.notificationReadNoneCnt(_notificationVO); // 전체개수 - 읽은 수
			notificationSel.setNotificationCnt(notificationCnt);

			return notificationSel;
		}

	}
}