package dexcore.cmmn.service;

import java.util.List;

import dexcore.cmmn.vo.FileSearchVO;
import dexcore.cmmn.vo.FileVO;

public interface FileService {

	List<FileSearchVO> fileSearchLst(FileSearchVO _vo1);

	List<FileVO> fileLst(FileVO _vo1);

	List<FileVO> fileGalleryLst(List<String> _vo1);

	FileVO fileSel(FileVO _vo1);

	FileVO fileImageSel(FileVO _vo1);

	int fileSearchCnt(FileSearchVO _vo1);
	
	int fileDownloadYnUpd(FileVO _vo1);

	int fileDownloadIncreaseUpd(FileVO _vo1);

	int fileDel(FileVO _vo1);

}