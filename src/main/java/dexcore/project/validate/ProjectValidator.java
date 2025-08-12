package dexcore.project.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.project.vo.ProjectVO;

public class ProjectValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return ProjectVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
