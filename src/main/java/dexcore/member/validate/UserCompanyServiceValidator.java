package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyServiceVO;

public class UserCompanyServiceValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyServiceVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
