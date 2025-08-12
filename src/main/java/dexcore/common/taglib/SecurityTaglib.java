package dexcore.common.taglib;

import dexcore.common.util.SecurityUtil;

public class SecurityTaglib{
	
	public static String md5(String _text) {
		return SecurityUtil.md5(_text);
	}
	
}