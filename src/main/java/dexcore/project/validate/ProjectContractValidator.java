package dexcore.project.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.project.vo.ProjectContractVO;

public class ProjectContractValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return ProjectContractVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
