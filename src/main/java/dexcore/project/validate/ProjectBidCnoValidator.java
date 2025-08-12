package dexcore.project.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.project.vo.ProjectBidCnoVO;

public class ProjectBidCnoValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return ProjectBidCnoVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
