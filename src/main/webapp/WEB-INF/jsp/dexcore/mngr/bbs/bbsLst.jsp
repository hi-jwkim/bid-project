<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 		prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"					prefix="paging" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />
<c:set var="managerYn" value="N" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'SUPERADMIN' || item eq 'ADMIN' || item eq 'ROOT'}">
			<c:set var="managerYn" value="Y" />
		</c:if>
	</c:forEach>
	<c:if test="${managerYn eq 'Y'}">
		<c:choose>
			<c:when test="${param.mnId eq 'f07c7b19-9058-49a1-969d-782ee6771ed0'}">
				<c:set var="managerYn" value="Y" />
			</c:when>
			<c:otherwise>
				<c:set var="managerYn" value="N" />
			</c:otherwise>
		</c:choose>
	</c:if>
</c:if>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bolder">공지사항 목록</span>
		<c:if test="${managerYn eq 'Y'}">
			<a class="btn bg-dark text-white py-1"
			   href="/bbs/ins.do?tbl=${param.tbl}&amp;mnId=${param.mnId}<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
				공지사항 작성
			</a>
		</c:if>
	</div>
	<div class="card-header p-2">

		<form id="formSearch" name="formSearch">
			<input type="hidden" name="tbl" value="${param.tbl}" />
			<input type="hidden" name="mnId" value="${param.mnId}" />

			<div class="row">

				<div class="col-md-2 col-4 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="form-label mb-0">검색 종류</label>
						<select name="schKeyWord" class="form-select">
							<option value="title" <c:if test="${param.schKeyWord eq 'title'}">selected</c:if>>제목</option>
							<option value="detail" <c:if test="${param.schKeyWord eq 'detail'}">selected</c:if>>내용</option>
							<option value="titleDetail" <c:if test="${param.schKeyWord eq 'titleDetail'}">selected</c:if>>제목+내용</option>
							<option value="reguser" <c:if test="${param.schKeyWord eq 'reguser'}">selected</c:if>>작성자</option>
						</select>
					</div>
				</div>
				<div class="col-md col-8 ps-md-0 ps-0 pe-md-1 pb-md-0 pb-2">
					<div>
						<label class="font-size mb-0">검색 내용</label>
						<input type="text" name="schKeyValue" value="${param.schKeyValue}" class="form-control" autocomplete="off" />
					</div>
				</div>
				<div class="col-md-3 ps-md-0 pe-md-">
					<label class="d-none d-md-block mt-0">&nbsp;</label>
					<div class="d-flex">
						<button type="submit" class="btn btn-dark col-6 me-1">검색</button>
						<button type="reset" name="resetForm" class="btn btn-dark col-6 me-1">초기화</button>
					</div>
				</div>
	
			</div>

		</form>
		
	</div>
	<div class="card-body px-2 py-2">

		<form name="frm1" id="frm1" onsubmit="return false;">
			<input type="hidden" name="tbl" value="${param.tbl}" />
		</form> 

		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%">
					<col width="*">
					<col width="10%">
					<col width="10%">
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>제목</th>
						<th>작성자</th>
						<th>작성일자</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center" data-href="/bbs/sel.do?tbl=${item.tbl}&code=${item.code}&mnId=${param.mnId}<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink">${paging:listNumber(pagingInfo, status.count)}</td>
									<td class="hrefLink text-start">${item.title}</td>
									<td class="hrefLink">${item.userName}</td>	
									<td class="hrefLink">${fn:substring(item.regdate,0,16)}</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="5" class="text-center">작성되어 있는 게시물이 없습니다.</td>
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
