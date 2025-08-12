package dexcore.cmmn.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import dexcore.cmmn.vo.MenuVO;
import dexcore.common.dao.DefualtAbstractMapper;


@Repository("menuDAO")
public class MenuDAO extends DefualtAbstractMapper{

	public List<MenuVO> menuLst(MenuVO _vo1){
		return selectList("MenuDAO.menuLst", _vo1);
	}

	public List<MenuVO> menuCmmnLst(MenuVO _vo1){
		return selectList("MenuDAO.menuCmmnLst", _vo1);
	}
	
	public List<MenuVO> menuLevelLst(MenuVO _vo1){
		return selectList("MenuDAO.menuLevelLst", _vo1);
	}

	public List<MenuVO> menuCmmnDepthLst(MenuVO _vo1){
		return selectList("MenuDAO.menuCmmnDepthLst", _vo1);
	}

	public List<MenuVO> menuCmmnSubDepthLst(MenuVO _vo1){
		return selectList("MenuDAO.menuCmmnSubDepthLst", _vo1);
	}

	public List<MenuVO> menuEntiretyLst(MenuVO _vo1){
		return selectList("MenuDAO.menuEntiretyLst", _vo1);
	}

	public List<MenuVO> menuSubLst(MenuVO _vo1){
		return selectList("MenuDAO.menuSubLst", _vo1);
	}

	public MenuVO menuSel(MenuVO _vo1){
		return selectOne("MenuDAO.menuSel", _vo1);
	}

	public int menuSubCnt(MenuVO _vo1){
		return selectOne("MenuDAO.menuSubCnt", _vo1);
	}
	
	public int menuIns(MenuVO _vo1){
		return insert("MenuDAO.menuIns", _vo1);
	}

	public int menuUpd(MenuVO _vo1){
		return update("MenuDAO.menuUpd", _vo1);
	}
	
	public int menuOrdersUpd(MenuVO _vo1){
		return update("MenuDAO.menuOrdersUpd", _vo1);
	}
	
	public int menuOrdersInitUpd(MenuVO _vo1){
		return update("MenuDAO.menuOrdersInitUpd", _vo1);
	}
		
	public int menuUseUpd(MenuVO _vo1){
		return update("MenuDAO.menuUseUpd", _vo1);
	}
		
	public int menuDel(MenuVO _vo1){
		return delete("MenuDAO.menuDel", _vo1);
	}

}
