package dexcore.member.validate;


import org.springframework.context.MessageSource;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import dexcore.common.util.CharacterUtil;
import dexcore.member.vo.UserVO;

public class UserPasswdValidator implements Validator{
	
	private MessageSource messageSource		= null;

	public UserPasswdValidator(MessageSource _messageSource) {
		messageSource = _messageSource;
	}

	@Override
	public boolean supports(Class<?> clazz) {
		return UserVO.class.equals(clazz);
	}
    
	@Override
	public void validate(Object target, Errors errors) {
		UserVO user = (UserVO) target;

		/**
		 * 비밀번호 값이 정규식이 맞지 않을 경우
		 */
		if(!CharacterUtil.matches(messageSource.getMessage("validate.regex.member.passwd", null, null), user.getPasswd()).find()) {
		    errors.rejectValue("passwd", messageSource.getMessage("validate.member.register.message.passwd", null, null));
		}

		/**
		 * 비밀번호 확인 값이 정규식이 맞지 않을 경우
		 */
		if(!CharacterUtil.matches(messageSource.getMessage("validate.regex.member.passwd", null, null), user.getPasswdRe()).find()) {
		    errors.rejectValue("passwdRe", messageSource.getMessage("validate.member.register.message.passwdre", null, null));
		}

		/**
		 * 비밀번호와 비밀번호 확인 값이 틀릴 경우
		 */
		if(!user.getPasswd().equals(user.getPasswdRe())) {
		    errors.rejectValue("passwd", messageSource.getMessage("validate.member.register.message.passwd.compare", null, null));
		    errors.rejectValue("passwdRe", messageSource.getMessage("validate.member.register.message.passwd.compare", null, null));
		}
		
	}


}
