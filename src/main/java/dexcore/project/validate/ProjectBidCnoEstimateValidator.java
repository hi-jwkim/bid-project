package dexcore.project.validate;


import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.project.vo.ProjectBidCnoEstimateVO;

public class ProjectBidCnoEstimateValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		return ProjectBidCnoEstimateVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
	}
}
