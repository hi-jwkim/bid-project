package dexcore.cmmn.service.impl;

import java.util.List;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.MenuDAO;
import dexcore.cmmn.dao.MenuRoleDAO;
import dexcore.cmmn.service.MenuService;
import dexcore.cmmn.vo.MenuRoleVO;
import dexcore.cmmn.vo.MenuVO;
import dexcore.common.util.SecurityUtil;

@Service("menuService")
public class MenuServiceImpl  extends EgovAbstractServiceImpl implements MenuService{

	@Autowired
	private MenuDAO menuDAO;

	@Autowired
	private MenuRoleDAO menuRoleDAO;

	@Override
	public List<MenuVO> menuLst(MenuVO _menuVO){
		return menuDAO.menuLst(_menuVO);
	}
	
	@Override
	public List<MenuVO> menuCmmnLst(MenuVO _menuVO){
		return menuDAO.menuCmmnLst(_menuVO);
	}
	
	@Override
	public List<MenuVO> menuLevelLst(MenuVO _menuVO){
		return menuDAO.menuLevelLst(_menuVO);
	}
	
	@Override
	public List<MenuVO> menuCmmnDepthLst(MenuVO _menuVO){
		return menuDAO.menuCmmnDepthLst(_menuVO);
	}
	
	@Override
	public List<MenuVO> menuEntiretyLst(MenuVO _menuVO){
		return menuDAO.menuEntiretyLst(_menuVO);
	}
	
	@Override
	public MenuVO menuSel(MenuVO _menuVO){
		return menuDAO.menuSel(_menuVO);
	}
	
	@Override
	public int menuIns(MenuVO _menuVO){
		_menuVO.setMenuId(SecurityUtil.getUuid());
		return menuDAO.menuIns(_menuVO);
	}
	
	@Override
	public int menuUpd(MenuVO _menuVO){
		
		MenuVO menuVO = null;
		int result = menuDAO.menuUpd(_menuVO);
		
		menuVO = new MenuVO();
		menuVO.setMenuId(_menuVO.getMenuId());
		menuVO.setMenuUpId(_menuVO.getMenuId());
		
		List<MenuVO> menuSubLst = null;
		if(_menuVO.getUseYn().equals("N")) {
			/**
			 * N일 경우 하위 메뉴 전부 사용하지 않음으로 처리 
			 */
			menuSubLst = menuDAO.menuSubLst(_menuVO);
			for(int i=0;i<menuSubLst.size();i++) {
				menuVO = menuSubLst.get(i);
				menuVO.setUseYn("N");
				menuDAO.menuUseUpd(menuVO);
			}
			
		}else {
			/**
			 * Y일 경우 계층형 상위 메뉴 사용으로 처리 
			 */
			_menuVO.setMnId(_menuVO.getMenuId());
			menuSubLst = menuDAO.menuCmmnDepthLst(_menuVO);
			for(int i=0;i<menuSubLst.size();i++) {
				menuVO = menuSubLst.get(i);
				menuVO.setUseYn("Y");
				menuDAO.menuUseUpd(menuVO);
			}
		}
		return result;
	}
	
	@Override
	public int menuOrdersUpd(MenuVO _menuVO){
		int result = 0;
		if(_menuVO.getArrOrders()!=null) {
			MenuVO menuVO = new MenuVO();
			for(int i=0;i<_menuVO.getArrOrders().length;i++) {
				menuVO.setMenuId(_menuVO.getArrMenuId()[i]);
				menuVO.setOrders(Integer.parseInt(_menuVO.getArrOrders()[i]));
				menuDAO.menuOrdersUpd(menuVO);
				result++;
			}
			if(result > 0) {
				result = 1;
			}
		}
		return result;
	}
	
	@Override
	public int menuDel(MenuVO _menuVO){
		
		/**
		 * 메뉴 삭제 : 자식 메뉴가 있을 경우 삭제 불가능
		 * 01. 하위 메뉴가 있는지 확인
		 * 02. 하위 메뉴가 있을 경우, 삭제 불가
		 */

		int result = 0;
		int subTotalCnt = menuDAO.menuSubCnt(_menuVO);

		if(subTotalCnt == 0) {
			/**
			 * 하위 메뉴가 없을 경우, 삭제 후 순서 리셋 
			 */
			MenuVO menuSel = menuDAO.menuSel(_menuVO);
			if(menuSel!=null) {
				
				/**
				 * Role에 부여된 Menu 삭제
				 */
				MenuRoleVO menuRoleVO = new MenuRoleVO();
				menuRoleVO.setMenuId(menuSel.getMenuId());
				menuRoleDAO.menuRoleDel(menuRoleVO);
				
				result = menuDAO.menuDel(_menuVO);
				if(result > 0) {
					/**
					 * 물리적으로 메뉴가 삭제되었을 경우 실행, 메뉴 순서 초기화
					 */
					menuDAO.menuOrdersInitUpd(menuSel);
				}
			}
		}
		
		return result;
	}
	
}
