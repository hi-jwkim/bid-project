<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>
<%@ taglib uri="/WEB-INF/tlds/XssTaglib.tld"			prefix="xss" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">알림 내역</span>
			<div>
<%--				<button class="btn btn-dark btn-outline-white py-1" id="set-read-all">모두 읽음 처리</button>--%>
			</div>
		</div>
	</div>
	<form id="frm1" onsubmit="return false;" class="ps-2 pe-2 pt-2 d-flex justify-content-end" >
		<div class="col-md-4 col-12 d-flex">
			<input type="text" name="schKeyValue" value="${param.schKeyValue}" class="form-control me-2" autocomplete="off" placeholder="메시지 검색" />
			<button type="button" class="btn-close" id="search-keyword-clear" style="position:absolute;padding:10px;right:90px;display: none"></button>
			<button type="submit" class="btn btn-dark hte-button-75">검색</button>
		</div>
	</form>
	<div class="card-body p-2">
		<div id="notiTable" class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="*" />
					<col width="8%" />
					<col width="8%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>번호</th>
						<th>메시지</th>
						<th>전송일자</th>
						<th>읽음</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center">
									<td scope="row"><fmt:formatNumber value="${paging:listNumber(pagingInfo, status.count)}" type="number"/></td>
									<td class="notification text-start <c:if test="${item.isRead ne 'Y'}">fw-bold</c:if>" style="cursor:pointer">
										<input type="hidden" name="notiId" value="${item.notiId}" />
										<div class="txt_line_50vw">${xss:removeHtmlTags(item.message).replace("바로가기", "")}</div>
									</td>
									<td class="<c:if test="${item.isRead ne 'Y'}">fw-bold</c:if>">${fn:substring(item.regdate,0,19)}</td>
									<td class="isRead">
										<c:choose>
											<c:when test="${item.isRead eq 'Y'}">읽음</c:when>
											<c:otherwise>
												<span class="bg-dark py-1 px-2 rounded"><span class="text-yellow">읽지 않음</span></span>
											</c:otherwise>
										</c:choose>
									</td>

								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="4" class="text-center">알림 내역이 없습니다.</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>
	</div>
</div>

<div class="row">
	<div class="col-12">
		${paging:pagingText(pagingInfo)}		
	</div>
</div>

<div id="modal-notification" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
				<span class="mb-0 fw-bolder fs-lg">알림</span>
				<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
			</div>
			<div class="modal-body p-2">

				<div class="card mb-0" style="min-height: 200px;">
					<div class="card-body px-2 py-2">
						<span class="message"></span>
					</div>
				</div>	

			</div>
			<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
				<button type="button" name="close" class="btn btn-dark close hte-button-75">닫기</button>
			</div>

		</div>
	</div>
</div>
