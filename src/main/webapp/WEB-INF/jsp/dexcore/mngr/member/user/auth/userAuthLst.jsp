<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-light fs-base">운영자 목록</span>
	</div>
	<div class="card-header p-2">


		<form id="formSearch" name="formSearch">
			<input type="hidden" name="mnId" value="${param.mnId}" />

			<div class="row">
				<div class="col-md-5 col-6 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="form-label mb-0">아이디</label>
						<input type="text" name="userId" value="${param.userId}" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md-5 col-6 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-0 pb-2">
					<div>
						<label class="font-size mb-0">이름</label>
						<input type="text" name="userName" value="${param.userName}" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md-2 col-12 ps-md-0">
					<div>
						<label class="d-none d-md-block mt-0">&nbsp;</label>
						<button type="submit" class="btn btn-dark col-12">검색</button>
					</div>
				</div>
	
			</div>

		</form>	

	</div>
	<div class="card-body p-2">



		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="10%" />
					<col width="10%" />
					<col width="*" />
					<col width="10%" />
					<col width="10%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>NO</th>
						<th>아이디</th>
						<th>이름</th>
						<th>팀명</th>
						<th>직급</th>
						<th>권한</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center">
									<td scope="row"><fmt:formatNumber value="${paging:listNumber(pagingInfo, status.count)}" type="number"/></td>
									<td>${item.userId}</td>
									<td>${item.userName}</td>
									<td>${item.teamName}</td>
									<td>${item.dutyName}</td>
									<td>${item.auth}</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="11" class="text-center">정보가 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>	

	
	</div>
</div>

<div class="row">
	<div class="col-md col-12">
		${paging:pagingText(pagingInfo)}		
	</div>
</div>