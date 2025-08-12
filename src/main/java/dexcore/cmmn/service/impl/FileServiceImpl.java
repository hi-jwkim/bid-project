package dexcore.cmmn.service.impl;

import java.util.List;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.vo.FileSearchVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;

@Service("fileService")
public class FileServiceImpl  extends EgovAbstractServiceImpl implements FileService{	

	@Autowired
	private FileDAO fileDAO;

	@Autowired
	private FileProp fileProp;
 
	@Override
	public List<FileSearchVO> fileSearchLst(FileSearchVO _fileSearchVO){
		return fileDAO.fileSearchLst(_fileSearchVO);
	}
	
	@Override
	public List<FileVO> fileLst(FileVO _fileVO){
		return fileDAO.fileLst(_fileVO);
	}

	@Override
	public List<FileVO> fileGalleryLst(List<String> _linkIdLst){

		
		FileVO fileVO = null;
		if(_linkIdLst.size() > 0) {
			fileVO = new FileVO();
			fileVO.setArrLinkId(_linkIdLst.toArray(new String[_linkIdLst.size()]));
		}
		
		return fileDAO.fileGalleryLst(fileVO);
	}

	@Override
	public FileVO fileSel(FileVO _fileVO){
		return fileDAO.fileSel(_fileVO);
	}
	
	@Override
	public FileVO fileImageSel(FileVO _fileVO){
		return fileDAO.fileImageSel(_fileVO);
	}
	
	@Override
	public int fileSearchCnt(FileSearchVO _fileSearchVO){
		return fileDAO.fileSearchCnt(_fileSearchVO);
	}

	@Override
	public int fileDownloadYnUpd(FileVO _fileVO){
		return fileDAO.fileDownloadYnUpd(_fileVO);
	}

	@Override
	public int fileDownloadIncreaseUpd(FileVO _fileVO){
		return fileDAO.fileDownloadIncreaseUpd(_fileVO);
	}

	@Override
	public int fileDel(FileVO _fileVO){
		return FileUtil.cmmnFileDel(fileProp, fileDAO, _fileVO);
	}
}
