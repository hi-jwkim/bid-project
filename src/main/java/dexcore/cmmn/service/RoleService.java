package dexcore.cmmn.service;

import java.util.List;

import dexcore.cmmn.vo.RoleVO;

public interface RoleService {

	public List<RoleVO> roleLst(RoleVO _vo1);

	public RoleVO roleSel(RoleVO _vo1);

	public int roleCnt(RoleVO _vo1);

	public int roleIns(RoleVO _vo1);

	public int roleUpd(RoleVO _vo1);

	public int roleDel(RoleVO _vo1);

}
