<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="row pe-md-0 pb-2 tableList">
	<div class="table-responsive pe-md-0">
		<table class="table table-bordered table-hover table-xs">
			<colgroup>
				<col width="8%" />
				<col width="*" />
				<col width="20%" />
				<col width="10%" />
				<col width="10%" />
				<col width="10%" />
			</colgroup>
			<thead>
				<tr class="table-light text-center">
					<th>프로젝트 번호</th>
					<th>프로젝트 명</th>
					<th>발주처</th>
					<th>PM</th>
					<th>프로젝트 시작일</th>
					<th>프로젝트 종료일</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${not empty pagingInfo.dataList}">
						<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
							<tr class="text-center col cursor-pointer" id="global-job-row">
								<td class="jobNo" style="padding: 8px 10px; width: 170px">${item.jobNo}</td>
								<td class="jobName text-start">${item.jobName}</td>
								<td>${item.orderCompName}</td>
								<td>${item.jobPmName}</td>
								<td>${item.jobSd}</td>
								<td>${item.jobEd}</td>
								<td hidden>
									<input hidden type="text" name="jno" value="${item.jno}" />
								</td>
							</tr>
						</c:forEach>
					</c:when>
					<c:otherwise>
						<tr>
							<td colspan="11" class="text-center">프로젝트 정보가 없습니다.</td>
						</tr>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>	
</div>

<div class="row">
	<div class="col-md col-12 mb-2">
		${paging:pagingTextAjax(pagingInfo)}
	</div>
</div>