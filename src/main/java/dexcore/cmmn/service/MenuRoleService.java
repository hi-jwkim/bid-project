package dexcore.cmmn.service;

import java.util.List;

import dexcore.cmmn.vo.MenuRoleVO;

public interface MenuRoleService {

	public List<MenuRoleVO> menuRoleLst(MenuRoleVO _vo1);

	public int menuRoleCnt(MenuRoleVO _vo1);

	public int menuRoleSave(MenuRoleVO _vo1);

}
