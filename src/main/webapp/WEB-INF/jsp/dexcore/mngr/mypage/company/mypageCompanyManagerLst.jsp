<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"			prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="card border border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">담당자 정보</span>
		<c:if test="${userSel.approval ne '02'}">
			<button type="button" name="reg" class="btn bg-dark text-white py-1">담당자 등록</button>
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
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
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
							<th>직원명</th>
							<th>직함</th>
							<th>담당</th>
							<th>영업구분</th>
							<th>직통전화</th>
							<th>휴대전화</th>
							<th>이메일</th>
							<th>비고</th>
							<c:if test="${userSel.approval ne '02'}">
								<th></th>
							</c:if>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyManagerLst}">
								<c:forEach items="${userCompanyManagerLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyManagerLst) - (status.count-1)}</td>
										<td>${item.userName}</td>
										<td>${item.duty}</td>
										<td>${item.task}</td>
										<td>
											<input type="hidden" name="salesGubun" value="${item.salesGubun}" /> 
											<c:if test="${item.salesGubun eq 'Y'}">영업</c:if>
										</td>
										<td>${item.tel}</td>
										<td>${item.hp}</td>
										<td>${item.email}</td>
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
											<td colspan="9" class="text-center">담당자 정보가 없습니다</td>
										</c:when>
										<c:otherwise>
											<td colspan="10" class="text-center">담당자 정보가 없습니다</td>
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

<div class="row my-2 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/mypage/company/info.do?mnId=${param.mnId}" class="btn bg-dark text-white">마이페이지</a>
	</div>
</div>

<div id="modal-manager" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="code" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">담당자</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">


					<div class="row">
						<div class="col-6 ps-2 ps-md-2 pe-2 pb-2">
							<label class="form-label mb-0">이름</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="userName" maxlength="10" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="이름" min="2" placeholder="이름" />
						</div>
						<div class="col-6 ps-md-0 pb-md-0 pb-2">
							<label class="form-label mb-0">영업</label><strong class="text-danger ps-1">*</strong>

							<div class="pt-1 ms-1">
								<div class="form-check form-check-inline" style="margin-top:3px;">
									<input type="checkbox" name="salesGubun" value="Y" id="salesGubun" class="form-check-input form-check-input-dark">
									<label class="form-check-label" for="salesGubun">영업담당자</label>
								</div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">직함</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="duty" maxlength="30" class="form-control  maxlength-badge-position" autocomplete="off" title="직함" placeholder="직함" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">담당</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="task" maxlength="30" class="form-control  maxlength-badge-position" autocomplete="off" title="담당" placeholder="담당" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-md-2 pb-md-2 pb-2">
							<label class="form-label mb-0">이메일</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="email" maxlength="50" class="form-control  maxlength-badge-position" autocomplete="off" title="이메일" placeholder="이메일" />
						</div>
					</div>				

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">직통전화</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="tel" maxlength="20" class="form-control  maxlength-badge-position" autocomplete="off" title="직통전화" placeholder="직통전화" />
						</div>
						<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="form-label mb-0">휴대전화</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="hp" maxlength="13" class="form-control  maxlength-badge-position" autocomplete="off" title="휴대전화" placeholder="휴대전화" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2">
							<label class="form-label mb-0">비고</label>
							<textarea name="note" rows="5" maxlength="100" class="form-control  maxlength-badge-position" autocomplete="off" title="비고" placeholder="비고"></textarea>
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
