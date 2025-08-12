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

			<div class="row">
				<div class="col-md-6 col-12 pe-md-1 pb-md-0 pb-0">
					<label class="mb-0">비밀번호</label><strong class="text-danger pl-1">*</strong>
					<input type="password" name="passwd" min="8" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요." title="비밀번호" />
				</div>
				<div class="col-md-6 col-12 ps-md-0 pb-md-0 pb-0">
					<label class="mb-0">비밀번호 확인</label><strong class="text-danger pl-1">*</strong>
					<input type="password" name="passwdRe" min="8" maxlength="12" class="form-control maxlength-badge-position mb-1" autocomplete="off" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요." title="비밀번호 확인" />
				</div>
			</div>				

		</form>
		
	</div>
</div>

<div class="row my-3 d-flex justify-content-center">
	<div class="col-3 d-flex justify-content-around">
		<button type="button" name="upd" class="btn btn-dark border-grey-800 hte-button-75">저장</button>
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn btn-light returnUrl hte-button-75">취소</a>
	</div>
</div>