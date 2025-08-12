package dexcore.common.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.nhncorp.lucy.security.xss.XssPreventer;

public class XssUtil {

	/**
	 * XSS(Cross-Site Scripting) 공격 방지, 이스케이프된 문자열을 다시 원래의 형태로 복원
	 * @param _html
	 * @return
	 */
	public static String unescape(String _html) {
		return XssPreventer.unescape(_html);
	}

	/**
	 * XSS(Cross-Site Scripting) 공격 방지, XssPreventer를 활용하여 주어진 문자열을 HTML 이스케이프 처리하여 반환
	 * @param _html
	 * @return
	 */
	public static String escape(String _html) {
		return XssPreventer.escape(_html);
	}

	/**
	 * 주어진 문자열에서 HTML 태그를 제거
	 * @param input
	 * @return
	 */
    public static String removeHtmlTags(String input) {
        // 정규 표현식을 사용하여 HTML 태그를 제거
        String regex = "<.*?>";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        return matcher.replaceAll("");
    }
}
