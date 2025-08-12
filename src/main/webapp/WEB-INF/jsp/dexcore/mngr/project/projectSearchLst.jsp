<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="row pe-md-0 pb-2">
	<div class="table-responsive pe-md-0">
		<table class="table table-bordered table-hover table-xs">
			<colgroup>
				<col width="10%" />
				<col width="*" />
				<col width="20%" />
				<col width="10%" />
				<col width="10%" />
				<col width="10%" />
				<col width="5%" />
			</colgroup>
			<thead>
				<tr class="table-light text-center">
					<th>프로젝트 NO</th>
					<th>프로젝트 이름</th>
					<th>발주처</th>
					<th>PM</th>
					<th>프로젝트 시작일</th>
					<th>프로젝트 종료일</th>
					<th>비고</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${not empty pagingInfo.dataList}">
						<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
							<tr class="text-center">
								<td>${item.jobNo}</td>
								<td class="text-start">${item.jobName}</td>
								<td>${item.orderCompName}</td>
								<td>${item.jobPmName}</td>
								<td>${item.jobSd}</td>
								<td>${item.jobEd}</td>
								<td>
								</td>
							</tr>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<tr>
							<td colspan="11" class="text-center">프로젝트 정보가 없습니다</td>
						</tr>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>	
</div>

<div class="row">
	<div class="col-md col-12">
		${paging:pagingText(pagingInfo)}		
	</div>
</div>