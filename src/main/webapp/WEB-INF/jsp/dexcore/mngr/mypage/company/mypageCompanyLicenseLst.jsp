<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">보유면허 목록</span>
		<c:if test="${userSel.approval ne '02'}">
			<button type="button" name="reg" class="btn bg-dark text-white py-1">보유 면허 등록</button>
		</c:if>
	</div>
	<div class="card-body p-2">


		<div class="table-responsive">
			<form id="frm2" name="frm2" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="18%" />
						<col width="18%" />
						<col width="12%" />
						<col width="10%" />
						<col width="15%" />
						<col width="*" />
						<c:if test="${userSel.approval ne '02'}">
							<col width="10%" />
						</c:if>
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>번호</th>
							<th>업종명</th>
							<th>주력분야</th>
							<th>등록번호</th>
							<th>등록일자</th>
							<th>발행기관</th>
							<th>사본파일</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyLicenseLst}">
								<c:forEach items="${userCompanyLicenseLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyLicenseLst) - (status.count-1)}</td>
										<td>${item.business}</td>
										<td>${item.mainField}</td>
										<td>${item.registerNumber}</td>
										<td>${item.registerDate}</td>
										<td>${item.issuingInstitution}</td>
										<td>
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item2" varStatus="status2">
														<c:if test="${item.linkId eq item2.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item2.linkId}" />
																	<input type="hidden" name="fileSn" value="${item2.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
										<c:if test="${userSel.approval ne '02'}">
											<td>
												<input type="hidden" name="code" value="${item.code}" />
												<button type="button" name="edit" class="btn btn-dark border-dark">편집</button>
												<button type="button" name="del" class="btn btn-outline-dark bg-danger text-white">삭제</button>
											</td>
										</c:if>
									</tr>
								</c:forEach>
							</c:when>
							<c:otherwise>
								<c:choose>
									<c:when test="${userSel.approval ne '02'}">
										<td colspan="8" class="text-center no-ctgr">보유면허(공사) 정보가 없습니다</td>
									</c:when>
									<c:otherwise>
										<td colspan="7" class="text-center no-ctgr">보유면허(공사) 정보가 없습니다</td>
									</c:otherwise>
								</c:choose>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</form>
		</div>	

	
	</div>
</div>
		
<div class="row mb-1">
	<div class="col-12 text-start">
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn bg-dark text-white">마이페이지</a>
	</div>
</div>



<div id="modal-license" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">보유면허(공사)</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">업종명</label>
							<input type="text" name="business" maxlength="50" autocomplete="off" class="form-control maxlength-badge-position" title="업종명" placeholder="업종명" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">주력분야</label>
							<input type="text" name="mainField" maxlength="50" autocomplete="off" class="form-control maxlength-badge-position" title="주력분야" placeholder="주력분야" />
						</div>
					</div>

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">등록번호</label>
							<input type="text" name="registerNumber" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="등록번호" placeholder="등록번호" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">등록일자</label>
							<div class="input-group">
								<input type="text" name="registerDate" min="10" maxlength="10" class="form-control bg-light start" autocomplete="off" title="등록일자" placeholder="등록일자" readonly="readonly" />
								<button type="button" name="calendar" class="btn btn-light bg-white registerDate"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">발행기관</label>
							<input type="text" name="issuingInstitution" maxlength="50" autocomplete="off" class="form-control maxlength-badge-position" title="발행기관" placeholder="발행기관" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">
							<div class="d-flex justify-content-between">
								<label class="form-label mb-0">사본 파일</label>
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
							<input type="file" name="files" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
		
							<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
								<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
							</div>
		
							<ul class="file-upload-list list-group list-group-bordered mt-1 mb-0" style="display:none"></ul>
							<div id="file-delete-list"></div>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="save" class="btn btn-dark">저장</button>
					<button type="button" name="close" class="btn btn-light close">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>

