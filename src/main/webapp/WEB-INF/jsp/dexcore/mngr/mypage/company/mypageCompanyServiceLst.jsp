<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"			prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"				prefix="code" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(용역)</span>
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
							<th>인력현황(상시/가용)</th>
							<th>면허(자격)현황</th>
							<th>보유장비(프로그램등)</th>
							<th>설립일자</th>
							<th>비고</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyServiceLst}">
								<c:forEach items="${userCompanyServiceLst}" var="item" varStatus="status">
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
										<td class="text-center">${item.manpower}</td>
										<td class="text-center">${item.certified}</td>
										<td>${item.equipment}</td>
										<td class="text-center">${item.dateOfEstablishment}</td>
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
											<td colspan="9" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
										</c:when>
										<c:otherwise>
											<td colspan="8" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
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

<div class="row my-1 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn bg-dark text-white hte-button-100">마이페이지</a>
	</div>
</div>

<div id="modal-service" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />
				<input type="hidden" name="ctgrId" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(용역) 분류</span>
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
							<label class="form-label mb-0">인력현황(상시/가용)</label>
							<input type="text" name="manpower" maxlength="50" autocomplete="off" class="form-control maxlength-badge-position" title="인력현황(상시/가용)" placeholder="인력현황(상시/가용)" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">면허(자격)현황</label>
							<input type="text" name="certified" maxlength="50" autocomplete="off" class="form-control maxlength-badge-position" title="면허(자격)현황" placeholder="면허(자격)현황" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">보유장비(프로그램등)</label>
							<input type="text" name="equipment" maxlength="100" autocomplete="off" class="form-control maxlength-badge-position" title="보유장비(프로그램등)" placeholder="보유장비(프로그램등)" />
						</div>
					</div>

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">설립일자</label>
							<div class="input-group">
								<input type="text" name="dateOfEstablishment" min="10" maxlength="10" class="form-control bg-light start" autocomplete="off" title="설립일자" placeholder="설립일자" readonly="readonly" />
								<button type="button" name="calendar" class="btn btn-light bg-white dateOfEstablishment"><i class="icon-calendar2 fs-base"></i></button>
							</div>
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
					<button type="button" name="save" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="close" class="btn btn-light close hte-button-75">취소</button>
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
					<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(용역) 분류</span>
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

