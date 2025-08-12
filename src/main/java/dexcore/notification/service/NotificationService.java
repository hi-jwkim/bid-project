package dexcore.notification.service;

import java.util.List;

import dexcore.notification.vo.NotificationReadVO;
import dexcore.notification.vo.NotificationSearchVO;
import dexcore.notification.vo.NotificationVO;

public interface NotificationService {

	List<NotificationSearchVO> notificationSearchLst(NotificationSearchVO _vo1);

	List<NotificationVO> notificationReadNoneLst(NotificationVO _vo1);

	NotificationVO notificationSel(NotificationVO _vo1);

	int notificationSearchCnt(NotificationSearchVO _vo1);

	int notificationReadNoneCnt(NotificationVO _vo1);

	int notificationIns(NotificationVO _vo1);

    int notificationReadIns(NotificationReadVO _notificationReadVO);

	NotificationReadVO notificationReadSel(NotificationReadVO _notificationReadVO);

	List<NotificationReadVO> notificationReadLst(NotificationReadVO _notificationReadVO);
}