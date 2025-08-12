<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">전자계약 편집</span>
	</div>
	<div class="card-body p-2">

		<form id="frm1" name="frm1">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="projectNo"		value="${projectContractSel.projectNo}" />
			<input type="hidden" name="contractNo"		value="${projectContractSel.contractNo}" />
			<input type="hidden" name="inputGubun"		value="02" />

			<div class="row">
				<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">프로젝트</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="projectNm" value="${projectContractSel.jobName}" class="form-control bg-light" autocomplete="off" title="프로젝트" readonly="readonly" disabled="disabled" placeholder="프로젝트" />
				</div>
			</div>				


<%--
			<div class="row">
				<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약 제목</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="title" value="${projectContractSel.title}" maxlength="70" class="form-control form-control-sm maxlength-badge-position" title="계약 제목" placeholder="계약 제목" />
				</div>
			</div>				
--%>
	
			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약 제목</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="title" value="${projectContractSel.title}" maxlength="70" class="form-control maxlength-badge-position" title="계약 제목" placeholder="계약 제목" />
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">전자수입인지 여부</label><strong class="text-danger ps-1">*</strong>

					<c:choose>
						<c:when test="${projectContractSel.contractOrder eq 0}">
							${code:codeSelectTagStyle1('PROJECT', codeLst,'revenueStamp','form-select','','REVENUE_STAMP',projectContractSel.revenueStamp,'선택')}
						</c:when>
						<c:otherwise>
							${code:codeSelectTagStyle1('PROJECT', codeLst,'revenueStamp','form-select bg-light','disabled=disabled','REVENUE_STAMP',projectContractSel.revenueStamp,'선택')}
						</c:otherwise>
					</c:choose>

				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">업체명</label><strong class="text-danger ps-1">*</strong>
					<input type="hidden" name="cno" value="${projectContractSel.cno}"  />
					<input type="text" name="companyNm" value="${projectContractSel.companyKor}" maxlength="50" class="form-control bg-light" autocomplete="off" title="분류명" readonly="readonly" disabled="disabled" placeholder="업체" />
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약담당자</label><strong class="text-danger ps-1">*</strong>
					<select name="cnoManager" class="form-select">
						<option value="">선택</option>
						<c:forEach items="${userCompanyManagerLst}" var="item" varStatus="status">
							<option value="${item.code}" <c:if test="${projectContractSel.cnoManager eq item.code}">selected</c:if>>${item.userName}</option>
						</c:forEach>		
					</select>
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">PONO</label><strong class="text-danger ps-1">*</strong>
					<c:choose>
						<c:when test="${projectContractSel.contractOrder ne 0}">
							<c:choose>
								<c:when test="${projectContractSel.contractOrder gt 0}">
									<input type="text" value="${projectContractSel.pono}R${projectContractSel.contractOrder}" class="form-control bg-light" readonly="readonly" />
								</c:when>
								<c:otherwise>
									<input type="text" value="${projectContractSel.pono}" class="form-control bg-light" readonly="readonly" />
								</c:otherwise>
							</c:choose>
						</c:when>
						<c:otherwise>
							<input type="text" name="pono" value="${projectContractSel.pono}" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="PONO" placeholder="PONO" />
						</c:otherwise>
					</c:choose>					
				</div>
				<div class="col-md-3 col-12 ps-md-1 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약일</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
						<input type="text" name="contractDay" value="${projectContractSel.contractDay}" min="10" maxlength="10" class="form-control start" autocomplete="off" title="계약일" placeholder="계약일" />
						<button type="button" name="calendar" class="btn btn-light bg-white contractDay"><i class="icon-calendar2 fs-base"></i></button>
					</div>
				</div>
				<div class="col-md-3 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약 종료일</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
						<input type="text" name="contractFinalDay" value="${projectContractSel.contractFinalDay}" min="10" maxlength="10" class="form-control start2" autocomplete="off" title="계약 종료일" placeholder="계약 종료일" />
						<button type="button" name="calendar" class="btn btn-light bg-white contractFinalDay"><i class="icon-calendar2 fs-base"></i></button>
					</div>
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">계약금</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="downPayment" value="<fmt:formatNumber value="${projectContractSel.downPayment}" type="number"/>" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="계약금" placeholder="계약금" />
				</div>
				<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
					<label class="form-label fw-bold mb-0">화폐 단위</label><strong class="text-danger ps-1">*</strong>
					${code:codeSelectTagStyle1('PROJECT', codeLst,'monetaryUnit','form-select','','MONETARY_UNIT',projectContractSel.monetaryUnit,'')}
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
					<input type="file" name="files" id="filesCompany" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />

					<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
						<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
					</div>

					<ul id="fileCompany" class="file-upload-list list-group list-group-bordered mt-0 mb-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>">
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
					<div id="file-delete-list"></div>					

				</div>
			</div>				

		</form>
	
	</div>
</div>

<div class="row my-3 d-flex justify-content-center">
	<div class="col-3 d-flex justify-content-around align-items-center">
		<button type="button" name="ins" class="btn btn-dark hte-button-100">저장</button>
		<a class="btn btn-light hte-button-100"
		   href="/project/contract/lst.do?mnId=${param.mnId}
			<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
			<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
			<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
			<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
			<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		>
			취소
		</a>
	</div>
</div>
	

	
	
	
	
	
	
	
	
	
	
	
<div id="modal-project" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-full">
		<div class="modal-content">

			<form id="frm2" name="frm2">
				<input type="hidden" name="mnId" value="${param.mnId}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">프로젝트</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-3 col-4 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">프로젝트 시작일</label>
							<div class="input-group">
								<input type="text" name="jobSd" value="${param.jobSd}" min="10" maxlength="10" class="form-control" autocomplete="off" title="프로젝트 시작일" placeholder="프로젝트 시작일 ex) 2023-01-01"/>
								<button type="button" name="calendar" class="btn btn-light bg-white start2"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
						<div class="col-md-3 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">프로젝트 종료일</label>
							<div class="input-group">
								<input type="text" name="jobEd" value="${param.jobEd}" min="10" maxlength="10" class="form-control" autocomplete="off" title="프로젝트 종료일" placeholder="프로젝트 종료일 ex) 2023-01-01"/>
								<button type="button" name="calendar" class="btn btn-light bg-white end2"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
						<div class="col-md-2 col-4 ps-md-0 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색</label>
							<select name="schKeyWord" class="form-select">
								<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트명</option>
								<option value="jobNo" <c:if test="${param.schKeyWord eq 'jobNo'}">selected</c:if>>프로젝트 번호</option>
								<option value="orderCompName" <c:if test="${param.schKeyWord eq 'orderCompName'}">selected</c:if>>발주처명</option>
								<option value="jobPmName" <c:if test="${param.schKeyWord eq 'jobPmName'}">selected</c:if>>PM명</option>
							</select>
						</div>
						<div class="col-md-3 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색어</label>
							<input type="text" name="schKeyValue" value="${param.schKeyValue}" min="2" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="검색어" />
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
							<select name="schKeyWord" class="form-select">
								<option value="companyKor" <c:if test="${param.schKeyWord eq 'companyKor'}">selected</c:if>>회사명(국문)</option>
								<option value="companyEng" <c:if test="${param.schKeyWord eq 'companyEng'}">selected</c:if>>회사명(영문)</option>
								<option value="userId" <c:if test="${param.schKeyWord eq 'userId'}">selected</c:if>>사업자 번호</option>
								<option value="ceo" <c:if test="${param.schKeyWord eq 'ceo'}">selected</c:if>>대표자명</option>
							</select>
						</div>
						<div class="col-md-7 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색어</label>
							<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="검색어" />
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
				<div class="modal-footer bg-white d-flex justify-content-between align-items-center p-1">
					<span></span>
					<button type="button" name="selected" class="btn btn-dark">선택</button>
				</div>
			</form>
		</div>
	</div>
</div>
