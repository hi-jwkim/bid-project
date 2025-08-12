<%@ page contentType="text/html; charset=utf-8" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>

<div class="card border border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">코드 그룹 상세</span>
		<div>
			<button type="button" name="groupUpdSel" class="btn btn-dark text-white py-1">그룹 편집</button>
			<c:choose>
				<c:when test="${not empty codeLst}">
					<button type="button" class="btn btn-outline-dark disabled py-1" disabled="disabled">그룹 삭제</button>
				</c:when>
				<c:otherwise>
					<button type="button" name="groupDel" class="btn btn-outline-dark bg-danger text-white py-1">그룹 삭제</button>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
	<div class="card-body p-2">

		<form name="frm1" id="frm1" onsubmit="return false;">
			<input type="hidden" name="tblCd" value="${codeGroup.tblCd}" /> 
			<input type="hidden" name="grpCd" value="${codeGroup.grpCd}" /> 
		</form>

		<fieldset disabled="disabled">

			<div class="row">

				<div class="col-12 pb-2">
					<div>
						<label class="form-label mb-0">테이블 코드</label>
						<input type="text" value="${codeGroup.tblCd}" class="form-control " />
					</div>
				</div>
				<div class="col-6 pe-md-1 pe-1 pb-2">
					<div>
						<label class="form-label mb-0">코드 그룹</label>
						<input type="text" value="${codeGroup.grpCd}" class="form-control " />
					</div>
				</div>
				<div class="col-6 ps-md-0 ps-0 pe-md-2 pb-2">
					<div>
						<label class="form-label mb-0">그룹 명</label>
						<input type="text" value="${codeGroup.grpNm}" class="form-control " />
					</div>
				</div>
				<div class="col-12 pb-2">
					<div>
						<label class="form-label mb-0">메모</label>
						<textarea rows="4" class="form-control ">${codeGroup.memo}</textarea>
					</div>
				</div>
				<div class="col-6 pe-md-1 pe-1">
					<div>
						<label class="form-label mb-0">수정 일자</label>
						<input type="text" value="${fn:substring(codeGroup.upddate,0,16)}" class="form-control " />
					</div>
				</div>
				<div class="col-6 ps-md-0 ps-0 pe-md-2">
					<div>
						<label class="form-label mb-0">작성 일자</label>
						<input type="text" value="${fn:substring(codeGroup.regdate,0,16)}" class="form-control " />
					</div>
				</div>

			</div>

		</fieldset>

	</div>
</div>

<div class="row my-2 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/cmmn/code/group/lst.do?mnId=${param.mnId}
			<c:if test="${not empty param.schGrpCd}">&amp;grpCd=${param.schGrpCd}</c:if>
			<c:if test="${not empty param.schGrpNm}">&amp;grpNm=${param.schGrpNm}</c:if>
			<c:if test="${not empty param.schCode}">&amp;code=${param.schCode}</c:if>
			<c:if test="${not empty param.schCodeNm}">&amp;codeNm=${param.schCodeNm}</c:if>
			<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		   class="btn bg-dark text-white">
			그룹 목록
		</a>
	</div>
</div>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">코드 목록</span>
		<button type="button" name="codeReg" class="btn bg-primary text-white py-1">코드 등록</button>
	</div>
	<div class="card-body p-2">
		<form id="frm4" name="frm4" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="tblCd" value="${codeGroup.tblCd}" />
			<input type="hidden" name="grpCd" value="${codeGroup.grpCd}" />

			<div class="table-responsive">
				<table id="table-code" class="table table-bordered table-hover table-xs">
					<colgroup>
						<col class="orders display-none" width="1%">
						<col width="5%" />
						<col width="10%" />
						<col width="*" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="15%" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th class="orders display-none"></th>
							<th>순번</th>
							<th>코드</th>
							<th>코드명</th>
							<th>사용 유무</th>
							<th>수정일자</th>
							<th>등록일자</th>
							<th>비고</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty codeLst}">
								<c:forEach items="${codeLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td class="orders display-none">
											<i class="icon-move cursor-move"></i>
										</td>
										<td>
											<input type="hidden" name="arrCode" value="${item.code}" />
											<input type="hidden" name="arrOrders" value="${item.orders}" />
											<span>${item.orders}</span>
										</td>
										<td class="code"><strong class="text-danger">${item.code}</strong></td>
										<td>${item.codeNm}<c:if test="${not empty item.memo}"><span class="badge bg-dark border-pink text-pink-600 ms-1">memo</span></c:if></td>
										<td>
											<c:choose>
												<c:when test="${item.useYn eq 'Y'}">${code:codeNm('CMMN',codeAllLst,'USE_YN',item.useYn,'')}</c:when>
												<c:otherwise>
													<span class="badge badge-danger border-danger-800 ml-1">${code:codeNm('CMMN',codeAllLst,'USE_YN',item.useYn,'')}</span>
												</c:otherwise>
											</c:choose>									
										</td>
										<td>${fn:substring(item.upddate,0,16)}</td>
										<td>${fn:substring(item.regdate,0,16)}</td>
										<td>
											<button type="button" name="codeUpd" class="btn btn-dark border-dark">편집</button>
											<button type="button" name="codeDel" class="btn btn-outline-dark bg-danger text-white">삭제</button>
										</td>
									</tr>
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="7" class="text-center no-code">등록되어 있는 코드가 없습니다</td>
								</tr>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>
		</form>
	</div>
</div>

<%--<div class="row my-2 d-flex justify-content-center">--%>
<%--	<div class="col-12 d-flex justify-content-end">--%>
<%--		<a href="/cmmn/code/group/lst.do?mnId=${param.mnId}" class="btn bg-dark text-white">그룹 목록</a>--%>
<%--	</div>--%>
<%--</div>--%>

<div id="modal-group" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="true" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm2" name="frm2" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">코드 그룹 편집</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">


					<div class="row">
						<div class="col-md-3 pe-md-1 pb-2">
							<label class="form-label mb-0">테이블 코드</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="tblCd" maxlength="20" class="form-control  bg-light" readOnly="readOnly" title="테이블 코드" />
						</div>

						<div class="col-md-4 pe-md-1 ps-md-0 pb-2">
							<label class="form-label mb-0">그룹 코드</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="grpCd" maxlength="20" class="form-control  bg-light" readOnly="readOnly" title="코드 그룹" />
						</div>

						<div class="col-md-5 ps-md-0 pb-2">
							<label class="form-label mb-0">그룹 명</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="grpNm" maxlength="20" class="form-control  maxlength-badge-position" autocomplete="off" title="그룹명" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2">
							<label class="form-label mb-0">메모</label>
							<textarea name="memo" rows="5" maxlength="200" class="form-control  maxlength-badge-position" autocomplete="off" title="메모"></textarea>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="groupUpd" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="close" class="btn btn-light modal-close hte-button-75">취소</button>
				</div>
			</form>

		</div>
	</div>
</div>

<div id="modal-code" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="true" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<form id="frm3" name="frm3" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="tblCd" value="${codeGroup.tblCd}" />
				<input type="hidden" name="grpCd" value="${codeGroup.grpCd}" />
				<input type="hidden" name="codeCheck" value="false" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="modal-title mb-0 fw-light fs-base"></span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">


					<div class="row">
						<div class="col-md-6 pe-md-1 pb-2">
							<label class="form-label mb-0">코드</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="code" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="코드" />
								<button type="button" name="btnCodeCheck" class="input-group-text bg-dark text-white" disabled="disabled">중복 확인</button>
							</div>
						</div>

						<div class="col-md-6 ps-md-0 pb-2">
							<label class="form-label mb-0">코드 명</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="codeNm" maxlength="20" class="form-control  maxlength-badge-position" autocomplete="off" title="코드명" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12 pb-2">
							<label class="form-label mb-0">사용 유무</label><strong class="text-danger ps-1">*</strong>
							${code:codeSelectTagStyle1('CMMN', codeAllLst,'useYn','form-select','','USE_YN','Y','')}
						</div>
					</div>

					<div class="row">
						<div class="col-12">
							<label class="form-label mb-0">메모</label>
							<textarea name="memo" maxlength="300" rows="5" class="form-control  maxlength-badge-position" autocomplete="off" title="메모"></textarea>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="codeSave" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="close" class="btn close btn-light modal-close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>