package dexcore.cmmn.web;



import java.time.LocalDate;
import java.util.Calendar;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import dexcore.cmmn.vo.CalendarVO;

@Controller
public class CalendarController {

	@GetMapping("/cmmn/calendar/index.do")
	public String calendarIndex(CalendarVO _calendarVO, ModelMap _model) {
		
	    Calendar cal = Calendar.getInstance(); // 달력 생성
		
	    int currentYear = cal.get(Calendar.YEAR); // 현재 년도
	    int currentMonth = cal.get(Calendar.MONTH) + 1; // 현재 월 (0-based index)
	    int currentDay = cal.get(Calendar.DAY_OF_MONTH); // 현재 일
	    
	    if(StringUtils.defaultString(_calendarVO.getSearchYear()).equals("") || StringUtils.defaultString(_calendarVO.getSearchMonth()).equals("")) {
	    	LocalDate today = LocalDate.now();
			_calendarVO.setSearchYear(String.valueOf(today.getYear()));
			_calendarVO.setSearchMonth(String.valueOf(today.getMonthValue()));
			_calendarVO.setSearchDay(String.valueOf(today.getDayOfMonth()));
		}

	    cal.set(Integer.parseInt(_calendarVO.getSearchYear()), Integer.parseInt(_calendarVO.getSearchMonth()) - 1, 1); // 표시할 달력 세팅 (1월-12월 : 0-11)

	    int endDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
	    //해당달의 1일의 요일 구하기 (일-토 : 1-7)
	    int week = cal.get(Calendar.DAY_OF_WEEK);
	    
		_model.addAttribute("endDay",		endDay);
		_model.addAttribute("week",			week);
		_model.addAttribute("currentYear",	currentYear);
		_model.addAttribute("currentMonth",	currentMonth);
		_model.addAttribute("currentDay",	currentDay);

		_model.addAttribute("calendarVO",	_calendarVO);
		
		return "cmmn.calendar.index";
	}

}
