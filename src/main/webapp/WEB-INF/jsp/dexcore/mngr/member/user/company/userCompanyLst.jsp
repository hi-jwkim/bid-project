<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"			prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"			prefix="paging" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">협력업체 목록</span>
	</div>
	<div class="card-header p-2">
		
		<form id="formSearch" name="formSearch">
			<input type="hidden" name="mnId" value="${param.mnId}" />

			<div class="row">
				<div class="col-md-3 col-12 ps-md-2 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
<%--						<label class="form-label mb-0">사업자 번호</label>--%>
<%--						<input type="text" name="userId" value="${param.userId}" class="form-control" autocomplete="off" title="사업자번호" placeholder="사업자번호를 입력해주세요."/>--%>
						<label class="font-label mb-0">회사명(국문)</label>
						<input type="text" name="companyKor" value="${param.companyKor}" class="form-control" autocomplete="off" title="회사명(국문)" placeholder="회사명(국문)을 입력해주세요."/>
					</div>
				</div>
				<div class="col-md-6 col-12 ps-md-0 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="form-size mb-0">담당자 정보</label>
						<input type="text" name="managerInfo" value="${param.managerInfo}" class="form-control" autocomplete="off" title="담당자 정보" placeholder="이름, 전화번호 또는 메일을 입력해주세요."/>
					</div>
				</div>
				<div class="col-md-3 col-12 ps-md-0">
					<label class="d-none d-md-block mt-0">&nbsp;</label>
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
					<col width="8%" />
					<col width="*" />
					<col width="10%" />
<%-- 					<col width="5%" /> --%>
					<col width="8%" />
					<col width="10%" />
					<col width="7%" />
					<col width="10%" />
					<col width="10%" />
					<col width="7%" />
					<col width="7%" />
					<col width="7%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>사업자등록번호</th>
						<th>업체명</th>
						<th>대표자명</th>
<!-- 						<th>업체구분</th> -->
						<th>대표 번호</th>
						<th>대표 이메일</th>
						<th>업체 상태</th>
						<th>가입일자</th>
						<th>수정일자</th>
						<th>추천자</th>
						<th>최종승인자</th>
						<th>로그인 실패</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center" data-href="/member/user/company/sel.do?userKey=${item.userKey}&amp;mnId=${param.mnId}<c:if test="${not empty param.userId}">&amp;userId=${param.userId}</c:if><c:if test="${not empty param.companyKor}">&amp;companyKor=${param.companyKor}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink">${paging:listNumber(pagingInfo, status.count)}</td>
									<td class="hrefLink">${item.userId}</td>
									<td class="text-start hrefLink">${item.companyKor}</td>
									<td class="hrefLink">${item.ceo}</td>
									<td class="hrefLink">${item.tel}</td>
									<td class="hrefLink">${item.email}</td>
									<td class="hrefLink">${code:codeNm('USER',codeLst,'BIZ_STATE',item.bizState,'')}</td>
									<td class="hrefLink">${fn:substring(item.regdate,0,16)}</td>
									<td class="hrefLink">${fn:substring(item.upddate,0,16)}</td>
									<td class="hrefLink">${item.refName}</td>
									<td class="hrefLink">${item.approvalName}</td>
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
								<td colspan="11" class="text-center">협력업체 정보가 없습니다</td>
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