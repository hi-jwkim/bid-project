<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 		prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"					prefix="date" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'SUPERADMIN' || item eq 'ADMIN'}">
			<c:set var="authYn"		value="Y" />
		</c:if>
		<c:if test="${item eq 'USER'}">
			<c:set var="userYn"		value="Y" />
		</c:if>
		<c:if test="${item eq 'MANAGER'}">
			<c:set var="createYn"	value="Y" />
		</c:if>
		<c:if test="${item eq 'COMPANY'}">
			<c:set var="companyYn"	value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder">공지사항 내역</span>
			<div>
				<a href="/bbs/lst.do?mnId=e35bbba2-1cd5-43f4-820a-43ac932cf605&tbl=352bfcd9-e062-451b-8a37-69f74cab7187" class="btn bg-dark text-white py-0">more</a>
			</div>		
		</div>
	</div>
	<div class="card-body p-2">
	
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
						<c:when test="${not empty bbsSearchLst}">
							<c:forEach items="${bbsSearchLst}" var="item" varStatus="status">
								<tr class="text-center" data-href="/bbs/sel.do?tbl=${item.tbl}&code=${item.code}&mnId=e35bbba2-1cd5-43f4-820a-43ac932cf605">
									<td class="hrefLink">${fn:length(bbsSearchLst) - status.index}</td>
									<td class="hrefLink text-start">
										${item.title}
										<c:if test="${date:daysDifference(fn:substring(item.regdate,0,10)) le 3}">
											<small class="bg-dark newBadgeSize ms-2 rounded"><span class="text-yellow">신규</span></small>
										</c:if>
									</td>
									<td class="hrefLink">${item.userName}</td>	
									<td class="hrefLink">${fn:substring(item.regdate,0,16)}</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="4" class="text-center">작성되어 있는 게시물이 없습니다.</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>
	</div>
</div>


<c:if test="${authYn eq 'Y' || userYn eq 'Y'}">
	<div class="card border border-dark border-opacity-50 shadow-none mb-1">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder">협력업체 신청 내역</span>
				<div>
					<a href="/member/user/company/application/lst.do?mnId=e715c56f-df51-43a9-8be9-5d847d9648e5" class="btn bg-dark text-white py-0">more</a>
				</div>		
			</div>
		</div>
		<div class="card-body p-2">
		
			<div class="table-responsive">
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="10%" />
						<col width="*" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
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
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanySearchLst}">
								<c:forEach items="${userCompanySearchLst}" var="item" varStatus="status">
									<tr class="text-center" data-href="/member/user/company/application/sel.do?userKey=${item.userKey}&mnId=e715c56f-df51-43a9-8be9-5d847d9648e5">
										<td class="hrefLink">${fn:length(userCompanySearchLst) - status.index}</td>
										<td class="hrefLink">${item.userId}</td>
										<td class="hrefLink text-start">${item.companyKor}</td>
										<td class="hrefLink">${item.ceo}</td>
										<td class="hrefLink">${item.tel}</td>
										<td class="hrefLink">${item.email}</td>
										<td class="hrefLink">${code:codeNm('USER',codeLst,'COMPANY_TYPE',item.companyType,'')}</td>
										<td class="hrefLink">
											<c:choose>
												<c:when test="${item.approval eq '02'}">
													<strong class="text-success">${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}</strong>
												</c:when>
												<c:when test="${item.approval eq '04'}">
													<span class="text-danger">${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}</span>
												</c:when>
												<c:otherwise>
													${code:codeNm('USER',codeLst,'APPROVAL',item.approval,'')}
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
</c:if>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder">진행중인 입찰 내역</span>
			<div>
				<a href="/project/bidding/lst.do?mnId=cb9476de-8f5a-4714-8210-7b40f803ef52" class="btn bg-dark text-white py-0">more</a>
			</div>		
		</div>
	</div>
	<div class="card-body p-2">
	
		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="20%" />
					<col width="*" />
					<col width="10%" />
					<col width="5%" />
					<col width="10%" />
					<col width="10%" />
					<col width="10%" />
					<col width="6%" />
					<col width="6%" />
					<col width="6%" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>입찰 제목</th>
						<th>프로젝트 이름</th>
						<th>프로젝트 번호</th>
						<th>종류</th>
						<th>발주처</th>
						<th>견적 시작일</th>
						<th>견적 종료일</th>
						<th>공고일</th>
						<th>상태</th>
						<th>견적 참여</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty projectBidSearchLst}">
							<c:forEach items="${projectBidSearchLst}" var="item" varStatus="status">
								<tr class="text-center" data-href="/project/bidding/sel.do?projectNo=${item.projectNo}&bidNo=${item.bidNo}&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52">
									<td class="hrefLink">${fn:length(projectBidSearchLst) - status.index}</td>
									<td class="hrefLink text-start">
										${item.bidTitle}
										<c:if test="${date:daysDifference(fn:substring(item.regdate,0,10)) le 3}">
											<small class="bg-dark newBadgeSize ms-2 rounded"><span class="text-yellow">신규</span></small>
										</c:if>
									</td>
									<td class="hrefLink text-start">${item.jobName}</td>
									<td class="hrefLink">${item.jobNo}</td>
									<td class="hrefLink">${code:codeNm('PROJECT',codeLst,'BID_TYPE',item.bidType,'')}</td>
									<td class="hrefLink">${item.orderCompName}</td>
									<td class="hrefLink">${item.bidBegin}</td>
									<td class="hrefLink">${item.bidEnd}</td>
									<td class="hrefLink">${fn:substring(item.regdate,0,10)}</td>
									<td class="hrefLink">${code:codeNm('PROJECT',codeLst,'BID_STATE',item.bidState,'')}</td>
									<td>
										<c:choose>
											<c:when test="${companyYn eq 'Y'}">
												<c:if test="${item.participationCount gt 0}">
													참여
												</c:if>
											</c:when>
											<c:otherwise>
												<c:choose>
													<c:when test="${item.bidType eq '01'}">
														<%--// 공개 입찰 //--%>
														공개 : ${item.estimateCount}
													
													</c:when>
													<c:otherwise>
														<%--// 지명 입찰 //--%>
														지명 : ${item.estimateCount} / ${item.cnoCount}
													</c:otherwise>
												</c:choose>
											</c:otherwise>
										</c:choose>										
									</td>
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

<c:if test="${userYn ne 'Y'}">
	<div class="card border border-dark border-opacity-50 shadow-none mb-1">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder">진행중인 계약 내역</span>
				<div>
					<a href="/project/contract/lst.do?mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5" class="btn bg-dark text-white py-0">more</a>
				</div>		
			</div>
		</div>
		<div class="card-body p-2">
	
			<div class="table-responsive">
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="*" />
						<col width="10%" />
						<col width="5%" />
						<col width="20%" />
						<col width="10%" />
						<col width="7%" />
						<col width="7%" />
						<col width="10%" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>순번</th>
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
							<c:when test="${not empty projectContractSearchLst}">
								<c:forEach items="${projectContractSearchLst}" var="item" varStatus="status">
									<tr class="text-center" data-href="/project/contract/sel.do?projectNo=${item.projectNo}&contractNo=${item.contractNo}&mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5">
										<td class="hrefLink">${fn:length(projectContractSearchLst) - status.index}</td>
										<td class="hrefLink text-start">${item.jobName}</td>
										<td class="hrefLink">${item.companyKor}</td>
										<td class="hrefLink">${item.cnoManagerNm}</td>
										<td class="hrefLink text-start">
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
</c:if>