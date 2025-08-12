package dexcore.common.taglib;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import dexcore.cmmn.vo.MenuVO;

public class MenuTaglib{

	public static String menuSub(List<MenuVO> _menuLst, List<MenuVO> _menuDepthLst, MenuVO _menuVO, String _mnId){

		MenuVO menuVO			= null;
		MenuVO menuTempVO		= null;
		String itemIcon			= "";
		String itemActive		= "";
		String itemDisplay		= "";
		String navItemOpen		= "";
		StringBuffer text		= new StringBuffer();

		if(_menuVO.getIsLeaf() == 0) {

			if(StringUtils.isNotEmpty(_menuVO.getIcon())) {
				itemIcon = "<i class=\""+_menuVO.getIcon()+"\"></i>";
			}
			
			text.append("<a href=\"#\" class=\"nav-link\">"+itemIcon+" <span>"+_menuVO.getMenuNm()+"</span></a>");

			itemIcon = "";
			
			if(_menuLst!=null) {
				if(_menuLst.size() > 0) {

					if(_menuDepthLst!=null) {
						for(int i=0;i<_menuDepthLst.size();i++) {
							menuVO = _menuDepthLst.get(i);

							if(menuVO.getMenuId().equals(_menuVO.getMenuId())) {
								itemDisplay = "show";
							}
						}
					}
					
					text.append("<ul class=\"nav-group-sub collapse " + itemDisplay + "\">");
					
					for(int i=0;i<_menuLst.size();i++) {
						menuVO = _menuLst.get(i);
						if(StringUtils.defaultString(menuVO.getMenuUpId()).equals(_menuVO.getMenuId())) {
							
							
							
							if(menuVO.getSeparatorYn().equals("Y")) {
								
								text.append("<li class=\"nav-item-divider\"></li>");
								
							}else {
								
								
								
								
								if(menuVO.getIsLeaf() == 0) {
	
									if(_menuDepthLst!=null) {
										for(int j=0;j<_menuDepthLst.size();j++) {
											menuTempVO = _menuDepthLst.get(j);
											if(menuTempVO.getMenuId().equals(menuVO.getMenuId())) {
												navItemOpen = "nav-item-open";
											}
										}
									}
									
									text.append("<li class=\"nav-item nav-item-submenu "+navItemOpen+" pt-1 pb-0\">");
									text.append(menuSub(_menuLst, _menuDepthLst, menuVO, _mnId));
									text.append("</li>");
	
									navItemOpen = "";
								}else {
									text.append("<li class=\"nav-item pt-1 pb-0\">");
									
									if(menuVO.getMenuId().equals(_mnId)) {
										itemActive = "active";
									}
									
									if(StringUtils.isNotEmpty(menuVO.getIcon())) {
										itemIcon = "<i class=\""+menuVO.getIcon()+" mr-2\"></i>";
									}
									
									if(StringUtils.isEmpty(menuVO.getUrl())) {
										text.append("<a href=\"#\" class=\"nav-link "+itemActive+"\">"+itemIcon+" ");
										text.append(menuVO.getMenuNm());
										text.append("</a>");
									}else {
										text.append("<a href=\""+menuVO.getUrl()+"?mnId="+menuVO.getMenuId()+(StringUtils.isNotEmpty(menuVO.getParam()) ? "&amp;" +menuVO.getParam() : "") + "\" class=\"nav-link "+itemActive+"\">"+itemIcon+" "+menuVO.getMenuNm()+"</a>");
									}
									text.append("</li>");
									
									itemIcon = "";
									
								}

							}

						}
						itemActive = "";
					}
					text.append("</ul>");
					
				}
			}
			
		}
		
		return text.toString();
	}
	
}