package dexcore.common.taglib;

import dexcore.common.util.XssUtil;

public class XssTaglib {

	public static String unescape(String _html) {
		return XssUtil.unescape(_html);
	}

	public static String escape(String _html) {
		return XssUtil.escape(_html);
	}

    public static String removeHtmlTags(String _html) {
        return XssUtil.removeHtmlTags(_html);
    }
	
}