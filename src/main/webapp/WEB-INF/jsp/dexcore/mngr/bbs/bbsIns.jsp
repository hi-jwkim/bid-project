<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<sec:authentication var="user" property="principal" />

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder">공지사항 작성</span>
	</div>
	<div class="card-body p-2">

		<form id="frm1" name="frm1" method="post" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="tbl" value="${param.tbl}" /> 

			<div class="row">
				<div class="col-12 pb-2">
					<label class="form-label mb-0">제목</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="title" maxlength="50" class="form-control maxlength-badge-position" autocomplete="off" title="제목" />
				</div>
			</div>

			<div class="row">
				
				<div class="col-md pb-2">
					<label class="form-label mb-0">작성자</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="userName" value="${user.getUserInfoVO().usernm}" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="작성자" />
				</div>
			</div>				

			<div class="row">
				<div class="col-12 pb-0">
					<label class="form-label mb-0">내용</label>
					<textarea name="detail" class="form-control" rows="5" title="내용"></textarea>
				</div>
			</div>

			<c:if test="${bbsTblSel.pdsYn eq 'Y'}">

				<div class="row">
					<div class="col-12 file-upload pt-2">
						<div class="d-flex justify-content-between">
							<label class="form-label mb-0">첨부파일</label>
							<small class="text-muted">
								<c:choose>
									<c:when test="${not empty bbsTblSel.pdsFileType}">파일 확장자는 <strong>${bbsTblSel.pdsFileType}</strong> 등만 업로드 가능합니다.</c:when>
									<c:otherwise>zip 파일만 업로드만 가능합니다.</c:otherwise>					
								</c:choose>
							</small>
						</div>
						<input type="hidden" name="frmName" value="frm1" />
						<input type="hidden" name="gubun" value="01" disabled="disabled" />
						<input type="hidden" name="uploadType" value="01" disabled="disabled" />
						<input type="hidden" name="inflowType" value="01" disabled="disabled" />
						<input type="hidden" name="fileExt" value="${bbsTblSel.pdsFileType}" disabled="disabled" />
						<input type="hidden" name="fileSize" value="${bbsTblSel.pdsFileSize}" disabled="disabled" />
						<input type="file" name="files" class="form-control fileUpload" accept="${bbsTblSel.pdsFileType}" />

						<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
							<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
						</div>

						<ul class="file-upload-list list-group list-group-bordered display-none mt-2"></ul>
	
					</div>
				</div>

			</c:if>


		</form>
		
	</div>
</div>

<div class="row my-3 d-flex justify-content-center">
	<div class="col-3 d-flex justify-content-around">
		<button type="button" name="ins" class="btn btn-dark hte-button-100">저장</button>
		<a class="btn btn-light hte-button-100"
		   href="/bbs/lst.do?tbl=${param.tbl}&amp;mnId=${param.mnId}
			<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
			<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
			<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		>
			취소
		</a>
	</div>
</div>
