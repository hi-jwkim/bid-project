<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<%@ taglib uri="/WEB-INF/tlds/SecurityTaglib.tld"				prefix="security" %>
<%
	String ipAddress = request.getRemoteAddr();
%>
<c:set var="userIp" value="<%=ipAddress %>" />
<form name="frm" id="frm" action="/sign/login.do" method="post">
	<input type="hidden" name="userId" value="${param.userId}@_@staff@_@sso@_@${security:md5(userIp)}" /> 
	<input type="hidden" name="passwd" value="${param.userId}" />
</form>