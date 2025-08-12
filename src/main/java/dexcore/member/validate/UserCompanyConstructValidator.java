package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyConstructVO;

public class UserCompanyConstructValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyConstructVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
