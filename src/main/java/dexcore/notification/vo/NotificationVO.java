package dexcore.notification.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

public class NotificationVO {

	private Integer notificationCnt	= null;
	private Integer notiId			= null;	// 알림 고유번호
	private String userIdKey		= null;	// 받는자 아이디
	private String fromUserIdKey	= null;
	private String message			= null;	// 메시지
	private String isRead			= null;	// 읽음 여부
	private Timestamp regdate		= null;	// 등록일

	private boolean isAdmin = false;
	private boolean isManager = false;

	public Integer getNotificationCnt() {
		return notificationCnt;
	}

	public void setNotificationCnt(Integer notificationCnt) {
		this.notificationCnt = notificationCnt;
	}

	public Integer getNotiId() {
		return notiId;
	}

	public void setNotiId(Integer notiId) {
		this.notiId = notiId;
	}

	public String getUserIdKey() {
		return userIdKey;
	}

	public void setUserIdKey(String userIdKey) {
		this.userIdKey = userIdKey;
	}

	public String getFromUserIdKey() {
		return fromUserIdKey;
	}

	public void setFromUserIdKey(String fromUserIdKey) {
		this.fromUserIdKey = fromUserIdKey;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getIsRead() {
		return isRead;
	}

	public void setIsRead(String isRead) {
		this.isRead = isRead;
	}

	public Timestamp getRegdate() {
		return regdate;
	}

	public void setRegdate(Timestamp regdate) {
		this.regdate = regdate;
	}

	public boolean getIsAdmin() {
		return isAdmin;
	}

	public void setIsAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}

	public boolean getIsManager() {
		return isManager;
	}

	public void setIsManager(boolean isManager) {
		this.isManager = isManager;
	}
}
