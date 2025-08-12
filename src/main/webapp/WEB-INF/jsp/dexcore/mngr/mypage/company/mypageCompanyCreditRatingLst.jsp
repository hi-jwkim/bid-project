<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>

<c:set var="companyAllView" value="N" />
<c:set var="companyServiceView" value="N" />
<c:set var="companyFacilitiesView" value="N" />
<c:set var="companyConstructView" value="N" />

<c:choose>
	<c:when test="${userCompanySel.companyForegin eq 'Y'}">
		<c:set var="companyAllView" value="Y" />	
	</c:when>
	<c:otherwise>
		<c:set var="text" value="${fn:split(userCompanySel.companyType,'@_@')}" />
		<c:forEach var="gubun" items="${text}" varStatus="status3">
			<c:if test="${gubun eq '01'}">
				<c:set var="companyServiceView" value="Y" />
			</c:if>
			<c:if test="${gubun eq '02'}">
				<c:set var="companyFacilitiesView" value="Y" />						
			</c:if>
			<c:if test="${gubun eq '03'}">
				<c:set var="companyConstructView" value="Y" />						
			</c:if>
		</c:forEach>
	</c:otherwise>
</c:choose>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">
			신용평가(
			<c:set var="companyCheckView" value="N" />
			<c:choose>
				<c:when test="${companyAllView eq 'Y'}">
					용역,설비,공사
				</c:when>
				<c:otherwise>
					<c:if test="${companyServiceView eq 'Y'}">
						용역
						<c:set var="companyCheckView" value="Y" />
					</c:if>
					<c:if test="${companyFacilitiesView eq 'Y'}">
						<c:if test="${companyCheckView eq 'Y'}">,</c:if>
						설비
						<c:set var="companyCheckView" value="Y" />
					</c:if>
					<c:if test="${companyConstructView eq 'Y'}">
						<c:if test="${companyCheckView eq 'Y'}">,</c:if>
						공사
					</c:if>
				</c:otherwise>
			</c:choose>
			) 목록
		</span>
		<c:if test="${userSel.approval ne '02'}">
			<button type="button" name="reg" class="btn bg-dark text-white py-1">신용 평가 등록</button>
		</c:if>
	</div>
	<div class="card-body p-2">

		<div class="table-responsive">
			<form id="frm2" name="frm2" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<table id="dataList" class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="5%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="*" />
						<c:if test="${userSel.approval ne '02'}">
							<col width="10%" />
						</c:if>
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>번호</th>
							<th>년도</th>
							<th>매출액</th>
							<th>신용 등급</th>
							<th>현금 흐름 등급</th>
							<th>증빙 서류</th>
							<th>기타</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyCreditRatingLst}">
								<c:forEach items="${userCompanyCreditRatingLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyCreditRatingLst) - (status.count-1)}</td>
										<td class="creditYear">${item.creditYear}</td>
										<td class="text-end"><strong>${item.sales}</strong>&nbsp;<c:if test="${not empty item.sales}">원</c:if></td>
										<td>${item.creditRank}</td>
										<td>${item.moneyRank}</td>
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
								<tr>
									<c:choose>
										<c:when test="${userSel.approval ne '02'}">
											<td colspan="8" class="text-center no-ctgr">등록된 정보가 없습니다</td>
										</c:when>
										<c:otherwise>
											<td colspan="7" class="text-center no-ctgr">등록된 정보가 없습니다</td>
										</c:otherwise>
									</c:choose>
								</tr>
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



<div id="modal-credit-rating" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">
						신용평가(
						<c:set var="companyCheckView" value="N" />
						<c:choose>
							<c:when test="${companyAllView eq 'Y'}">
								용역,설비,공사
							</c:when>
							<c:otherwise>
								<c:if test="${companyServiceView eq 'Y'}">
									용역
									<c:set var="companyCheckView" value="Y" />
								</c:if>
								<c:if test="${companyFacilitiesView eq 'Y'}">
									<c:if test="${companyCheckView eq 'Y'}">,</c:if>
									설비
									<c:set var="companyCheckView" value="Y" />
								</c:if>
								<c:if test="${companyConstructView eq 'Y'}">
									<c:if test="${companyCheckView eq 'Y'}">,</c:if>
									공사
								</c:if>
							</c:otherwise>
						</c:choose>
						)
					</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">년도</label>
							<select name="creditYear" class="form-select">
								<option value="" data-original="Y" selected>=== 선택 ===</option>
								<c:forEach var="i" begin="0" end="4">
									<c:set var="check" value="N" />
									<c:forEach items="${creditYearList}" var="item" varStatus="status">
										<c:if test="${item eq (CalendarYear-i)}">
											<c:set var="check" value="Y" />
										</c:if>
									</c:forEach>
									<option value="${CalendarYear-i}" <c:choose><c:when test="${check eq 'Y'}">style="display:none"</c:when><c:otherwise>data-original="Y"</c:otherwise></c:choose>>${CalendarYear-i}</option>
								</c:forEach>
							</select>							
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">매출액</label>
							<input type="text" name="sales" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="매출액" placeholder="매출액" />
						</div>
					</div>				

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">신용등급</label>
							<input type="text" name="creditRank" maxlength="10" class="form-control maxlength-badge-position" autocomplete="off" title="신용등급" placeholder="신용등급" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">현금흐름등급</label>
							<input type="text" name="moneyRank" maxlength="10" class="form-control maxlength-badge-position" autocomplete="off" title="현금흐름등급" placeholder="현금흐름등급" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pb-md-2 pb-2">

							<div class="d-flex justify-content-between">
								<div>
									<label class="form-label mb-0">증빙 서류</label>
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
							<input type="file" name="files" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
		
							<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
								<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
							</div>
		
							<ul class="file-upload-list list-group list-group-bordered mt-1 mb-0" style="display:none"></ul>
							<div id="file-delete-list"></div>
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2">
							<label class="form-label mb-0">기타</label>
							<textarea name="note" rows="5" maxlength="500" class="form-control maxlength-badge-position" autocomplete="off" title="기타" placeholder="기타">${userManagerSel.memo}</textarea>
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
