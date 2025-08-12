package dexcore.cmmn.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.FileSearchVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("fileDAO")
public class FileDAO extends DefualtAbstractMapper{

	/**************************************
	** FILE_TEMP
	***************************************/
	public FileTempVO fileTempSel(FileTempVO _vo1){
		return selectOne("FileDAO.fileTempSel", _vo1);
	}
	
	public int fileTempIns(FileTempVO _vo1){
		return insert("FileDAO.fileTempIns", _vo1);
	}

	/**************************************
	** FILE
	***************************************/
	public List<FileSearchVO> fileSearchLst(FileSearchVO _vo1){
		return selectList("FileDAO.fileSearchLst", _vo1);
	}

	public List<FileVO> fileLst(FileVO _vo1){
		return selectList("FileDAO.fileLst", _vo1);
	}
	
	public List<FileVO> fileGalleryLst(FileVO _vo1){
		return selectList("FileDAO.fileGalleryLst", _vo1);
	}
	
	public FileVO fileSel(FileVO _vo1){
		return selectOne("FileDAO.fileSel", _vo1);
	}

	public FileVO fileUniqueSel(FileVO _vo1){
		return selectOne("FileDAO.fileUniqueSel", _vo1);
	}

	public FileVO fileImageSel(FileVO _vo1){
		return selectOne("FileDAO.fileImageSel", _vo1);
	}

	public int fileSearchCnt(FileSearchVO _vo1){
		return selectOne("FileDAO.fileSearchCnt", _vo1);
	}
	
	public int fileIns(FileVO _vo1){
		return insert("FileDAO.fileIns", _vo1);
	}

	public int fileUpd(FileVO _vo1){
		return update("FileDAO.fileUpd", _vo1);
	}
	
	public int fileDownloadYnUpd(FileVO _vo1){
		return update("FileDAO.fileDownloadYnUpd", _vo1);
	}
	
	public int fileDownloadIncreaseUpd(FileVO _vo1){
		return update("FileDAO.fileDownloadIncreaseUpd", _vo1);
	}
	
	public int fileDel(FileVO _vo1){
		return update("FileDAO.fileDel", _vo1);
	}

}
