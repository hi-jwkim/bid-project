package dexcore.bbs.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.bbs.vo.BbsVO;

public class BbsValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return BbsVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
	
}
