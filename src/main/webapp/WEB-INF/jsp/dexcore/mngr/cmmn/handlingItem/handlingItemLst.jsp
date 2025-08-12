<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"			prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"				prefix="code" %>

<div class="row">
	<div class="col-12 col-md-4 pe-md-0 pe-2">

		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2">
				<div class="d-flex justify-content-between align-items-center">
					<span class="mb-0 fw-bolder fs-lg">취급항목 전체 목차</span>
					<div class="search_result display-none">
						<span>검색 결과 : </span>
						<span class="result"></span>
					</div>
				</div>
			</div>
			<div class="card-body p-2">

				<form id="formSearch" name="formSearch" class="pb-2" onsubmit="return false;">
					<div class="row">
						<div class="col-md-8 col-12 ps-md-2 ps-2 pe-md-0 pe-2 pb-md-0 pb-1">
							<div>
								<label class="font-size mb-0">분류명</label>
								<input type="text" name="ctgrNm" min="2" class="form-control" autocomplete="off" title="분류명" />
							</div>
						</div>
						<div class="col-md-4 col-12 ps-md-1">
							<div>
								<label class="d-none d-md-block mt-0 text-end">&nbsp;</label>
								<button type="button" name="btnSearch" class="btn btn-dark col-12">검색</button>
							</div>
						</div>
					</div>
				</form>

		
				<div class="table-responsive">
		
					<table id="ctgrTable" class="table table-bordered table-hover table-xs">
						<colgroup>
							<col width="*" />
						</colgroup>
						<thead>
							<tr class="table-light text-center">
								<th>분류</th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${not empty handlingItemEntiretyLst}">
									<c:forEach items="${handlingItemEntiretyLst}" var="item" varStatus="status">
										<tr data-ctgr="${fn:substring(item.ctgrNoPath, 1, fn:length(item.ctgrNoPath))}">
											<td>
												<div class="d-flex justify-content-between align-items-center">
													<div>
														<c:forEach begin="2" end="${item.lvl}" step="1">
															<span class="px-3"></span>
														</c:forEach>
														<c:choose>
															<c:when test="${item.isLeaf eq 0}">
																<i class="icon-folder-minus4 icon-folder me-1" style="cursor:pointer"></i>
															</c:when>
															<c:otherwise>
																<i class="icon-folder4 icon-folder-empty me-1" style="cursor:pointer"></i>
															</c:otherwise>
														</c:choose>
														<strong>${fn:substring(item.ctgrNoPath, 1, fn:length(item.ctgrNoPath))}</strong>. 
														<c:choose>
															<c:when test="${item.ctgrId eq param.ctgrUpId}"><strong class="text-danger text">${item.ctgrNm}</strong></c:when>
															<c:otherwise>
																<span class="handleItem link-dark text" style="cursor:pointer">
																	<input type="hidden" name="ctgrUpId" value="${item.ctgrId}" />
																	<span class="ctgr">${item.ctgrNm}</span>
																</span>
															</c:otherwise>
														</c:choose>
													</div>
													<div class="move display-none" data-number="">
														<i class="icon-arrow-up5 textMoveUp" style="cursor:pointer"></i>
														<i class="icon-arrow-down5 textMoveDn ms-1" style="cursor:pointer"></i>
													</div>
												</div>
											</td>
										</tr>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<tr>
										<td colspan="2" class="text-center">조회된 목차가 없습니다.</td>
									</tr>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
				</div>				
		
			</div>
		</div>

	</div>
	<div class="col-12 col-md-8 ps-md-1">


		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2">
				<span class="mb-0 fw-bolder fs-lg">취급항목 목차</span>
			</div>
			<div class="card-body p-2" id="dataList">


			</div>
		</div>

		<div class="row">
			<div class="col-sm-12 text-end">
					<input hidden id="item-lvl"/>
					<button type="button" name="ordersEdit" class="btn bg-dark text-white">순서 편집</button>
					<button type="button" name="reg" class="btn bg-dark text-white">분류 등록</button>
			</div>
		</div>

	</div>
</div>





<div id="modal-item" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="ctgrId" />
				<input type="hidden" name="ctgrUpId" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">취급항목 분류</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">
							<label class="form-label mb-0">분류</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="ctgrNm" maxlength="25" autocomplete="off" class="form-control maxlength-badge-position" title="분류" />
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="save" class="btn btn-dark hte-button-75">추가</button>
					<button type="button" name="close" class="btn btn-light close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>
