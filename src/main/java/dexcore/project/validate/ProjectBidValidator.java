package dexcore.project.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.project.vo.ProjectBidVO;

public class ProjectBidValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return ProjectBidVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
	
	
}