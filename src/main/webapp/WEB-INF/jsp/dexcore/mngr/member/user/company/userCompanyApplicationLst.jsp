<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"			prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">요청 리스트</span>
			<div>
			</div>		
		</div>
	</div>
	<div class="card-header p-2">

		<form id="formSearch" name="formSearch">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="schKeyWord" value="companyKorEngCeoType" />

			<div class="row">
				<div class="col-md-9 col-12 ps-md-2 ps-2 pe-md-1 pe-2 pb-md-0 pb-2">
					<div>
						<input type="text" name="schKeyValue" value="${param.schKeyValue}" class="form-control" autocomplete="off" title="업체(국문/영문)명/대표자명/사업자번호/업종을 입력해주세요" placeholder="업체(국문/영문)명/대표자명/사업자번호/업종을 입력해주세요"/>
					</div>
				</div>
				<div class="col-md-3 col-12 ps-md-0">
					<div class="d-flex">
						<button type="submit" class="btn btn-dark col-6 me-1">검색</button>
						<button type="reset" name="resetForm" class="btn btn-dark col-6 me-1">초기화</button>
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
					<col width="*" />
					<col width="10%" />
					<col width="8%" />
					<col width="10%" />
					<col width="7%" />
					<col width="10%" />
					<col width="10%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>사업자등록번호</th>
						<th>업체명</th>
						<th>대표자명</th>
						<th>대표 번호</th>
						<th>대표 이메일</th>
						<th>종류</th>
						<th>상태</th>
						<th>로그인 실패</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center" data-href="/member/user/company/application/sel.do?userKey=${item.userKey}&amp;mnId=${param.mnId}<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink">${paging:listNumber(pagingInfo, status.count)}</td>
									<td class="hrefLink">${item.userId}</td>
									<td class="hrefLink text-start">${item.companyKor}</td>
									<td class="hrefLink">${item.ceo}</td>
									<td class="hrefLink">${item.tel}</td>
									<td class="hrefLink">${item.email}</td>
									<td class="hrefLink">${code:codeNm('USER',codeLst,'COMPANY_TYPE',item.companyType,'')}</td>
									<td class="hrefLink">
										<c:choose>
											<c:when test="${item.approval eq '02' or item.approval eq '06'}">
												<strong class="text-success">${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}</strong>
											</c:when>
											<c:when test="${item.approval eq '04' or item.approval eq '07' or item.approval eq '08'}">
												<span class="text-danger">${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}</span>
											</c:when>
											<c:otherwise>
												${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}
											</c:otherwise>
										</c:choose>
									</td>
									<td>
										<c:choose>
											<c:when test="${item.loginFailedCnt > 0}">
												<input type="hidden" name="userKey" value="${item.userKey}" />
												<i class="icon-database-refresh loginInit mr-1" style="cursor:pointer"></i>
												<span <c:if test="${item.loginFailedCnt eq 5}">class="text-danger"</c:if>>${item.loginFailedCnt}</span> 회
											</c:when>
											<c:otherwise>
												-											
											</c:otherwise>
										</c:choose>
									</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="10" class="text-center">협력업체 정보가 없습니다</td>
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