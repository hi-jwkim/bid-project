package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyLicenseVO;

public class UserCompanyLicenseValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyLicenseVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
