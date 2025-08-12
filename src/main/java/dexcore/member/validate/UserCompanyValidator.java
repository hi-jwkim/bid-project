package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyVO;

public class UserCompanyValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
