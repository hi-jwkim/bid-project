package dexcore.cmmn.service;


import java.util.List;

import dexcore.cmmn.vo.CodeVO;

public interface CodeService {

	List<CodeVO> codeLst(CodeVO _vo1);

	CodeVO codeSel(CodeVO _vo1);

	int codeCnt(CodeVO _vo1);
	
	int codeIns(CodeVO _vo1);

	int codeUpd(CodeVO _vo1);

	int codeOrdersUpd(CodeVO _vo1);

	int codeDel(CodeVO _vo1);

}
