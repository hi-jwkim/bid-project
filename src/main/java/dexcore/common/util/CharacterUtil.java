package dexcore.common.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CharacterUtil {

	public static Matcher matches(String _regex, CharSequence _input) {
        Pattern p = Pattern.compile(_regex);
        return p.matcher(_input);
    }
	
}
