<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/XssTaglib.tld"			prefix="xss" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder">게시물 편집</span>
	</div>
	<div class="card-body p-2">

		<form id="frm1" name="frm1" method="post">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="tbl" value="${bbsSel.tbl}" /> 
			<input type="hidden" name="code" value="${bbsSel.code}" /> 

			<div class="row">
				<div class="col-12 pb-2">
					<label class="form-label mb-0">제목</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="title" value="${bbsSel.title}" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="제목" />
				</div>
			</div>

			<div class="row">
				<div class="col-md pb-2">
					<label class="form-label mb-0">작성자</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="userName" value="${bbsSel.userName}" maxlength="25" class="form-control maxlength-badge-position" autocomplete="off" title="작성자" />
				</div>
			</div>

			<div class="row">
				<div class="col-12 pb-0">
					<label class="form-label mb-0">내용</label>
					<textarea name="detail" class="form-control" rows="5" title="내용">${xss:unescape(bbsSel.detail)}</textarea>
				</div>
			</div>

			<c:if test="${bbsTblSel.pdsYn eq 'Y'}">
				<div class="row">
					<div class="col-12 pt-2 file-upload">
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

						<ul class="file-upload-list list-group list-group-bordered mt-2 mb-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>">
							<c:if test="${not empty fileLst}">
								<c:forEach items="${fileLst}" var="item" varStatus="status">
									<c:if test="${item.gubun eq '01'}">
										<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2">									
											<input type="hidden" name="arrTempFileSn" value="${item.fileSn}" />
											<input type="hidden" name="arrFileSn" value="${item.fileSn}" />
											<input type="hidden" name="arrTitle" value=" " />
											<input type="hidden" name="arrNote" value=" " />
											${item.lfile}
											<a class="trash" style="cursor:pointer">
			    								<i class="icon-bin trash text-danger"></i>
											</a>
										</li>
									</c:if>
								</c:forEach>
							</c:if>
						</ul>
					</div>
				</div>
			</c:if>
			<div id="file-delete-list"></div>
		</form>
		
	</div>
</div>

<div class="row">
	<div class="col-12 d-flex justify-content-end align-items-center">
		<button type="button" name="upd" class="btn btn-dark hte-button-75 me-1">저장</button>
		<a href="/bbs/sel.do?tbl=${param.tbl}&amp;code=${param.code}&amp;mnId=${param.mnId}
					<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
					<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
					<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		   class="btn btn-light hte-button-75 ms-1">취소</a>
	</div>
</div>