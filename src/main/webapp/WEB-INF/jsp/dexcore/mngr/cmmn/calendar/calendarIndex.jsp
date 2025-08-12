<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
	
<%
	// 현재 년도 가져오기
	Calendar calendar	= Calendar.getInstance();
	int currentYear		= calendar.get(Calendar.YEAR);
	int minusYear		= 50;
	int plusYear		= 10;
	int maxYear			= currentYear + plusYear; 
	int minYear			= currentYear - minusYear;
%>
	
<c:set var="currentDate" value="<%= new java.util.Date() %>" />
<c:set var="currentYear"><%=currentYear %></c:set>
<c:set var="minYear"><%=minYear %></c:set>
<c:set var="maxYear"><%=maxYear %></c:set>

<c:if test="${not empty param.mindate}">
	<fmt:parseDate var="currentDate" value="${param.mindate}" pattern="yyyy-MM-dd" />
	<fmt:formatDate var="dday" value="${currentDate}" pattern="dd" />
</c:if>

<%-- ${currentDate} --%>

<div class="row mb-2" id="calender">
<!-- 	<div class="col-md-12 text-center mb-2" style="cursor:pointer"> -->
		
		
		<input type="hidden" name="searchYear" value="${calendarVO.searchYear}" />
		<input type="hidden" name="searchMonth" value="${calendarVO.searchMonth}" />
		
		
		
<%-- 		<a href="/dev/sw/calendar/index.do?searchYear=${calendarVO.searchMonth == 1 ? calendarVO.searchYear - 1 : calendarVO.searchYear}&amp;searchMonth=${calendarVO.searchMonth == 1 ? 12 : calendarVO.searchMonth-1}&amp;mnId=${param.mnId}" class="link-secondary pe-5">이전 달</a> --%>
<!-- 		<span class="prev link-secondary pe-5">이전 달</span> -->
<%-- 		<a href="/dev/sw/calendar/index.do?searchYear=${currentYear}&amp;searchMonth=${currentMonth}&amp;mnId=${param.mnId}" class="link-secondary pe-5">현재</a> --%>
<%-- 		${calendarVO.searchYear}, ${calendarVO.searchMonth}월 --%>
<!-- 		<span class="next link-secondary pe-5" style="cursor:pointer">다음 달</span>  -->
<%-- 		<a href="/dev/sw/calendar/index.do?searchYear=${calendarVO.searchMonth == 12 ? calendarVO.searchYear + 1 : calendarVO.searchYear}&amp;searchMonth=${calendarVO.searchMonth == 12 ? 1 : calendarVO.searchMonth+1}&amp;mnId=${param.mnId}" class="link-secondary">다음 달</a> --%>

		<div class="d-flex justify-content-between">
			<div class="col-md-4 text-start">
				<span class="prev link-secondary" style="cursor:pointer">이전 달</span>
			</div>
			<div class="col-md-4 text-center">


				<div class="row">
					<div class="col-md-6 pe-md-1">
						<select name="selectYear" class="form-select py-0 selectCalendar">
							<c:forEach var="year" begin="${minYear}" end="${maxYear}" step="1" varStatus="status">
								<option value="${maxYear - (status.count-1)}" <c:if test="${maxYear - (status.count-1) eq calendarVO.searchYear}">selected</c:if>>${maxYear - (status.count-1)}년</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-6 ps-md-0">
						<select name="selectMonth" class="form-select py-0 selectCalendar">
				            <c:forEach var="i" begin="1" end="12">
				                <option value="${i}" <c:if test="${i eq calendarVO.searchMonth}">selected</c:if>>${i}월</option>
				            </c:forEach>
						</select>
					</div>
				</div>
<%-- 				<span>${calendarVO.searchYear}, ${calendarVO.searchMonth}월</span> --%>
			</div>
			<div class="col-md-4 text-end">
				<span class="next link-secondary" style="cursor:pointer">다음 달</span> 
			</div>
		</div>
<!-- 	</div> -->
</div>
		
		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="14.28%">
					<col width="14.28%">
					<col width="14.28%">
					<col width="14.28%">
					<col width="14.28%">
					<col width="14.28%">
				</colgroup>
				<thead>
					<tr class="table-light text-center">
				        <th>Sun</th>
				        <th>Mon</th>
				        <th>Tue</th>
				        <th>Wed</th>
				        <th>Thu</th>
				        <th>Fri</th>
				        <th>Sat</th>
					</tr>
				</thead>
				<tbody>
					<c:set var="day" value="1" />
					<c:forEach var="j" begin="0" end="${(endDay+week-2)/7}">
						<tr style="height:30px;">
							<c:forEach var="i" begin="1" end="7">
								<td class="text-center <c:if test="${calendarVO.searchMonth eq currentMonth && j * 7 + i - week + 1 eq currentDay}">bg-light</c:if>">
									<c:if test="${(week <= i || j * 7 + i > week) && j * 7 + i < endDay + week}">
									
										<c:choose>
											<c:when test="${param.options eq 'minDate'}">
											
												<c:set var="compareDate" value="${calendarVO.searchYear}-${calendarVO.searchMonth}-${day}" />
												<fmt:parseDate var="parsedCompareDate" value="${compareDate}" pattern="yyyy-MM-dd" />
												
												
												<c:choose>
													<c:when test="${calendarVO.searchMonth eq currentMonth && j * 7 + i - week + 1 eq currentDay}">
														<%--// 현재 일 //--%>
<%-- 														<span class="daySelected fw-semibold" style="cursor:pointer">${day}</span> --%>

														<c:choose>
															<c:when test="${currentDay eq day}">
																
																
																<c:choose>
																	<c:when test="${empty dday}">
																		<span class="daySelected fw-semibold" style="cursor:pointer">${day}</span>
																	</c:when>
																	<c:otherwise>
																		
																		<c:choose>
																			<c:when test="${dday eq day}">
																				<span class="daySelected fw-semibold" style="cursor:pointer">${day}</span>
																			</c:when>
																			<c:otherwise>
																				<span class="text-muted">${day}</span>
																			</c:otherwise>
																		</c:choose>
																		
																			
																	</c:otherwise>
																</c:choose>
																
															</c:when>
															<c:otherwise>
															
															</c:otherwise>
														</c:choose>														

														
													</c:when>
													<c:otherwise>
													
														<c:choose>
															<c:when test="${parsedCompareDate.before(currentDate)}">
																<span class="text-muted">${day}</span>
															</c:when>
															<c:otherwise>
																<span class="daySelected fw-semibold" style="cursor:pointer">${day}</span>
															</c:otherwise>
														</c:choose>
													
													</c:otherwise>
												</c:choose>
												
<%--												


												<c:choose>
													<c:when test="${calendarVO.searchMonth eq currentMonth && j * 7 + i - week + 1 eq currentDay}">
														
														<span class="daySelected text-muted fw-bold" style="cursor:pointer">${day}</span>
														
														<c:if test="${currentDay <= day}">dd</c:if>
														
														<c:choose>
															<c:when test="${empty fn:split(param.mindate,'-')[2]}">
																
															</c:when>
															<c:otherwise>
																${day}
															</c:otherwise>
														</c:choose>														
													</c:when>
													<c:otherwise>
													
														<c:choose>
															<c:when test="${parsedCompareDate.before(currentDate)}">
																<span class="text-muted">${day}</span>
															</c:when>
															<c:otherwise>
																<span class="daySelected fw-semibold" style="cursor:pointer">${day}</span>
															</c:otherwise>
														</c:choose>
													
													</c:otherwise>
												</c:choose>
 --%>												
												<c:set var="day" value="${day+1}" />
											
											</c:when>
											<c:otherwise>

												<c:choose>
													<c:when test="${i eq 1}">
														<span class="fw-semibold daySelected" style="cursor:pointer"><c:out value="${j * 7 + i - week + 1}"/></span>
													</c:when>
													<c:when test="${i eq 7}">
														<span class="fw-semibold daySelected" style="cursor:pointer"><c:out value="${j * 7 + i - week + 1}"/></span>
													</c:when>
													<c:otherwise>
														<span class="fw-semibold daySelected" style="cursor:pointer"><c:out value="${j * 7 + i - week + 1}"/></span>
													</c:otherwise>
												</c:choose>
											
											</c:otherwise>
										</c:choose>
									
									
										<%--
										<c:choose>
											<c:when test="${i eq 1}">
												<strong class="text-danger"><c:out value="${j * 7 + i - week + 1}"/></strong>
											</c:when>
											<c:when test="${i eq 7}">
												<strong class="text-primary"><c:out value="${j * 7 + i - week + 1}"/></strong>
											</c:when>
											<c:otherwise>
												<c:out value="${j * 7 + i - week + 1}"/>
											</c:otherwise>
										</c:choose>
										 --%>
									</c:if>
								</td>
							</c:forEach>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	