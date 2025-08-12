package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyFacilitiesVO;

public class UserCompanyFacilitiesValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyFacilitiesVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
