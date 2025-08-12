package dexcore.cmmn.service.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.cmmn.vo.HandlingItemVO;

public class HandlingItemValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return HandlingItemVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
