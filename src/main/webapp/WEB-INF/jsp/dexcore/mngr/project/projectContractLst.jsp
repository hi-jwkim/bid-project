<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"			prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"					prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"					prefix="paging" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">계약 목록</span>
			<div></div>		
		</div>
	</div>
	<div class="card-header px-2 pt-2 pb-1">

		<form id="formSearch" name="formSearch" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<div class="row pb-md-2">
				<div class="col-md-2 col-12 pe-md-1 pe-2f pb-md-0 pb-1">
					<div>
						<label class="form-label fw-bold mb-0">검색 종류</label>
						<select name="schKeyWord" class="form-select">
							<option value="title" <c:if test="${param.schKeyWord eq 'title'}">selected</c:if>>계약 제목</option>
							<option value="compName" <c:if test="${param.schKeyWord eq 'compName'}">selected</c:if>>업체</option>
							<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트 이름</option>
							<option value="pono" <c:if test="${param.schKeyWord eq 'pono'}">selected</c:if>>PONO</option>
						</select>
					</div>
				</div>
				<div class="col-md-4 col-12 ps-md-0 ps-2 pe-md-1 pe-2 pb-md-0 pb-2">
					<label class="fw-bold d-none d-md-block mb-0">검색어</label>
					<input type="text" name="schKeyValue" value="${param.schKeyValue}" class="form-control" autocomplete="off" placeholder="검색어를 입력해주세요"/>
				</div>
				<div class="col-md-2 col-6 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="fw-bold mb-0">계약일 검색 시작일</label>
						<div class="input-group">
							<input type="text" name="searchStartDate" value="${param.searchStartDate}" min="10" maxlength="10" class="form-control" autocomplete="off" title="시작일자" placeholder="시작일 범위를 입력해주세요."/>
							<button type="button" name="calendar" class="btn btn-light bg-white searchStartDate"><i class="icon-calendar2 fs-base"></i></button>
						</div>
					</div>
				</div>
				<div class="col-md-2 col-6 ps-md-0 ps-0 pe-md-2 pe-2 pb-md-0 pb-2">
					<div>
						<label class="fw-bold mb-0">계약일 검색 종료일</label>
						<div class="input-group">
							<input type="text" name="searchEndDate" value="${param.searchEndDate}" min="10" maxlength="10" class="form-control" autocomplete="off" title="종료일자" placeholder="종료일 범위를 입력해주세요."/>
							<button type="button" name="calendar" class="btn btn-light bg-white searchEndDate"><i class="icon-calendar2 fs-base"></i></button>
						</div>
					</div>
				</div>
				<div class="col-md-1 col-12 ps-md-0 pe-md-1 pb-1">
					<label class="d-none d-md-block mt-0">&nbsp;</label>
					<button type="submit" name="search" class="btn btn-dark col-12">검색</button>
				</div>
				<div class="col-md-1 col-12 ps-md-0 pe-md-2">
					<div>
						<label class="d-none d-md-block mt-0">&nbsp;</label>
						<button type="button" name="reset" class="btn btn-dark col-12">초기화</button>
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
					<col width="*" />
					<col width="15%" />
					<col width="10%" />
					<col width="20%" />
					<col width="10%" />
					<col width="7%" />
					<col width="5%" />
					<col width="10%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>번호</th>
						<th>프로젝트 이름</th>
						<th>업체</th>
						<th>계약담당자</th>
						<th>계약 제목</th>
						<th>PONO</th>
						<th>계약일</th>
						<th>화폐단위</th>
						<th>계약금</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center"
									data-href="/project/contract/sel.do?projectNo=${item.projectNo}&amp;contractNo=${item.contractNo}&amp;mnId=${param.mnId}<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if><c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink">${paging:listNumber(pagingInfo, status.count)}</td>
									<td class="hrefLink text-start">${item.jobName}</td>
<%-- 									<td class="text-start"><a href="/project/contract/sel.do?projectNo=${item.projectNo}&contractNo=${item.contractNo}&mnId=${param.mnId}">${item.projectNo}</a></td> --%>
									<td class="hrefLink">${item.companyKor}</td>
									<td class="hrefLink">${item.cnoManagerNm}</td>
									<td class="hrefLink text-start">
										<c:if test="${item.contractState eq 'C'}"><span class="text-danger">(계약취소) </span></c:if>
										${item.title}
										<c:if test="${date:daysDifference(fn:substring(item.regdate,0,10)) le 3}">
											<small class="bg-dark newBadgeSize ms-2 rounded"><span class="text-yellow">신규</span></small>
										</c:if>
									</td>
									<td class="hrefLink">
										<c:choose>
											<c:when test="${item.contractOrder gt 0}">
												${item.pono}R${item.contractOrder}
											</c:when>
											<c:otherwise>
												${item.pono}
											</c:otherwise>
										</c:choose>
									</td>
									<td class="hrefLink">${item.contractDay}</td>
									<td class="hrefLink">${code:codeNm('PROJECT',codeLst,'MONETARY_UNIT',item.monetaryUnit,'')}</td>
									<td class="hrefLink text-end"><fmt:formatNumber value="${item.downPayment}" type="number"/></td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="20" class="text-center">내역이 없습니다</td>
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
