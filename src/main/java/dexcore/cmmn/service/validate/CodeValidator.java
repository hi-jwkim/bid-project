package dexcore.cmmn.service.validate;


import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.cmmn.vo.CodeVO;

public class CodeValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return CodeVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
		CodeVO code = (CodeVO) target;
		
		if(StringUtils.isEmpty(code.getCode())) {
			errors.rejectValue("code", "코드 오류");
		}
		
	}
}
