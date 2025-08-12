<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(설비)</span>
		<c:if test="${userSel.approval ne '02'}">
			<button type="button" name="reg" class="btn bg-dark text-white hte-button-100 py-1">항목 등록</button>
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
						<col width="15%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="*" />
						<c:if test="${userSel.approval ne '02'}">
							<col width="5%" />
						</c:if>
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>Level 1</th>
							<th>Level 2</th>
							<th>Level 3</th>
							<th>PQ자료첨부</th>
							<th>취급 ITEM MAKER</th>
							<th>주요거래처</th>
							<th>주요납품실적</th>
<%--							<th>PQ자료첨부</th>--%>
							<th>비고</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyFacilitiesLst}">
								<c:forEach items="${userCompanyFacilitiesLst}" var="item" varStatus="status">
									<tr>
									    <c:set var="td_1" />
									    <c:set var="td_2" />
									    <c:set var="td_3" />
									    <c:set var="td_4" />
									    <c:set var="ctgrNm" />
										<c:set var="text" />
									    <c:if test="${not empty handlingItemReverseLst}">
											<c:forEach items="${handlingItemReverseLst}" var="item2" varStatus="status2">
												<c:if test="${item.ctgrId eq item2.ctgrId}">
													<c:set var="text" value="${fn:split(item2.ctgrNmPath,'/')}" />
													<c:set var="ctgrNm" value="${item2.ctgrNm}" />
												</c:if>
											</c:forEach>
										</c:if>
									    <c:forEach var="textValue" items="${text}" varStatus="status3">
											<c:if test="${status3.index eq 1}">
												<c:set var="td_1" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 2}">
												<c:set var="td_2" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 3}">
												<c:set var="td_3" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 4}">
												<c:set var="td_4" value="${textValue}" />
											</c:if>
										</c:forEach>
										<td>
											<c:choose>
												<c:when test="${not empty td_2}">${td_2}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_3}">${td_3}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<input type="hidden" name="ctgrNm" value="${ctgrNm}" />
											<c:choose>
												<c:when test="${not empty td_4}">${td_4}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td class="text-center">
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item3" varStatus="status3">
														<c:if test="${item.linkId eq item3.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item3.linkId}" />
																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
										<td class="text-center">${item.itemMaker}</td>
										<td class="text-center">${item.majorClient}</td>
										<td>${item.majorDelivery}</td>
<%--										<td class="text-center">--%>
<%--											<c:if test="${not empty fileLst}">--%>
<%--												<ul class="list-group" style="list-style: none">--%>
<%--													<c:forEach items="${fileLst}" var="item3" varStatus="status3">--%>
<%--														<c:if test="${item.linkId eq item3.linkId}">--%>
<%--															<li>--%>
<%--																<span>--%>
<%--																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>--%>
<%--																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>--%>
<%--																	<input type="hidden" name="linkId" value="${item3.linkId}" />--%>
<%--																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />--%>
<%--																</span>--%>
<%--															</li>--%>
<%--														</c:if>--%>
<%--													</c:forEach>--%>
<%--												</ul>--%>
<%--											</c:if>												--%>
<%--										</td>--%>
										<td class="text-start">${item.note}</td>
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
										<td colspan="9" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
									</c:when>
									<c:otherwise>
										<td colspan="8" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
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

<div class="row my-1 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn bg-dark text-white hte-button-100">마이페이지</a>
	</div>
</div>

<div id="modal-facilities" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />
				<input type="hidden" name="ctgrId" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(설비) 분류</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">분류명</label>
							<div class="input-group">
								<input type="text" name="ctgrNm" maxlength="50" class="form-control bg-light" autocomplete="off" title="분류명" readonly="readonly" disabled="disabled" placeholder="분류명" />
								<button type="button" name="ctgrIdSearch" class="input-group-text bg-dark text-white border-secondary">항목 선택</button>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">취급 ITEM MAKER</label>
							<input type="text" name="itemMaker" maxlength="100" autocomplete="off" class="form-control maxlength-badge-position" title="취급 ITEM MAKER" placeholder="취급 ITEM MAKER" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">주요거래처</label>
							<input type="text" name="majorClient" maxlength="100" autocomplete="off" class="form-control maxlength-badge-position" title="주요거래처" placeholder="주요거래처" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">주요납품실적</label>
							<input type="text" name="majorDelivery" maxlength="100" autocomplete="off" class="form-control maxlength-badge-position" title="주요납품실적" placeholder="주요납품실적" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<div class="d-flex justify-content-between">
								<label class="form-label mb-0">PQ자료첨부</label>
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

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">
							<label class="form-label mb-0">비고</label>
							<textarea name="note" rows="5" maxlength="500" class="form-control maxlength-badge-position" autocomplete="off" title="비고" placeholder="비고"></textarea>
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
		
		
<div id="modal-item" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="true" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm3" name="frm3" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(설비) 분류</span>
				</div>
				<div class="modal-body p-2">
					<input id="selected-item-id" hidden />
					<input id="selected-item-nm" hidden />
					<input type="text" id="item-search-input" maxlength="10" class="form-control" autocomplete="off" title="검색" placeholder="검색어 입력 후 Enter를 눌러주세요."/>
					<div style="height:400px;overflow: auto;">
						<div id="handling-hierarchy"></div>
					</div>
				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="itemSelect" class="btn btn-dark" disabled="true" >선택</button>
					<button type="button" name="itemSelectClose" class="btn btn-light close">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>