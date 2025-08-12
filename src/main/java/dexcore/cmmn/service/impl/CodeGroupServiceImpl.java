package dexcore.cmmn.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.CodeDAO;
import dexcore.cmmn.service.CodeGroupService;
import dexcore.cmmn.vo.CodeGroupSearchVO;
import dexcore.cmmn.vo.CodeGroupVO;
import dexcore.cmmn.vo.CodeVO;

@Service("codeGroupService")
public class CodeGroupServiceImpl extends EgovAbstractServiceImpl implements CodeGroupService{

	@Resource(name="codeDAO")
	private CodeDAO codeDAO;
	
	@Override
	public List<CodeGroupSearchVO> codeGroupSearchLst(CodeGroupSearchVO _codeGroupSearchVO){
		return codeDAO.codeGroupSearchLst(_codeGroupSearchVO);
	}
	
	@Override
	public CodeGroupVO codeGroupSel(CodeGroupVO _codeGroupVO){
		return codeDAO.codeGroupSel(_codeGroupVO);
	}
	
	@Override
	public int codeGroupSearchCnt(CodeGroupSearchVO _codeGroupSearchVO){
		return codeDAO.codeGroupSearchCnt(_codeGroupSearchVO);
	}

	@Override
	public int codeGroupIns(CodeGroupVO _codeGroupVO){
		return codeDAO.codeGroupIns(_codeGroupVO);
	}
	
	@Override
	public int codeGroupUpd(CodeGroupVO _codeGroupVO){
		return codeDAO.codeGroupUpd(_codeGroupVO);
	}
	
	@Override
	public int codeGroupDel(CodeGroupVO _codeGroupVO){

		int result = 0;
		CodeVO codeVO = new CodeVO();
		codeVO.setGrpCd(_codeGroupVO.getGrpCd());
		List<CodeVO> codeLst = codeDAO.codeLst(codeVO);
		
		if(codeLst.size() == 0) {
			result = codeDAO.codeGroupDel(_codeGroupVO);
		}
		
		return result; 
	}
	
}
