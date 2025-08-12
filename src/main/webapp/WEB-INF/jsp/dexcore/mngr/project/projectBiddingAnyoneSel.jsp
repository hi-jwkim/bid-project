<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>

<c:import url="/project/bidding/info.do">
	<c:param name="projectNo"	value="${param.projectNo}" />
	<c:param name="bidNo"		value="${param.bidNo}" />
	<c:param name="mnId"		value="${param.mnId}" />
</c:import>