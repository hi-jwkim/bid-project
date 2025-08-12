package dexcore.cmmn.web;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ModelAndViewDefiningException;

import dexcore.cmmn.service.FileService;
import dexcore.cmmn.service.FileTempService;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.security.SecurityUser;
import dexcore.common.store.StorageService;
import dexcore.common.store.StorageUtil;

@Controller
public class FileController {

	@Autowired
	private FileProp fileProp;

	@Autowired
	private FileService fileService;

	@Autowired
	private FileTempService fileTempService;

	@Autowired
    private StorageService storageService;

	
	/**
	 * 파일 다운로드
	 * @param _req
	 * @param _fileVO
	 * @return
	 * @throws UnsupportedEncodingException
	 * @throws ModelAndViewDefiningException 
	 */
	@GetMapping("/cmmn/file/download.do")
	public ResponseEntity<Resource> download(HttpServletRequest _req, FileVO _fileVO) throws UnsupportedEncodingException, ModelAndViewDefiningException {

        String contentType = null;
		Resource resource = null;
		FileVO fileSel = fileService.fileSel(_fileVO);
		if(fileSel!=null) {
			
			
			if(fileSel.getUploadType().equals("03")) {
				/**
				 * 공유 파일 일 경우
				 */
				if(StringUtils.defaultString(fileSel.getDownloadYn()).equals("Y")) {
					/**
					 * 다운로드 가능 할 경우
					 */
			        resource = storageService.loadAsResource(fileSel.getFileRootPath().concat(fileSel.getFileRealPath()), fileSel.getPfile());
				}else {
					/**
					 * 다운로드 가능하지 않을 경우
					 */
					ModelAndView modelAndView = new ModelAndView("redirect:/sign/denied.do");
					throw new ModelAndViewDefiningException(modelAndView);
				}
			}else {
				/**
				 * 공유 파일이 아닐 경우
				 */
				if(fileSel.getDownloadYn().equals("Y")) {
					resource = storageService.loadAsResource(fileSel.getFileRootPath().concat(fileSel.getFileRealPath()), fileSel.getPfile());
				}else {
					/**
					 * 다운로드 가능하지 않을 경우
					 */
					ModelAndView modelAndView = new ModelAndView("redirect:/sign/denied.do");
					throw new ModelAndViewDefiningException(modelAndView);
					
				}
			}

			fileService.fileDownloadIncreaseUpd(_fileVO);
			
	        try {
	            contentType = _req.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
	            
	            if(contentType == null) {
	            	contentType = "application/octet-stream";
	            }

	        } catch (IOException ex) {
	        }

		}else {
			
			/**
			 * 파일 정보가 없을 경우
			 */
			
		}
		
		String userFile = fileSel.getLfile();

		try {
			userFile = new String(userFile.getBytes("UTF-8"),"ISO-8859-1");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLDecoder.decode(URLEncoder.encode(fileSel.getLfile(), "ksc5601"), "8859_1") + "\"").body(resource);
		
    }
	
	/************************************************************
	** REST API
	*************************************************************/
	@RestController
	public class RestFileController {
		
		/**
		 * 파일 업로드, [temp 저장]
		 * @param _req
		 * @param _fileTempVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/file/upload.do")
		public List<FileTempVO> fileUploadAJAX(MultipartHttpServletRequest _req, FileTempVO _fileTempVO, @AuthenticationPrincipal SecurityUser _securityUser) {

			/**
			 * 웹서버에 위치에 저장 필요
			 */
			String tempPath	= "";
			String realPath = "";
			String rootPath	= "";
			
			/**
			 * uploadType : 01[첨부], 02[이미지], 03[공유]
			 */
			if(_fileTempVO.getUploadType().equals("01")) {
				tempPath = fileProp.getAttachTemp();
				rootPath = fileProp.getDocumentRootAttach();
			}else if(_fileTempVO.getUploadType().equals("02")) {
				tempPath = fileProp.getImagesTemp();
				rootPath = fileProp.getDocumentRootImages();
			}else if(_fileTempVO.getUploadType().equals("03")) {
				tempPath = fileProp.getShareTemp();
				rootPath = fileProp.getDocumentRootShare();
			}
			
			realPath = StorageUtil.saveRealPath(fileProp, _fileTempVO.getUploadType());
			
			List<FileTempVO> fileTempList = storageService.store(_req, rootPath, tempPath, realPath);
			
			if(fileTempList!=null) {
				if(fileTempList.size()>0) {
					FileTempVO fileTempVO = null;
					for(int i=0;i<fileTempList.size();i++) {
						fileTempVO = fileTempList.get(i);
						fileTempVO.setGubun(_fileTempVO.getGubun());
						fileTempVO.setFileTitle(_fileTempVO.getFileTitle());
						fileTempVO.setFileNote(_fileTempVO.getFileNote());
						fileTempVO.setInflowType(_fileTempVO.getInflowType());
						fileTempVO.setUploadType(_fileTempVO.getUploadType());
						if(_securityUser!=null) {
							fileTempVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
						}
						fileTempService.fileTempIns(fileTempVO);
					}
				}
			}
			
			return fileTempList;
		}
	
	}

}