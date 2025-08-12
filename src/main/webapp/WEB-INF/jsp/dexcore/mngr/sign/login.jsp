<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />
<c:set var="authYn" value="N" />

<script>
	<c:if test="${user ne 'anonymousUser'}">
		<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
			<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
				<c:choose>
					<c:when test="${item eq 'GUEST'}">
						document.location = "/mypage/company/info.do?mnId=09ceda90-41ca-42aa-b656-32110ae08cf6";
					</c:when>
					<c:otherwise>
						document.location = "/main/main.do?mnId=4790960b-be7d-4ff1-888d-79edc8e09ba3";
					</c:otherwise>
				</c:choose>
			</c:forEach>
		</c:if>
	</c:if>
</script>
<!-- Login form -->


<form id="frm" name="frm" action="/sign/login.do" method="post" class="login-form" onsubmit="return false;">
	<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
	<div class="card mb-0">
		<div class="card-body">
		
			<div class="text-center my-3">
				<div class="d-inline-flex align-items-center justify-content-center mb-3 mt-2">
					<img src="/images/htenc/htenc_logo_blue.png" width="70%" height="70%"/>
				</div>
				<h1 class="mb-0" style="letter-spacing: 2px; font-weight: 400;color: #006699">전자입찰시스템</h1>
			</div>
			
			<div class="mb-2">
				<div class="d-flex justify-content-between align-items-center">
					<label class="form-label loginGubun">사업자 번호</label>
					<div>
						<div class="form-check form-check-inline mx-0 d-flex align-items-center">
							<input type="checkbox" name="staff" value="Y" id="staff" style="margin-top:1px;"/>
							<label class="form-check-label" for="staff"><small class="ms-1">임직원</small></label>
						</div>					
					</div>
				</div>
				<div class="form-control-feedback form-control-feedback-start">
					<input type="text" name="user" class="form-control" title="사업자 번호" placeholder="사업자 번호" autocomplete="off" />
					<input type="hidden" name="userId" />
					<div class="form-control-feedback-icon">
						<i class="ph-user-circle text-muted"></i>
					</div>
				</div>
			</div>

			<div class="mb-2">
				<label class="form-label">비밀번호</label>
				<div class="form-control-feedback form-control-feedback-start">
					<input type="password" name="passwd" title="비밀번호" class="form-control" placeholder="비밀번호" autocomplete="off" />
					<div class="form-control-feedback-icon">
						<i class="ph-lock text-muted"></i>
					</div>
				</div>
			</div>

			<div class="mb-2">
				<button type="submit" id="login" class="btn bg-dark text-white w-100">로그인</button>
<!-- 				<button type="button" id="json" class="btn bg-dark text-white w-100 mt-4">JSON</button> -->
			</div>

			<div class="d-flex align-items-center">
				<a href="/sign/passwordUpd.do" class="">비밀번호 찾기</a>
				<a href="/sign/register/form.do" class="ms-auto">협력업체 등록</a>
			</div>

		</div>
	</div>
</form>
<!-- /login form -->

