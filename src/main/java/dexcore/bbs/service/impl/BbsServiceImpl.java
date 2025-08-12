package dexcore.bbs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.bbs.dao.BbsDAO;
import dexcore.bbs.service.BbsService;
import dexcore.bbs.vo.BbsSearchVO;
import dexcore.bbs.vo.BbsVO;
import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SecurityUtil;

@Service("bbsService")
public class BbsServiceImpl extends EgovAbstractServiceImpl implements BbsService{

	@Autowired private FileProp fileProp;
	@Resource(name="bbsDAO") private BbsDAO bbsDAO;
	@Resource(name="fileDAO") private FileDAO fileDAO;

	@Override
	public List<BbsSearchVO> bbsSearchLst(BbsSearchVO _bbsSearchVO){
		return bbsDAO.bbsSearchLst(_bbsSearchVO);
	}
	
	@Override
	public BbsVO bbsSel(BbsVO _bbsVO){
		return bbsDAO.bbsSel(_bbsVO);
	}
	
	@Override
	public int bbsSearchCnt(BbsSearchVO _bbsSearchVO){
		return bbsDAO.bbsSearchCnt(_bbsSearchVO);
	}

	@Override
	public int bbsIns(BbsVO _bbsVO, FileTempVO _fileTempVO){
		
		_bbsVO.setCode(SecurityUtil.getUuid());
		_bbsVO.setLinkId(SecurityUtil.getUuid());
		
		int bbsIns = bbsDAO.bbsIns(_bbsVO);

		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _bbsVO.getLinkId());

		return bbsIns;
	}
	
	
	@Override
	public int bbsUpd(BbsVO _bbsVO, FileTempVO _fileTempVO, FileVO _fileVO) {

		int result	= 0;

		BbsVO bbsSel = bbsDAO.bbsSel(_bbsVO); 
		
		if(bbsSel!=null) {
			
			result = bbsDAO.bbsUpd(_bbsVO);
			
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, bbsSel.getLinkId());

		}			
		
		return result;
	}

	@Override
	public int bbsInquiryPlusUpd(BbsVO _bbsVO){
		return bbsDAO.bbsInquiryPlusUpd(_bbsVO);
	}

	@Override
	public int bbsDel(BbsVO _bbsVO){

		BbsVO bbsSel = bbsDAO.bbsSel(_bbsVO); 
		int result = bbsDAO.bbsDel(_bbsVO);
		if(result > 0) {

			// 등록된 첨부파일 제거
			String[] linkId = { bbsSel.getLinkId() };

			FileVO fileVO = new FileVO();
			fileVO.setArrLinkId(linkId);
			List<FileVO> fileLst = fileDAO.fileLst(fileVO);
			for(int i=0;i<fileLst.size();i++) {
				fileVO = fileLst.get(i);
				if(fileVO!=null) {
					// DB에서 파일 레코드 제거
					int del = fileDAO.fileDel(fileVO);
					if(del > 0){
						// 실제 파일도 함께 제거
						FileUtil.delFile(fileVO.getPfile(), fileProp.getDocumentRootAttach().concat(fileVO.getFileRealPath()));
					}
				}
			}
			
		}

		return result;
	}

}