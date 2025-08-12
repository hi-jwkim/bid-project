package dexcore.cmmn.service;

import java.util.List;

import dexcore.cmmn.vo.MenuVO;

public interface MenuService {

	public List<MenuVO> menuLst(MenuVO _vo1);

	public List<MenuVO> menuCmmnLst(MenuVO _vo1);

	public List<MenuVO> menuLevelLst(MenuVO _vo1);

	public List<MenuVO> menuCmmnDepthLst(MenuVO _vo1);

	public List<MenuVO> menuEntiretyLst(MenuVO _vo1);
	
	public MenuVO menuSel(MenuVO _vo1);

	public int menuIns(MenuVO _vo1);

	public int menuUpd(MenuVO _vo1);

	public int menuOrdersUpd(MenuVO _vo1);

	public int menuDel(MenuVO _vo1);

}
