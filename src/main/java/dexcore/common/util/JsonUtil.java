package dexcore.common.util;

import org.json.JSONObject;

public class JsonUtil {

	/**
	 * 문자열이 유효한 JSON 형식인지를 확인
	 * @param jsonString
	 * @return
	 */
    public static boolean isValidJson(String jsonString) {
        try {
            new JSONObject(jsonString);
            return true; // 유효한 JSON 형식인 경우
        } catch (Exception e) {
            return false; // 유효하지 않은 JSON 형식인 경우
        }
    }

}
