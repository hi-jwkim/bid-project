package dexcore.member.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.member.vo.UserCompanyCreditRatingVO;

public class UserCompanyCreditRatingValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return UserCompanyCreditRatingVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
