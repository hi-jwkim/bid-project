package dexcore.notification.dao;


import java.util.List;

import dexcore.notification.vo.NotificationReadVO;
import org.springframework.stereotype.Repository;

import dexcore.common.dao.DefualtAbstractMapper;
import dexcore.notification.vo.NotificationSearchVO;
import dexcore.notification.vo.NotificationVO;

@Repository("notificationDAO")
public class NotificationDAO extends DefualtAbstractMapper{
	
	/*************************************
	 ** NOTIFICATION
	 *************************************/
	public List<NotificationSearchVO> notificationSearchLst(NotificationSearchVO _vo1){
		return selectList("NotificationDAO.notificationSearchLst", _vo1);
	}

	public List<NotificationVO> notificationReadNoneLst(NotificationVO _vo1){
		return selectList("NotificationDAO.notificationReadNoneLst", _vo1);
	}

	public NotificationVO notificationSel(NotificationVO _vo1){
		return selectOne("NotificationDAO.notificationSel", _vo1);
	}

	public int notificationSearchCnt(NotificationSearchVO _vo1){
		return selectOne("NotificationDAO.notificationSearchCnt", _vo1);
	}

	public int notificationReadNoneCnt(NotificationVO _vo1){
		return selectOne("NotificationDAO.notificationReadNoneCnt", _vo1);
	}

	public int notificationIns(NotificationVO _vo1){
		return update("NotificationDAO.notificationIns", _vo1);
	}

	public int notificationReadIns(NotificationReadVO _vo1) {
		return insert("NotificationDAO.notificationReadIns", _vo1);
	}
	public NotificationReadVO notificationReadSel(NotificationReadVO _vo1) {
		return selectOne("NotificationDAO.notificationReadSel", _vo1);
	}
	public List<NotificationReadVO> notificationReadLst(NotificationReadVO _vo1) {
		return selectList("NotificationDAO.notificationReadLst", _vo1);
	}
}