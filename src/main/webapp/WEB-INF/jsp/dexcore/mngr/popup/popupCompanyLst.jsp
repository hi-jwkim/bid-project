<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"			prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="row pe-md-0 pb-2">
		<div class="table-responsive pe-md-0">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="15%">
					<col width="*">
					<col width="30%">
					<col width="15%">
					<col width="5%">
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>사업자 번호</th>
						<th>회사명(국문)</th>
						<th>회사명(영문)</th>
						<th>대표자명</th>
						<th>선택</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center">
									<td class="companyId">${item.userId}</td>
									<td class="companyKor text-start">${item.companyKor}</td>
									<td class="companyEng text-start">${item.companyEng}</td>
									<td>${item.ceo}</td>
									<td>
										<div>
											<input type="hidden" name="userKey" value="${item.userKey}" />
											<input type="checkbox" name="cno" value="${item.cno}" class="form-check-input form-check-input-dark" /> 
										</div>									
									</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="5" class="text-center">협력업체 정보가 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>	

	</div>

<div class="row">
	<div class="col-12">
		${paging:pagingTextAjax(pagingInfo)}		
	</div>
</div>