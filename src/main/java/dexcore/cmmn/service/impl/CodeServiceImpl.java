package dexcore.cmmn.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.CodeDAO;
import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.vo.CodeVO;

@Service("codeService")
public class CodeServiceImpl extends EgovAbstractServiceImpl implements CodeService{

	@Resource(name="codeDAO")
	private CodeDAO codeDAO;
	
	@Override
	public List<CodeVO> codeLst(CodeVO _codeVO){
		return codeDAO.codeLst(_codeVO);
	}
	
	@Override
	public CodeVO codeSel(CodeVO _codeVO){
		return codeDAO.codeSel(_codeVO);
	}

	@Override
	public int codeCnt(CodeVO _codeVO){
		return codeDAO.codeCnt(_codeVO);
	}

	@Override
	public int codeIns(CodeVO _codeVO){
		return codeDAO.codeIns(_codeVO);
	}
	
	@Override
	public int codeUpd(CodeVO _codeVO){
		return codeDAO.codeUpd(_codeVO);
	}

	@Override
	public int codeOrdersUpd(CodeVO _codeVO){
		int result = 0;
		
		if(_codeVO.getArrOrders()!=null) {
			CodeVO codeVO = new CodeVO();
			for(int i=0;i<_codeVO.getArrOrders().length;i++) {
				codeVO.setTblCd(_codeVO.getTblCd());
				codeVO.setGrpCd(_codeVO.getGrpCd());
				codeVO.setCode(_codeVO.getArrCode()[i]);
				codeVO.setOrders(Integer.parseInt(_codeVO.getArrOrders()[i]));
				codeDAO.codeOrdersUpd(codeVO);
				result++;
			}
			if(result > 0) {
				result = 1;
			}
		}
		return result;
	}
	
	@Override
	public int codeDel(CodeVO _codeVO){
		return codeDAO.codeDel(_codeVO);
	}
	
}
