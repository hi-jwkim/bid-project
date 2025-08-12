package dexcore.cmmn.service.validate;


import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.cmmn.vo.MenuVO;

public class MenuValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return MenuVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
		MenuVO menu = (MenuVO) target;
		if(StringUtils.isEmpty(menu.getMenuNm())) {
			errors.rejectValue("menuNm", "menuNm");
		}
		if(StringUtils.isEmpty(menu.getSeparatorYn())) {
			errors.rejectValue("separatorYn", "separatorYn");
		}
		if(StringUtils.isEmpty(menu.getUseYn())) {
			errors.rejectValue("useYn", "useYn");
		}
	}
}
