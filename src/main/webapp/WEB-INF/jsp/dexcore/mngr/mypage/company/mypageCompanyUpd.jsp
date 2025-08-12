<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">협력업체 편집</span>
	</div>
	<div class="card-body p-2">
	
		<form id="frm1" name="frm1">
			<input type="hidden" name="mnId" value="${param.mnId}" />

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">회사명(국문)</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="companyKor" value="${userCompanySel.companyKor}" maxlength="50" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="회사명(국문)" min="2" placeholder="회사명(국문)" />
				</div>
				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">회사명(영문)</label>
					<input type="text" name="companyEng" value="${userCompanySel.companyEng}" maxlength="100" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="회사명(영문)" min="2" placeholder="회사명(영문)" />
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">사업자 번호</label><strong class="text-danger ps-1">*</strong>
					<input name="userId"type="text" value="${userSel.userId}" class="form-control border-slate-300 text-dark" readonly="readonly" title="사업자번호" disabled="disabled" placeholder="사업자번호" />
				</div>
				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">법인등록번호 / 주민등록번호</label>
					<input type="text" name="cssn" value="${userCompanySel.cssn}" maxlength="20" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="법인 번호 / 개인 사업자 번호" placeholder="법인-법인등록번호, 개인-주민등록번호" />
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">대표자명</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="ceo" value="${userCompanySel.ceo}" maxlength="10" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="대표자명" min="2" placeholder="대표자명" />
				</div>
				<div class="col-md-6 col-12 ps-md-0 ps-2 pb-md-2 pb-2">
					<label class="form-label mb-0">업체 종류(국내/외)</label><strong class="text-danger ps-1">*</strong>
					<div class="pt-2 ps-2">
						${code:codeCheckboxTagStyle1('USER',codeLst,'companyType','form-check-input form-check-input-dark','','COMPANY_TYPE',userCompanySel.companyType,'')}
						<div class="form-check form-check-inline">
							<input type="checkbox" name="companyForegin" value="Y" id="companyForegin" class="form-check-input form-check-input-dark" <c:if test="${userCompanySel.companyForegin eq 'Y'}">checked="checked"</c:if> /> 
							<label class="form-check-label" for="companyForegin">국외</label>
						</div>
					</div>
				</div>
			</div>				

			<div class="row">
				<div class="col-12 file-upload ps-2 ps-md-2 pe-2 pb-md-2 pb-2">

					<div class="d-flex justify-content-between">
						<div>
							<label class="form-label mb-0">사업자 등록증 사본</label><strong class="text-danger ps-1">*</strong>
						</div>
						<small class="text-muted">
							<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
						</small>
					</div>
					<input type="hidden" name="frmName" value="frm1" />
					<input type="hidden" name="gubun" value="00" disabled="disabled" />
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
								<c:if test="${item.gubun eq '00'}">
									<li class="list-group-item d-flex justify-content-between align-items-center" style="line-height: 22px;padding: 8px 14px;">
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

			<div class="row">
				<div class="col-md-3 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">결제 은행</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="paymentBank" value="${userCompanySel.paymentBank}" min="2" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="결제은행" title="결제은행" />
				</div>
				<div class="col-md-3 col-6 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-2 pb-2">
					<label class="form-label mb-0">예금자</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="paymentDepositor" value="${userCompanySel.paymentDepositor}" min="2" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="결제예금자" placeholder="예금자" />
				</div>
				<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
					<label class="form-label mb-0">계좌번호</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="paymentNumber" value="${userCompanySel.paymentNumber}" min="2" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="결제계좌번호" placeholder="계좌번호" />
				</div>
			</div>

			<div class="row">
				<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-2 pb-2">

					<div class="d-flex justify-content-between">
						<div>
							<label class="form-label mb-0">통장사본</label><strong id="fileUploadRow" class="text-danger ps-1">*</strong>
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
<%--						<input type="file" name="files" id="filesBank" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />--%>
					<c:set var="has01" value="false" scope="page" />
					<c:forEach items="${fileLst}" var="item">
						<!-- 만약 item.gubun이 '00' 또는 '02'~'09'가 아니라면 체크 -->
						<c:if test="${item.gubun ne '00' and item.gubun ne '02' and item.gubun ne '03' and
							   item.gubun ne '04' and item.gubun ne '05' and item.gubun ne '06' and
							   item.gubun ne '07' and item.gubun ne '08' and item.gubun ne '09'}">
							<c:if test="${item.gubun eq '01'}">
								<c:set var="has01" value="true" scope="page" />
							</c:if>
						</c:if>
					</c:forEach>


					<c:choose>
						<c:when test="${has01 == false}">
							<input type="file" name="files" id="filesBank" class="form-control fileUpload" accept="${propFileUploadExts}" />
						</c:when>
						<c:otherwise>
							<input type="file" name="files" id="filesBank" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
						</c:otherwise>
					</c:choose>

					<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
						<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
					</div>

					<ul id="fileBank" class="file-upload-list list-group list-group-bordered mt-0 mb-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>">
						<c:if test="${not empty fileLst}">
							<c:forEach items="${fileLst}" var="item" varStatus="status">
								<c:if test="${item.gubun eq '01'}">
									<li class="list-group-item d-flex justify-content-between align-items-center" style="line-height: 22px;padding: 8px 14px;">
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

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">대표 번호</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="tel" value="${userCompanySel.tel}" min="2" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="대표번호" placeholder="대표번호" />
				</div>
				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">대표 이메일</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="email" value="${userCompanySel.email}" min="2" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="이메일" placeholder="이메일" />
				</div>
			</div>				

			<div class="row">
				<div id="postSearchRow" class="col-md-3 pe-md-1 pb-md-0 pb-2">
					<label class="form-label mb-0">우편번호</label><strong class="text-danger ps-1">*</strong>
					<div class="input-group">
		            	<input type="text" name="post" value="${userCompanySel.post}" maxlength="6" class="form-control bg-light" readonly="readonly" autocomplete="off" title="우편번호" placeholder="우편번호" />
						<button type="button" name="postSearch" class="input-group-text bg-dark text-white border-secondary">우편번호 조회</button>
					</div>
				</div>
				<div id="addressRow" class="col-md-5 ps-md-0 pe-md-1 pb-md-0 pb-2">
					<label class="form-label mb-0">주소</label><strong class="text-danger ps-1">*</strong>
					<input type="text" name="address" value="${userCompanySel.address}" maxlength="70" class="form-control bg-light" readonly="readonly" autocomplete="off" title="주소" placeholder="주소" />
				</div>
				<div id="addressModRow" class="col-md-4 ps-md-0 pb-md-0 pb-0">
					<label id="addressModLabel" class="form-label mb-0">나머지 주소</label>
					<input type="text" id="addressModInput" name="addressMod" value="${userCompanySel.addressMod}" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="나머지 주소" placeholder="나머지 주소" />
				</div>
			</div>

		</form>

	</div>
</div>

<div class="row my-3 d-flex justify-content-center">
	<div class="col-md-3 col-6 d-flex justify-content-around">
		<button type="button" name="upd" class="btn btn-dark hte-button-75">저장</button>
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn btn-light hte-button-75">취소</a>
	</div>
</div>