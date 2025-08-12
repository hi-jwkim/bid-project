package dexcore.common.store;

import java.util.Calendar;

import dexcore.common.config.properties.FileProp;

public class StorageUtil {
	
	/**
	 * 첨부파일 실제 저장 위치
	 */
	public static String saveRealPath(FileProp fileProp, String _uploadType) {

		Calendar cal = Calendar.getInstance();
		StringBuffer path = new StringBuffer(); 

		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH);
		
		/**
		 * uploadType : 01[첨부], 02[이미지], 03[공유]
		 */
		if(_uploadType.equals("01")) {
			path.append(fileProp.getAttachReal());
		}else if(_uploadType.equals("02")) {
			path.append(fileProp.getImagesReal());
		}else if(_uploadType.equals("03")) {
			path.append(fileProp.getShareReal());
		}else {
			path.append(fileProp.getEditorReal());
		}

		path.append(year);
		path.append("/");
		path.append(String.format("%02d", month+1));
		path.append("/");
		
		return path.toString();
	}
	

}
