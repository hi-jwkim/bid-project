<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="row pe-md-0 pb-2">
		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="20%" />
					<col width="15%" />
					<col width="*" />
					<col width="15%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>NO</th>
						<th>아이디</th>
						<th>이름</th>
						<th>팀명</th>
						<th>직급</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center cursor-pointer" id="select-creator">
									<td hidden="hidden">
										<input type="hidden" name="uno" value="${item.uno}" />
										<input type="hidden" name="tel" value="${item.tel}" />
										<input type="hidden" name="email" value="${item.email}" />
									</td>
									<td scope="row"><fmt:formatNumber value="${paging:listNumber(pagingInfo, status.count)}" type="number"/></td>
									<td>${item.userId}</td>
									<td name="userName">${item.userName}</td>
									<td>${item.teamName}</td>
									<td>${item.dutyName}</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="6" class="text-center">정보가 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>	

</div>

<div class="row">
	<div class="col-md col-12">
		${paging:pagingTextAjax(pagingInfo)}		
	</div>
</div>