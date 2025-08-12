package dexcore.common.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

public class ValidatorUtil {

	/**
	 * 특정 필드 값이 주어진 정규 표현식과 일치하는지를 검증
	 * @param _obj
	 * @param _bindResult
	 * @param _target
	 * @param _regex
	 * @param _message
	 */
	public static void validatorRegex(Object _obj, BindingResult _bindResult, String _target, String _regex, String _message) {
        for(Field field : _obj.getClass().getDeclaredFields()) {
        	field.setAccessible(true);	// private Field일 경우 접근을 허용한다.
        	if(field.getName().equals(_target)) {
        		
				try {
	        		Pattern pattern = Pattern.compile(_regex);
	        		Matcher matcher = pattern.matcher(String.valueOf(field.get(_obj)));
	        		if(!matcher.find()) {
	        		    _bindResult.rejectValue(_target, _message);
	        		}
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				}	
        		
        	}
        }
	}
	
	/**
	 * 유효성 검증 에러를 처리하여 에러 메시지를 포함한 결과를 반환
	 * @param _bindingResult
	 * @return
	 */
	public static HashMap<String, Object> resultError(BindingResult _bindingResult) {

		List<FieldError> errors = _bindingResult.getFieldErrors(); 

		HashMap<String, String> errorsMap = new HashMap<String, String>();
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		for (FieldError error : errors ) { 
			errorsMap.put(error.getField(), error.getCode()); 
		}

		resultMap.put("result", "failed");
		resultMap.put("errors", errorsMap);
		
		return resultMap;
	}

	/**
	 * 성공 또는 실패 여부를 표시하고, 필요에 따라 객체(_obj)를 결과에 추가하여 반환
	 * @param _result
	 * @param _obj
	 * @return
	 */
	public static HashMap<String, Object> resultSuccess(int _result, Object _obj) {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		if(_result > 0) {
			resultMap.put("result", "success");
		}else {
			resultMap.put("result", "failed");
		}
		if(_obj!=null) {
			resultMap.put("data", _obj);
		}
		return resultMap;
	}
	
	/**
	 * 성공 또는 실패 여부를 표시하고, 반환 값은 null
	 * @param _result
	 * @return
	 */
	public static HashMap<String, Object> resultSuccess(int _result) {
		return resultSuccess(_result, null);
	}
	
}
