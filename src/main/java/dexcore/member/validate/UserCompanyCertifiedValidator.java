package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyCertifiedVO;

public class UserCompanyCertifiedValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyCertifiedVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
