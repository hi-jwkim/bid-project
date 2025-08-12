<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>

<div class="text-center mb-4">
	<c:choose>
		<c:when test="${param.error eq 'loginFailed'}">
			<h1 class="display-2 font-weight-semibold line-height-1 mb-2">loginFailed</h1>
		</c:when>
		<c:when test="${param.error eq 'loginNumberFailed'}">
			<h1 class="display-2 font-weight-semibold line-height-1 mb-2">loginNumberFailed</h1>
		</c:when>
		<c:when test="${param.error eq 'notMatchPasswdFailed'}">
			<h1 class="display-2 font-weight-semibold line-height-1 mb-2">notMatchPasswdFailed</h1>
		</c:when>
		<c:when test="${param.error eq 'notMatchUserFailed'}">
			<h1 class="display-2 font-weight-semibold line-height-1 mb-2">notMatchUserFailed</h1>
		</c:when>
		<c:otherwise>
			<h1 class="display-2 font-weight-semibold line-height-1 mb-2">500</h1>
		</c:otherwise>
	</c:choose>
</div>