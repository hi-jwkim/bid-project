package dexcore.common.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import org.apache.commons.io.FileUtils;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;

public class FileUtil {

	/**
	 * 파일 내용 읽는 메서드
	 * @param _file
	 * @return
	 */
	public static String getFileRead(File _file) {
		
        StringBuffer htmlBody = new StringBuffer();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(_file), "EUC-KR"))) {
            String line;
            while ((line = reader.readLine()) != null) {
            	htmlBody.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		
		return htmlBody.toString();
	}

	public static String readFileString(File _file) {
		StringBuffer htmlBody = new StringBuffer();
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(
				new FileInputStream(_file), "UTF-8"))) {
			String line;
			while ((line = reader.readLine()) != null) {
				htmlBody.append(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		return htmlBody.toString();
	}

	
	/**
	 * 파일 등록
	 * @param _fileProp
	 * @param _fileDAO
	 * @param _fileTempVO
	 * @param _fileVO
	 * @param _linkId
	 */
	public static void cmmnFileIns(FileProp _fileProp, FileDAO _fileDAO, FileTempVO _fileTempVO, FileVO _fileVO, String _linkId) {

		FileVO fileVO	= null;

		/*
		 * 첨부파일 삭제
		 */
		if(_fileVO.getArrDelFileSn()!=null && _fileVO.getArrDelFileSn().length > 0) {
			for(int i=0;i<_fileVO.getArrDelFileSn().length;i++) {

				fileVO = new FileVO();
				fileVO.setLinkId(_linkId);
				fileVO.setFileSn(_fileVO.getArrDelFileSn()[i]);
				
				fileVO = _fileDAO.fileSel(fileVO);
				if(fileVO!=null) {
					int del = _fileDAO.fileDel(fileVO);
					if(del > 0){
						FileUtil.delFile(fileVO.getPfile(), _fileProp.getDocumentRootAttach().concat(fileVO.getFileRealPath()));
					}
				}
				
			}
		}

		cmmnFileIns(_fileProp, _fileDAO, _fileTempVO, _linkId);
	}
	

	/**
	 * 첨부 파일 삭제
	 * @param _fileProp
	 * @param _fileDAO
	 * @param _fileVO
	 * @return
	 */
	public static int cmmnFileDel(FileProp _fileProp, FileDAO _fileDAO, FileVO _fileVO) {

		int result = 0;

		FileVO fileSel = _fileDAO.fileSel(_fileVO);
		
		if(fileSel!=null) {
			result = _fileDAO.fileDel(fileSel);
			if(result > 0){
				FileUtil.delFile(fileSel.getPfile(), _fileProp.getDocumentRootAttach().concat(fileSel.getFileRealPath()));
			}
		}
		
		return result;
	}
	
	
	/**
	 * 첨부파일 등록
	 * @param _fileDAO
	 * @param _fileTempVO
	 * @param _linkId
	 */
	public static void cmmnFileIns(FileProp _fileProp, FileDAO _fileDAO, FileTempVO _fileTempVO, String _linkId) {
		
		if(_fileTempVO.getArrFileSn()!=null && _fileTempVO.getArrFileSn().length > 0) {

			/**
			 * 파일 정보가 있을 경우
			 */
			boolean fileCheck		= false;
			String tempPath			= "";
			String realPath			= "";
			FileVO fileVO			= new FileVO(_linkId);
			FileTempVO fileTempVO	= null;
			List<FileVO> fileLst	= null;
			
			if(_fileTempVO.getArrTempFileSn()!=null && _fileTempVO.getArrTempFileSn().length > 0) {
				/**
				 * arrTempFileSn : 기존 등록된 첨부 파일
				 * 파일 정보가 한개라도 있을 경우 파일 목록 조회
				 */
				fileLst = _fileDAO.fileLst(fileVO);
			}
		

			for(int i=0;i<_fileTempVO.getArrFileSn().length;i++) {

				/**
				 * DB 저장되어 있는 파일 목록과 현재 파일 정보있는지 확인
				 * 파일이 존재할 경우, Update
				 * 파일이 존재하지 않을 경우, Insert 
				 */

				if(fileLst!=null) {
					for(int j=0;j<fileLst.size();j++) {
						fileVO = fileLst.get(j);
						if(fileVO.getFileSn().equals(_fileTempVO.getArrTempFileSn()[i])) {
							fileCheck = true;
						}
					}
				}
				
				if(fileCheck) {
					// update, 파일 정보를 수정할 경우
				}else {
					// isnert, 새롭게 등록하는 파일 정보

					fileTempVO = new FileTempVO(_fileTempVO.getArrFileSn()[i]);
					FileTempVO fileTempSel = _fileDAO.fileTempSel(fileTempVO);
					if(fileTempSel!=null) {
						
						fileVO = new FileVO();
						fileVO.setLinkId(_linkId);
						fileVO.setFileSn(fileTempSel.getFileSn());
						fileVO.setGubun(fileTempSel.getGubun());
						fileVO.setFileExt(fileTempSel.getFileExt());
						
						/**
						 * 메인 이미지 일 경우
						 */
						if(fileTempSel.getGubun().equals("99")) {
							if(_fileTempVO.getArrTitle() != null) {
								if(_fileTempVO.getArrTitle().length == 0) {
									fileVO.setFileTitle("");
								}else {
									fileVO.setFileTitle(_fileTempVO.getArrTitle()[i]);
								}
							}
							if(_fileTempVO.getArrNote() != null) {
								if(_fileTempVO.getArrNote().length == 0) {
									fileVO.setFileNote("");
								}else {
									fileVO.setFileNote(_fileTempVO.getArrNote()[i]);
								}
							}
						}else {
							fileVO.setFileTitle(fileTempSel.getFileTitle());
							fileVO.setFileNote(fileTempSel.getFileNote());
						}
						
						fileVO.setPfile(fileTempSel.getPfile());
						fileVO.setLfile(fileTempSel.getLfile());
						fileVO.setFileSize(fileTempSel.getFileSize());
						fileVO.setFileRootPath(fileTempSel.getFileRootPath());
						fileVO.setFileTempPath(fileTempSel.getFileTempPath());
						fileVO.setFileRealPath(fileTempSel.getFileRealPath());
						fileVO.setInflowType(fileTempSel.getInflowType());
						fileVO.setUploadType(fileTempSel.getUploadType());
						
						if(fileTempSel.getReguser()==null) {
							fileVO.setUpduser(_fileTempVO.getReguser());
							fileVO.setReguser(_fileTempVO.getReguser());
						}else {
							fileVO.setUpduser(fileTempSel.getReguser());
							fileVO.setReguser(fileTempSel.getReguser());
						}
						
						_fileDAO.fileIns(fileVO);
						
						if(fileTempSel.getUploadType().equals("01")) {
							// 첨부 파일
							tempPath = _fileProp.getDocumentRootAttach().concat(fileVO.getFileTempPath());
							realPath = _fileProp.getDocumentRootAttach().concat(fileVO.getFileRealPath());
						}else if(fileTempSel.getUploadType().equals("02")) {
							// 이미지 파일
							tempPath = _fileProp.getDocumentRootImages().concat(fileVO.getFileTempPath());
							realPath = _fileProp.getDocumentRootImages().concat(fileVO.getFileRealPath());
						}else if(fileTempSel.getUploadType().equals("03")) {
							// 공유 파일
							tempPath = _fileProp.getDocumentRootShare().concat(fileVO.getFileTempPath());
							realPath = _fileProp.getDocumentRootShare().concat(fileVO.getFileRealPath());
						}
						
						// 물리적 파일 위치 이동
						FileUtil.moveFile(fileVO.getPfile(), tempPath, realPath);
					
					}					

				}
				
				fileCheck = false;
				
			}
			
		}
		
	}
	
	/**
	 * 파일 이동
	 * @param _file
	 * @param _tempPath
	 * @param _realPath
	 */
	public static void moveFile(String _file, String _tempPath, String _realPath) {
		File tempFile = new File(_tempPath, _file);
		File realFile = new File(_realPath, _file);
		if(tempFile.exists()) {
			try {
				FileUtils.copyFile(tempFile, realFile);
				tempFile.delete();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	

	/**
	 * 파일 삭제
	 * @param _file
	 * @param _realPath
	 */
	public static void delFile(String _file, String _realPath) {
		File realFile = new File(_realPath, _file);
		if(realFile.exists()) {
			FileUtils.deleteQuietly(realFile);
		}
	}

	/**
	 * 사이즈를 바이트 단위를 표기 
	 * @param _bytes
	 * @return
	 */
	public static String readableByteCount(long _bytes) {

	    final int UNIT = 1024;
	    final String[] UNITS = {"B", "KB", "MB", "GB", "TB", "PB", "EB"};
	    final double LOG_UNIT = Math.log(UNIT);
		
	    if (_bytes < UNIT) {
	    	return _bytes + " " + UNITS[0];
	    }
	    
	    int exp = (int) (Math.log(_bytes) / LOG_UNIT);
	    
	    return String.format("%.0f %s", _bytes / Math.pow(UNIT, exp), UNITS[exp]);
	}
	
	/**
	 * 바이트 단위의 크기를 가독성 있게 표시
	 * @param bytes
	 * @return
	 */
	public static String humanReadableByteCount(long bytes) {
	    int unit = 1024;
	    if (bytes < unit) return bytes + " Byte";
	    int exp = (int) (Math.log(bytes) / Math.log(unit));
	    char pre = "KMGTPE".charAt(exp-1);
	    return String.format("%.1f %sB", bytes / Math.pow(unit, exp), pre);
	}
	
}