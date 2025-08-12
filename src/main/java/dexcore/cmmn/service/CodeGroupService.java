package dexcore.cmmn.service;


import java.util.List;

import dexcore.cmmn.vo.CodeGroupSearchVO;
import dexcore.cmmn.vo.CodeGroupVO;

public interface CodeGroupService {

	List<CodeGroupSearchVO> codeGroupSearchLst(CodeGroupSearchVO _vo1);

	CodeGroupVO codeGroupSel(CodeGroupVO _vo1);

	int codeGroupSearchCnt(CodeGroupSearchVO _vo1);

	int codeGroupIns(CodeGroupVO _vo1);
	
	int codeGroupUpd(CodeGroupVO _vo1);

	int codeGroupDel(CodeGroupVO _vo1);

}
