<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"	prefix="c" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"		prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"		prefix="file" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">전자계약 등록</span>
	</div>
	<div class="card-body p-2">

		<%
			String mainProjectJno = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectJno")));
			String mainProjectNm = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectNm")));
		%>
		<c:set var="mainProjectJno" value="${mainProjectJno}" />
		<c:set var="mainProjectNm" value="${mainProjectNm}" />

		<form id="frm1" name="frm1">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="projectNo" <c:if test="${not empty mainProjectJno}">value="${mainProjectJno}"</c:if> />
			<input type="hidden" name="inputGubun" value="02" />

			<div class="row">
				<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">프로젝트</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
						<input type="text" name="projectNm" <c:if test="${not empty mainProjectJno}">value="${mainProjectNm}"</c:if> maxlength="50" class="form-control fs-base  bg-light" autocomplete="off" title="프로젝트" readonly="readonly" disabled="disabled" placeholder="프로젝트" />
						<button type="button" name="projectSearch" class="input-group-text bg-dark text-white border-secondary">프로젝트 찾기</button>
					</div>
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약 제목</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="title" maxlength="70" class="form-control  maxlength-badge-position" title="계약 제목" placeholder="계약 제목" />
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">전자수입인지 여부</label><strong class="text-danger ps-1">*</strong>
					${code:codeSelectTagStyle1('PROJECT', codeLst,'revenueStamp','form-select ','','REVENUE_STAMP','','선택')}
				</div>
			</div>				
 
			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">업체명</label><strong class="text-danger ps-1">*</strong>
					<input type="hidden" name="cno" />
					<input type="hidden" name="userKey" />
					<div class="input-group">
						<input type="text" name="companyNm" maxlength="50" class="form-control bg-light fs-base" autocomplete="off" title="업체" readonly="readonly" disabled="disabled" placeholder="업체" />
						<button type="button" name="companySearch" class="input-group-text bg-dark text-white border-secondary">업체 찾기</button>
					</div>
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약담당자</label><strong class="text-danger ps-1">*</strong>
					<select name="cnoManager" class="form-select  disabled" disabled="disabled"></select>
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">PONO</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="pono" maxlength="30" class="form-control  maxlength-badge-position" autocomplete="off" title="PONO" placeholder="PONO" />
				</div>
				<div class="col-md-3 col-12 ps-md-1 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약일</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
						<input type="text" name="contractDay" min="10" maxlength="10" class="form-control start fs-base" autocomplete="off" title="계약일" placeholder="계약일" readonly="readonly" />
						<button type="button" name="calendar" class="btn btn-light bg-white contractDay"><i class="icon-calendar2 fs-base"></i></button>
					</div>
				</div>
				<div class="col-md-3 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약 종료일</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
						<input type="text" name="contractFinalDay" min="10" maxlength="10" class="form-control start2 fs-base" autocomplete="off" title="계약 종료일" placeholder="계약 종료일" readonly="readonly" />
						<button type="button" name="calendar" class="btn btn-light bg-white contractFinalDay"><i class="icon-calendar2 fs-base"></i></button>
					</div>
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약금</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="downPayment" maxlength="20" class="form-control  maxlength-badge-position" autocomplete="off" title="계약금" placeholder="계약금" />
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">화폐 단위</label><strong class="text-danger ps-1">*</strong>
					${code:codeSelectTagStyle1('PROJECT', codeLst,'monetaryUnit','form-select ','','MONETARY_UNIT','KRW','')}
				</div>
			</div>				

			<div class="row">
				<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
					<div class="d-flex justify-content-between">
						<div>
							<label class="form-label fw-bold mb-0">계약서(PDF)</label><strong class="text-danger ps-1">*</strong>
						</div>
						<small class="text-muted">
							<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
						</small>
					</div>
					<input type="hidden" name="frmName" value="frm1" />
					<input type="hidden" name="gubun" value="01" disabled="disabled" />
					<input type="hidden" name="uploadType" value="01" disabled="disabled" />
					<input type="hidden" name="inflowType" value="01" disabled="disabled" />
					<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
					<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
					<input type="hidden" name="fileMultiUpload" value="N" />
					<input type="file" name="files" id="filesContract" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
					<div class="progress mt-1 mb-3" style="display:none; height: 1.375rem;">
						<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
					</div>
					<ul id="fileContract" class="file-upload-list list-group list-group-bordered display-none mt-1"></ul>
				</div>
			</div>				

		</form>
	
	</div>
</div>

<div class="row mb-5 d-flex justify-content-center">
	<div class="col-3 d-flex justify-content-between">
		<button type="button" name="ins" class="btn btn-primary hte-button-100" >저장</button>
		<a href="javascript:window.history.back()" class="btn btn-light hte-button-100">취소</a>
	</div>
</div>
	

	
	
	
	
	
	
	
	
	
	
	
<div id="modal-project" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-full" style="max-width: 1400px;">
		<div class="modal-content">

			<form id="frm2" name="frm2">
				<input type="hidden" name="mnId" value="${param.mnId}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">프로젝트</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-2 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색</label>
							<select name="schKeyWord" class="form-select ">
								<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트명</option>
								<option value="jobNo" <c:if test="${param.schKeyWord eq 'jobNo'}">selected</c:if>>프로젝트 번호</option>
								<option value="orderCompName" <c:if test="${param.schKeyWord eq 'orderCompName'}">selected</c:if>>발주처</option>
								<option value="jobPmName" <c:if test="${param.schKeyWord eq 'jobPmName'}">selected</c:if>>PM</option>
							</select>
						</div>
						<div class="col-md-3 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색어</label>
							<input type="text" name="schKeyValue" value="${param.schKeyValue}" min="2" maxlength="10" class="form-control " autocomplete="off" title="검색어" placeholder="검색어" />
						</div>
						<div class="col-md-1 col-12 ps-md-0 pb-md-2 pb-2">
							<div>
								<label class="d-none d-md-block mt-0">&nbsp;</label>
								<button type="button" name="search" class="btn btn-dark col-12">검색</button>
							</div>
						</div>
					</div>

					<div id="tableInfo" class="row">
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-between align-items-center p-1">
					<span></span>
					<button type="button" name="close" class="btn btn-dark close">닫기</button>
				</div>
			</form>
		</div>
	</div>
</div>



	
<div id="modal-company" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-xl">
		<div class="modal-content">

			<form id="frm3" name="frm3" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">업체 찾기</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-3 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색</label>
							<select name="schKeyWord" class="form-select ">
								<option value="companyKor" <c:if test="${param.schKeyWord eq 'companyKor'}">selected</c:if>>회사명(국문)</option>
								<option value="companyEng" <c:if test="${param.schKeyWord eq 'companyEng'}">selected</c:if>>회사명(영문)</option>
								<option value="userId" <c:if test="${param.schKeyWord eq 'userId'}">selected</c:if>>사업자 번호</option>
								<option value="ceo" <c:if test="${param.schKeyWord eq 'ceo'}">selected</c:if>>대표자명</option>
							</select>
						</div>
						<div class="col-md-7 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색어</label>
							<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control " autocomplete="off" title="검색어" placeholder="검색어" />
						</div>
						<div class="col-md-2 col-12 ps-md-0 pb-md-2 pb-2">
							<div>
								<label class="d-none d-md-block mt-0">&nbsp;</label>
								<button type="button" name="search" class="btn btn-dark col-12">검색</button>
							</div>
						</div>
					</div>

					<div id="tableInfo" class="row">


					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="selected" class="btn btn-dark hte-button-75 py-1" >선택</button>
				</div>
			</form>
		</div>
	</div>
</div>

