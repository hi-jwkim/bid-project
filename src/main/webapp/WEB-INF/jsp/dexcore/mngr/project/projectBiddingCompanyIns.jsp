<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"					prefix="file" %>
<sec:authentication var="user" property="principal" />

<c:import url="/project/bidding/info.do">
	<c:param name="projectNo"	value="${param.projectNo}" />
	<c:param name="bidNo"		value="${param.bidNo}" />
	<c:param name="mnId"		value="${param.mnId}" />
</c:import>

<c:choose>
	<c:when test="${salesGubunCnt eq 0}">
		<%--//////////////////////////////////////////////////////
			영업이 없을 경우 START
		//////////////////////////////////////////////////////--%>

		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2">
				<div class="d-flex justify-content-between align-items-center">
					<span class="mb-0 fw-bolder fs-lg">입찰 참여 제한</span>
					<span></span>
				</div>
			</div>
			<div class="card-body px-md-2 px-2 pt-md-2 pt-2 pb-md-1 pb-0">

				<div class="py-2 px-2 text-center">
					<span>입찰 참여시 최소한 1명의 영업담당자가 있어야 합니다. 영업담당자 등록 후 참여해주세요.</span>
				</div>

			</div>
		</div>	

		<%--//////////////////////////////////////////////////////
			영업이 없을 경우 END
		//////////////////////////////////////////////////////--%>
	
	</c:when>
	<c:otherwise>
	
	
		<c:choose>
		 	<c:when test="${projectBidSel.bidIsWithinRange eq 'P'}">
				<%--//////////////////////////////////////////////////////
					입찰 기간 전, Start
				//////////////////////////////////////////////////////--%>

				<div class="border p-2 rounded" style="background:#ffffff">
					<div class="py-2 px-2 text-center">
						<span>입찰 기간 전에는 입찰에 참여할 수 없습니다.</span>
					</div>
				</div>
	
				<%--//////////////////////////////////////////////////////
					입찰 기간 전, END
				//////////////////////////////////////////////////////--%>
			</c:when>
			<c:otherwise>	

				<c:choose>
					<c:when test="${projectBidSel.bidTbeYn eq 'Y'}">
			
						<%@ include file="projectBiddingCompanyTbeIns.jsp" %>
			
					</c:when>
					<c:otherwise>
			
						<%@ include file="projectBiddingCompanyTbeNoIns.jsp" %>
			
					</c:otherwise>
				</c:choose>
	

			</c:otherwise>		
		</c:choose>	
		
	</c:otherwise>
</c:choose>




<%-- </c:if> --%>




<div id="modal-estimate" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-xl modal-dialog-centered">
		<div class="modal-content">

			<form id="frm3" name="frm3" onsubmit="return false;">
				<input type="hidden" name="mnId"			value="${param.mnId}" />
				<input type="hidden" name="projectNo"		value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo"			value="${projectBidSel.bidNo}" />
				<input type="hidden" name="bidOrder"		value="${projectBidSel.bidOrder}" />
				<input type="hidden" name="estimateOrder"	value="${projectBidSel.estimateOrder}" />
				<input type="hidden" name="cnoManagerCode" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">
						<c:choose>
							<c:when test="${projectBidSel.bidState eq 'FE'}">최종견적서 제출</c:when>
							<c:when test="${projectBidSel.bidState eq 'RE'}">TBE ${projectBidSel.bidOrder}차 견적서 제출</c:when>
							<c:otherwise>입찰 참여</c:otherwise>
						</c:choose>					
					</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				
				<div class="modal-body p-2">

					<div class="row pb-1">
						<div class="col-6 ps-md-2 ps-2 pb-md-0 pb-2">
							<label class="form-label fw-bold mb-0">입찰 금액</label>
							<strong class="text-danger ps-1">*</strong>
							<input type="text" name="bidMoney" maxlength="15" autocomplete="off" class="form-control maxlength-badge-position" title="입찰금액" placeholder="입찰금액" />
						</div>
						<div class="col-6 ps-md-2 ps-2 pb-md-0 pb-2">
							<label class="form-label fw-bold mb-0">영업담당자</label>
							<strong class="text-danger ps-1">*</strong>

							<select id='cno-manager-list' class="form-select">
							</select>
						</div>
					</div>

					<div class="row pb-1">
						<div class="col-12 pe-md-2 pe-2 pb-md-0 pb-0">
							<div class="d-flex justify-content-between">
								<div>
									<label class="form-label fw-bold mb-0">견적서(price)</label>
									<strong class="text-danger ps-1">*</strong>
								</div>
								<small class="text-muted">
									<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
								</small>
							</div>
							<input type="hidden" name="frmName" value="frm3" />
							<input type="hidden" name="gubun" value="02" disabled="disabled" />
							<input type="hidden" name="uploadType" value="01" disabled="disabled" />
							<input type="hidden" name="inflowType" value="01" disabled="disabled" />
							<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
							<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
							<input type="file" name="files" id="file1" class="form-control fileUpload" accept="${propFileUploadExts}" />
		
							<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
								<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
							</div>
		
							<ul id="files1" class="file-upload-list list-group list-group-bordered mt-0 mb-0"></ul>
						</div>
					</div>

					<c:if test="${projectBidSel.bidTbeYn eq 'Y' && empty projectBidSel.estimateOrder}">
						<div class="row">
							<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-1 pb-0">
								<div class="d-flex justify-content-between">
									<div>
										<label class="form-label fw-bold mb-0">금액이 없는 견적서(unprice)</label>
										<strong class="text-danger ps-1">*</strong>
									</div>
									<small class="text-muted">
										<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
									</small>
								</div>
								<input type="hidden" name="frmName" value="frm3" />
								<input type="hidden" name="gubun" value="03" disabled="disabled" />
								<input type="hidden" name="uploadType" value="01" disabled="disabled" />
								<input type="hidden" name="inflowType" value="01" disabled="disabled" />
								<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
								<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
								<input type="file" name="files" id="file2" class="form-control fileUpload" accept="${propFileUploadExts}" />
			
								<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
									<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
								</div>
			
								<ul id="files2" class="file-upload-list list-group list-group-bordered mt-0 mb-0"></ul>
								<div id="file-delete-list"></div>
							</div>
						</div>
					</c:if>				

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="estimateRequest" class="btn bg-primary text-white">견적서 제출</button>
					<button type="button" name="close" class="btn btn-light">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>