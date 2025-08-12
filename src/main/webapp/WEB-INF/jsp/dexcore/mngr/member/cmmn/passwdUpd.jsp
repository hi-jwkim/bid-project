<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">비밀번호 변경</span>
	</div>
	<div class="card-body p-2">
		
		<form id="frm1" name="frm1" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="userKey" value="${userSel.userKey}" />

			<div class="row">
				<div class="col-md-6 col-12 pe-md-1 pb-md-0 pb-0">
					<label class="mb-0">비밀번호</label><strong class="text-danger pl-1">*</strong>
					<input type="password" name="passwd" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" placeholder="비밀번호" title="비밀번호" />
					<div class="text-muted pb-md-0 pb-2">
						<small><spring:message code="validate.member.register.message.passwd" /></small>
					</div>
				</div>
				<div class="col-md-6 col-12 ps-md-0 pb-md-0 pb-0">
					<label class="mb-0">비밀번호 확인</label><strong class="text-danger pl-1">*</strong>
					<input type="password" name="passwdRe" maxlength="12" class="form-control maxlength-badge-position mb-1" autocomplete="off" placeholder="비밀번호 확인" title="비밀번호 확인" />
				</div>
			</div>				

		</form>
		
	</div>
</div>

<div class="row my-3 d-flex justify-content-center">
	<div class="col-3 d-flex justify-content-around">
		<button type="button" name="upd" class="btn btn-dark border-grey-800 hte-button-100 me-1">저장</button>
		<a href="/member/user/company/sel.do?userKey=${param.userKey}&amp;mnId=${param.mnId}" class="btn btn-light returnUrl hte-button-100 ms-1">취소</a>
	</div>
</div>