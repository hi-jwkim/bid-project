<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">인증 및 기타 목록</span>
		<c:if test="${userSel.approval ne '02'}">
			<button type="button" name="reg" class="btn bg-dark text-white py-1">인증 및 기타 등록</button>
		</c:if>
	</div>
	<div class="card-body p-2">
		<div class="table-responsive">
			<form id="frm2" name="frm2" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="10%" />
						<col width="*" />
						<col width="15%" />
						<col width="15%" />
						<col width="10%" />
						<c:if test="${userSel.approval ne '02'}">
							<col width="5%" />
						</c:if>
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>번호</th>
							<th>인증번호</th>
							<th>인증명</th>
							<th>인증기관</th>
							<th>인증일</th>
							<th>사본파일</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyCertifiedLst}">
								<c:forEach items="${userCompanyCertifiedLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyCertifiedLst) - (status.count-1)}</td>
										<td>${item.certifiedNumber}</td>
										<td>${item.certifiedName}</td>
										<td>${item.certifiedOrgan}</td>
										<td>${item.certifiedDate}</td>
										<td>
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item2" varStatus="status2">
														<c:if test="${item.linkId eq item2.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item2.lfile}"></i>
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
										<td colspan="9" class="text-center">인증 및 기타 정보가 없습니다</td>
									</c:when>
									<c:otherwise>
										<td colspan="8" class="text-center">인증 및 기타 정보가 없습니다</td>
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

<div id="modal-certified" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">인증 및 기타</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">인증번호</label>
							<input type="text" name="certifiedNumber" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="인증번호" placeholder="인증번호" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">인증기관</label>
							<input type="text" name="certifiedOrgan" maxlength="40" class="form-control maxlength-badge-position" autocomplete="off" title="인증기관" placeholder="인증기관" />
						</div>
					</div>				

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">인증명</label>
							<input type="text" name="certifiedName" maxlength="40" class="form-control maxlength-badge-position" autocomplete="off" title="인증명" placeholder="인증명" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">인증일</label>
							<div class="input-group">
								<input type="text" name="certifiedDate" min="10" maxlength="10" class="form-control bg-light start" autocomplete="off" title="인증일" placeholder="인증일" readonly="readonly" />
								<button type="button" name="calendar" class="btn btn-light bg-white certifiedDate"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">

							<div class="d-flex justify-content-between">
								<label class="form-label mb-0">인증서 사본</label>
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

