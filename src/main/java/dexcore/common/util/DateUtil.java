package dexcore.common.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DateUtil {

	/**
	 * 현재 날짜와 입력된 날짜 차이 계산
	 * @param _date
	 * @return
	 */
	public static long daysDifference(String _date) {
		
        // 현재 날짜 가져오기
        LocalDate currentDate = LocalDate.now();

        // 입력된 날짜 문자열을 LocalDate로 변환
        LocalDate inputDate = LocalDate.parse(_date, DateTimeFormatter.ISO_LOCAL_DATE);

        // 두 날짜 간의 차이 계산
		return ChronoUnit.DAYS.between(inputDate, currentDate);
	}
	
	/**
	 * 현재 일자 및 시간을 지정된 패턴에 맞게 포맷팅
	 * @param _pattern
	 * @return
	 */
	public static String datePattern(String _pattern) {

        // 현재 일자 및 시간 가져오기
        LocalDateTime currentDateTime = LocalDateTime.now();

        // 원하는 형식으로 포맷팅
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(_pattern);
        String formattedDateTime = currentDateTime.format(formatter);

        return formattedDateTime;
	}

	/**
	 * 월간 달력
	 * @param _year
	 * @param _month
	 * @return
	 */
	public static List<Map<Integer, String>> CalendarList(int _year, int _month) {
	
		YearMonth yearMonth = YearMonth.of(_year, _month);
		LocalDate startOfMonth = yearMonth.atDay(1);
		LocalDate endOfMonth = yearMonth.atEndOfMonth();
	
		Map<Integer, String> dayMap = null;
		List<Map<Integer, String>> dayList = new ArrayList<Map<Integer, String>>(); 
	        
		for (LocalDate date = startOfMonth; !date.isAfter(endOfMonth); date = date.plusDays(1)) {
			dayMap = new HashMap<Integer, String>();
			dayMap.put(date.getDayOfMonth(), date.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.US).toLowerCase());
			dayList.add(dayMap);
		}
	
	    return dayList;
	}
}
