<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"			prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"				prefix="code" %>

<input type="hidden" id="ctgrUpId" value="${ctgrUpId}" />

<c:if test="${fn:length(handlingItemPathLst) ne 0}">
	<div class="breadcrumb-line breadcrumb-line-component header-elements-md-inline pl-0 mb-2">
		<div class="d-flex">
			<div class="breadcrumb">
				<input type="hidden" name="ctgrUpId" />
				<span class="handleItem breadcrumb-item py-0" style="cursor:pointer">Home</span>
				<c:if test="${not empty handlingItemPathLst}">
					<c:forEach items="${handlingItemPathLst}" var="item" varStatus="status">
						<span class="breadcrumb-item py-0" >
							<c:choose>
								<c:when test="${fn:length(handlingItemPathLst) eq status.count}"><span class="text-dark">${item.ctgrNm}</span></c:when>
								<c:otherwise>${item.ctgrNm}</c:otherwise>
							</c:choose>
						</span>
					</c:forEach>
				</c:if>
			</div>
		</div>
	</div>
</c:if>

<div class="table-responsive">

	<form id="frm2" name="frm2" onsubmit="return false;">
		<input type="hidden" name="mnId" value="${param.mnId}" />
		<input type="hidden" name="ctgrUpId" value="${param.ctgrUpId}" />
		<table id="table-ctgr" class="table table-bordered table-hover table-xs">
			<colgroup>
				<col class="orders display-none" width="1%">
				<col width="5%" />
				<col width="*" />
				<col width="10%" />
			</colgroup>
			<thead>
				<tr class="table-light text-center">
					<th class="orders display-none"></th>
					<th>순서</th>
					<th>분류</th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${not empty handlingItemLst}">
						<c:forEach items="${handlingItemLst}" var="item" varStatus="status">
							<tr class="text-center">
								<td class="orders display-none text-center">
									<i class="icon-move cursor-move"></i>
								</td>
					            <td>
					            	<input type="hidden" name="arrCtgrId" value="${item.ctgrId}" />
					            	<input type="hidden" name="arrOrders" value="${item.orders}" />
									<span class="ordersNumber">${item.orders}</span>
					            </td>
								<td class="text-start">
									<input type="hidden" name="ctgrUpId" value="${item.ctgrId}" />
									<span class="handleItem text-secondary" style="cursor:pointer">${item.ctgrNm}</span>
								</td>
								<td>
									<input type="hidden" name="ctgrId" value="${item.ctgrId}" />
									<button type="button" name="edit" class="btn btn-dark border-dark">편집</button>
									<c:choose>
										<c:when test="${item.isLeaf eq 0}">
											<button type="button" name="del" class="btn btn-light disabled" disabled="disabled">삭제</button>
										</c:when>
										<c:otherwise>
											<button type="button" name="del" class="btn btn-outline-dark bg-danger text-white">삭제</button>
										</c:otherwise>
									</c:choose>
								</td>
							</tr>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<tr>
							<td colspan="4" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
						</tr>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</form>
</div>