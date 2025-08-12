package dexcore.cmmn.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.RoleVO;
import dexcore.common.dao.DefualtAbstractMapper;

@Repository("roleDAO")
public class RoleDAO extends DefualtAbstractMapper{

	public List<RoleVO> roleLst(RoleVO _vo1){
		return selectList("RoleDAO.roleLst", _vo1);
	}

	public RoleVO roleSel(RoleVO _vo1){
		return selectOne("RoleDAO.roleSel", _vo1);
	}

	public int roleCnt(RoleVO _vo1){
		return selectOne("RoleDAO.roleCnt", _vo1);
	}
		
	public int roleIns(RoleVO _vo1){
		return insert("RoleDAO.roleIns", _vo1);
	}

	public int roleUpd(RoleVO _vo1){
		return update("RoleDAO.roleUpd", _vo1);
	}

	public int roleDel(RoleVO _vo1){
		return update("RoleDAO.roleDel", _vo1);
	}

}
