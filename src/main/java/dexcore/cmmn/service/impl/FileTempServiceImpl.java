package dexcore.cmmn.service.impl;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.service.FileTempService;
import dexcore.cmmn.vo.FileTempVO;

@Service("fileTempService")
public class FileTempServiceImpl  extends EgovAbstractServiceImpl implements FileTempService{	
	
	@Autowired
	private FileDAO fileDAO;
	
	@Override
	public int fileTempIns(FileTempVO _fileTempVO){
		return fileDAO.fileTempIns(_fileTempVO);
	}
}
