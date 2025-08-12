package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyManagerVO;

public class UserCompanyManagerValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyManagerVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
