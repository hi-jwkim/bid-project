package dexcore.notification.service.impl;

import java.util.List;

import javax.annotation.Resource;

import dexcore.notification.vo.NotificationReadVO;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.notification.dao.NotificationDAO;
import dexcore.notification.service.NotificationService;
import dexcore.notification.vo.NotificationSearchVO;
import dexcore.notification.vo.NotificationVO;

@Service("notificationService")
public class NotificationServiceImpl extends EgovAbstractServiceImpl implements NotificationService{

	@Resource(name="notificationDAO")
	private NotificationDAO notificationDAO;
	
	@Override
	public List<NotificationSearchVO> notificationSearchLst(NotificationSearchVO _notificationSearchVO){
		return notificationDAO.notificationSearchLst(_notificationSearchVO);
	}
	
	@Override
	public List<NotificationVO> notificationReadNoneLst(NotificationVO _notificationVO){
		return notificationDAO.notificationReadNoneLst(_notificationVO);
	}
	
	@Override
	public NotificationVO notificationSel(NotificationVO _notificationVO){
		return notificationDAO.notificationSel(_notificationVO);
	}
	
	@Override
	public int notificationSearchCnt(NotificationSearchVO _notificationVO){
		return notificationDAO.notificationSearchCnt(_notificationVO);
	}

	@Override
	public int notificationReadNoneCnt(NotificationVO _notificationVO){
		return notificationDAO.notificationReadNoneCnt(_notificationVO);
	}

	@Override
	public int notificationIns(NotificationVO _notificationVO){
		return notificationDAO.notificationIns(_notificationVO);
	}

	@Override
	public int notificationReadIns(NotificationReadVO _notificationReadVO) {
		return notificationDAO.notificationReadIns(_notificationReadVO);
	}
	@Override
	public NotificationReadVO notificationReadSel(NotificationReadVO _notificationReadVO) {
		return notificationDAO.notificationReadSel(_notificationReadVO);
	}
	@Override
	public List<NotificationReadVO> notificationReadLst(NotificationReadVO _notificationReadVO) {
		return notificationDAO.notificationReadLst(_notificationReadVO);
	}

}
