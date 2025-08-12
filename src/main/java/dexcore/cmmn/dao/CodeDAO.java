package dexcore.cmmn.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.CodeGroupSearchVO;
import dexcore.cmmn.vo.CodeGroupVO;
import dexcore.cmmn.vo.CodeVO;
import dexcore.common.dao.DefualtAbstractMapper;

@Repository("codeDAO")
public class CodeDAO extends DefualtAbstractMapper{

	/**************************************
	** CODE GROUP
	***************************************/
	public List<CodeGroupSearchVO> codeGroupSearchLst(CodeGroupSearchVO _vo1){
		return selectList("CodeDAO.codeGroupSearchLst", _vo1);
	}
	
	public CodeGroupVO codeGroupSel(CodeGroupVO _vo1){
		return selectOne("CodeDAO.codeGroupSel", _vo1);
	}

	public int codeGroupSearchCnt(CodeGroupSearchVO _vo1){
		return selectOne("CodeDAO.codeGroupSearchCnt", _vo1);
	}
	
	public int codeGroupIns(CodeGroupVO _vo1){
		return insert("CodeDAO.codeGroupIns", _vo1);
	}

	public int codeGroupUpd(CodeGroupVO _vo1){
		return update("CodeDAO.codeGroupUpd", _vo1);
	}

	public int codeGroupDel(CodeGroupVO _vo1){
		return delete("CodeDAO.codeGroupDel", _vo1);
	}

	/**************************************
	** CODE
	***************************************/
	public List<CodeVO> codeLst(CodeVO _vo1){
		return selectList("CodeDAO.codeLst", _vo1);
	}
	
	public CodeVO codeSel(CodeVO _vo1){
		return selectOne("CodeDAO.codeSel", _vo1);
	}

	public int codeCnt(CodeVO _vo1){
		return selectOne("CodeDAO.codeCnt", _vo1);
	}

	public int codeIns(CodeVO _vo1){
		return insert("CodeDAO.codeIns", _vo1);
	}

	public int codeUpd(CodeVO _vo1){
		return update("CodeDAO.codeUpd", _vo1);
	}

	public int codeOrdersUpd(CodeVO _vo1){
		return update("CodeDAO.codeOrdersUpd", _vo1);
	}

	public int codeDel(CodeVO _vo1){
		return delete("CodeDAO.codeDel", _vo1);
	}
	
}
