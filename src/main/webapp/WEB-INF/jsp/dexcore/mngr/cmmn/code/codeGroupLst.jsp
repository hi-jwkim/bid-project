<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder fs-lg">코드 목록</span>
		<button type="button" name="reg" class="btn btn-dark text-white py-1 hte-button-100">코드 등록</button>
	</div>
	<div class="card-header py-2">

		<form id="formSearch" name="formSearch">
			<input type="hidden" name="mnId" value="${param.mnId}" />

			<div class="row">
				<div class="col-md col-6 ps-0 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="form-label mb-0">그룹</label>
						<input type="text" name="grpCd" value="${param.grpCd}" maxlength="20" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md col-6 ps-0 pe-md-1 pe-0 pb-md-0 pb-2">
					<div>
						<label class="mb-0">그룹명</label>
						<input type="text" name="grpNm" value="${param.grpNm}" maxlength="20" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md col-6 ps-0 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="mb-0">코드</label>
						<input type="text" name="code" value="${param.code}" maxlength="20" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md col-6 ps-0 pe-md-1 pe-0 pb-md-0 pb-2">
					<div>
						<label class="mb-0">코드명</label>
						<input type="text" name="codeNm" value="${param.codeNm}" maxlength="20" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md-2 ps-0 pe-0">
					<label class="d-none d-md-block mt-0">&nbsp;</label>
					<div class="d-flex">
						<button type="submit" class="btn btn-dark col-6 me-1">검색</button>
						<button type="reset" name="resetForm" class="btn btn-dark col-6 me-1">초기화</button>
					</div>
				</div>
	
			</div>
		</form>
	</div>

	<div class="card-body p-2">

		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%">
					<col width="15%">
					<col width="*">
					<col width="30%">
					<col width="10%">
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>테이블</th>
						<th>그룹</th>
						<th>그룹명</th>
						<th>코드 수</th>
					</tr>
				</thead>
				<tbody>

					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr data-href="/cmmn/code/group/sel.do?tblCd=${item.tblCd}&amp;grpCd=${item.grpCd}&amp;mnId=${param.mnId}<c:if test="${not empty param.grpCd}">&amp;schGrpCd=${param.grpCd}</c:if><c:if test="${not empty param.grpNm}">&amp;schGrpNm=${param.grpNm}</c:if><c:if test="${not empty param.code}">&amp;schCode=${param.code}</c:if><c:if test="${not empty param.codeNm}">&amp;schCodeNm=${param.codeNm}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink text-center">${paging:listNumber(pagingInfo, status.count)}</td>
									<td class="hrefLink">${item.tblCd}</td>
									<td class="hrefLink">${item.grpCd}</td>
									<td class="hrefLink">${item.grpNm}<c:if test="${not empty item.memo}"><span class="badge bg-dark ms-2">memo</span></c:if></td>
									<td class="hrefLink text-end"><strong class="text-danger">${item.codeCnt}</strong> 개</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="4" class="text-center">등록되어 있는 그룹이 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>

				</tbody>
			</table>
		</div>
	</div>
</div>

<div class="col-md col-12">
	${paging:pagingText(pagingInfo)}
</div>

<div id="modal-group" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="true" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="grpCheck" value="false" />
				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">코드 그룹</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">
				
					<div class="row">

						<div class="col-md-3 col-12 pe-md-1 pb-2">
							<label class="form-label mb-0">테이블 코드</label><strong class="text-danger ps-1">*</strong>
							${code:codeSelectTagStyle1('CODE_GROUP', codeAllLst,'tblCd','form-select','','TBL_CD','CMMN','')}
						</div>

						<div class="col-md-4 col-12 pe-md-1 ps-md-0 pb-2">
							<label class="form-label mb-0">코드 그룹</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="grpCd" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="그룹 코드" />
								<button type="button" name="btnGrpCheck" class="input-group-text bg-dark text-white">중복 확인</button>
							</div>
						</div>

						<div class="col-md-5 col-12 ps-md-0 pb-2">
							<label class="form-label mb-0">그룹 명</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="grpNm" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="그룹명" />
						</div>
					</div>				

					<div class="row">
						<div class="col-12">
							<label class="form-label mb-0">메모</label>
							<textarea name="memo" rows="5" maxlength="200" class="form-control maxlength-badge-position" autocomplete="off" title="메모"></textarea>
						</div>
					</div>
				
				</div>

				<div class="modal-footer bg-white d-flex justify-content-around align-items-center p-1">
					<button type="button" name="ins" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="close" class="btn btn-light modal-close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>
