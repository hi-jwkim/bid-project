package dexcore.common.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

public class ClassUtil {

	/**
	 * 배열 객체 내용 조회 
	 * @param _objLst
	 * @param _key
	 * @return
	 */
	public static List<String> methodDataArray(List<?> _objLst, String _key){
		
		List<String> list = new ArrayList<String>();
		
		if(_objLst != null) {
			if(_objLst.size() > 0) {
				Object obj = null;
				for(int i=0;i<_objLst.size();i++) {
					obj = _objLst.get(i);
			        for (Field field : obj.getClass().getDeclaredFields()) {
			            field.setAccessible(true);
						if(field.getName().equals(StringUtils.trim(_key))) {
							try {
								if(StringUtils.isNotEmpty(String.valueOf(field.get(obj)))) {
									list.add(String.valueOf(field.get(obj)));
								}
							} catch (IllegalArgumentException e) {
								e.printStackTrace();
							} catch (IllegalAccessException e) {
								e.printStackTrace();
							}	
						}
			        }
				}
			}
		}
		
		/*
		 * 요소 중복 제거 후 리턴
		 */
		return list.stream().distinct().collect(Collectors.toList());
	}

}