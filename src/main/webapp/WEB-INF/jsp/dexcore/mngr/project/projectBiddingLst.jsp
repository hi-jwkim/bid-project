<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"			prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/DateTaglib.tld"					prefix="date" %>
<%@ taglib uri="/WEB-INF/tlds/PagingTaglib.tld"					prefix="paging" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="authYn"		value="N" />
<c:set var="createYn"	value="N" />
<c:set var="leYn"		value="N" />
<c:set var="companyYn"	value="N" />

<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:choose>
			<c:when test="${item eq 'SUPERADMIN' || item eq 'ADMIN' || item eq 'ROOT'}">
				<c:set var="authYn"		value="Y" />
			</c:when>
			<c:when test="${item eq 'MANAGER'}">
				<c:set var="createYn"	value="Y" />
			</c:when>
			<c:when test="${item eq 'COMPANY'}">
				<c:set var="companyYn"	value="Y" />
			</c:when>
			<c:otherwise>
				<c:set var="userYn"		value="Y" />
			</c:otherwise>
		</c:choose>
	</c:forEach>
</c:if>

<c:if test="${not empty user.getUserInfoVO().uno && not empty projectBidSel.leUno}">
	<c:if test="${user.getUserInfoVO().uno eq projectBidSel.leUno}">
		<c:set var="leYn"		value="Y" />
	</c:if>
</c:if>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">입찰 목록</span>
			<div></div>		
		</div>
	</div>
	<div class="card-header px-2 pt-2 pb-1">

		<form id="formSearch" name="formSearch" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<div class="row pb-md-2">
				<div class="col-md-2 col-12 ps-md-2 ps-2 pe-md-1 pe-2 pb-md-0 pb-2">
					<div>
						<label class="fw-bold mb-0">상태</label>
						<select name="searchBidState" class="form-select">
							<option value="" <c:if test="${empty param.searchBidState || param.searchBidState eq ''}">selected</c:if>>전체</option>
							<c:choose>
								<c:when test="${param.mnId eq '349e3b90-4c33-4688-92b4-c83305d02431'}">
									<option value="SB" <c:if test="${param.searchBidState eq 'SB'}">selected</c:if>>낙찰</option>
									<option value="RT" <c:if test="${param.searchBidState eq 'RT'}">selected</c:if>>유찰</option>
								</c:when>
								<c:otherwise>
									<option value="BI" <c:if test="${param.searchBidState eq 'BI'}">selected</c:if>>입찰 등록</option>
									<option value="ET" <c:if test="${param.searchBidState eq 'ET'}">selected</c:if>>견적 종료</option>
									<option value="LB" <c:if test="${param.searchBidState eq 'LB'}">selected</c:if>>TBE 시작</option>
									<option value="LE" <c:if test="${param.searchBidState eq 'LE'}">selected</c:if>>TBE 종료</option>
									<option value="RE" <c:if test="${param.searchBidState eq 'RE'}">selected</c:if>>재견적</option>
									<option value="FE" <c:if test="${param.searchBidState eq 'FE'}">selected</c:if>>최종견적</option>
									<option value="FT" <c:if test="${param.searchBidState eq 'FT'}">selected</c:if>>최종견적 종료</option>
								</c:otherwise>
							</c:choose>
						</select>
					</div>
				</div>
				<div class="col-md-4 col-6 ps-md-0 ps-2 pe-md-1 pe-1 pb-md-0 pb-2">
					<div>
						<label class="fw-bold mb-0">견적일 검색 시작일</label>
						<div class="input-group">
							<input type="text" name="searchStartDate" value="${param.searchStartDate}" min="10" maxlength="10" class="form-control" autocomplete="off" title="시작일자" placeholder="시작일 범위를 입력해주세요."/>
							<button type="button" name="calendar" class="btn btn-light bg-white searchStartDate"><i class="icon-calendar2 fs-base"></i></button>
						</div>
					</div>
				</div>
				<div class="col-md-4 col-6 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-0 pb-2">
					<div>
						<label class="fw-bold mb-0">견적일 검색 종료일</label>
						<div class="input-group">
							<input type="text" name="searchEndDate" value="${param.searchEndDate}" min="10" maxlength="10" class="form-control" autocomplete="off" title="종료일자" placeholder="종료일 범위를 입력해주세요."/>
							<button type="button" name="calendar" class="btn btn-light bg-white searchEndDate"><i class="icon-calendar2 fs-base"></i></button>
						</div>
					</div>
				</div>
			</div>

			<div class="row">

				<div class="col-md-2 col-12 pe-md-1 pe-2f pb-md-0 pb-1">
					<div>
						<label class="form-label fw-bold mb-0">검색 종류</label>
						<select name="schKeyWord" class="form-select">
							<option value="bidTitle" <c:if test="${param.schKeyWord eq 'bidTitle'}">selected</c:if>>입찰 제목</option>
							<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트 이름</option>
							<option value="jobNo" <c:if test="${param.schKeyWord eq 'jobNo'}">selected</c:if>>프로젝트 번호</option>
							<option value="orderCompName" <c:if test="${param.schKeyWord eq 'orderCompName'}">selected</c:if>>발주처</option>
<%--							<c:if test="${param.mnId eq '349e3b90-4c33-4688-92b4-c83305d02431' && (authYn eq 'Y' || createYn eq 'Y' || leYn eq 'Y')}">--%>
<%--								<option value="winnerCompName" <c:if test="${param.schKeyWord eq 'winnerCompName'}">selected</c:if>>낙찰업체</option>--%>
<%--							</c:if>--%>
						</select>
					</div>
				</div>
				<div class="col-md-8 col-12 ps-md-0 ps-2 pe-md-1 pe-2 pb-md-0 pb-2">
					<label class=" fw-bold d-none d-md-block mb-0">검색어</label>
					<input type="text" name="schKeyValue" value="${param.schKeyValue}" class="form-control" autocomplete="off" placeholder="검색어를 입력해주세요"/>
				</div>
				<div class="col-md-1 col-12 ps-md-0 pe-md-1 pb-1">
					<label class=" d-none d-md-block mt-0">&nbsp;</label>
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
					<col width="20%" />
					<col width="*" />
					<col width="10%" />
					<col width="5%" />
					<col width="10%" />
					<col width="5%" />
					<col width="5%" />
					<col width="5%" />
					<col width="6%" />

					<c:if test="${param.mnId eq 'cb9476de-8f5a-4714-8210-7b40f803ef52'}">
						<%--// 나의 진행중인 입찰 //--%>
						<col width="6%" />
					</c:if>

					<c:if test="${param.mnId eq '349e3b90-4c33-4688-92b4-c83305d02431'}">
						<%--// 종료된 입찰 //--%>
						<col width="6%" />
						<col width="6%" />
					</c:if>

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

						<c:if test="${param.mnId eq 'cb9476de-8f5a-4714-8210-7b40f803ef52'}">
							<%--// 나의 진행중인 입찰 //--%>
							<th>견적 참여</th>
						</c:if>

						<c:if test="${param.mnId eq '349e3b90-4c33-4688-92b4-c83305d02431'}">
							<%--// 
								종료된 입찰
							//--%>

							<c:if test="${authYn eq 'Y' || createYn eq 'Y'}">
								<th>낙찰업체</th>
								<th>낙찰금액</th>
							</c:if>

							<c:if test="${companyYn eq 'Y'}">
								<th>입찰결과</th>
								<th>최종견적금액</th>
							</c:if>

						</c:if>

					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty pagingInfo.dataList}">
							<c:forEach items="${pagingInfo.dataList}" var="item" varStatus="status">
								<tr class="text-center"
									data-href="/project/bidding/sel.do?projectNo=${item.projectNo}&bidNo=${item.bidNo}&mnId=${param.mnId}<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if><c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if><c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>">
									<td class="hrefLink">${paging:listNumber(pagingInfo, status.count)}</td>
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
									<c:if test="${param.mnId eq 'cb9476de-8f5a-4714-8210-7b40f803ef52'}">
										<%--// 나의 진행중인 입찰 //--%>
										<td>

											<c:choose>
												<c:when test="${companyYn eq 'Y'}">
													<c:choose>
														<c:when test="${item.giveupCount gt 0}">
															견적 포기
														</c:when>
														<c:otherwise>
															<c:if test="${item.participationCount gt 0}">
																참여
															</c:if>
														</c:otherwise>
													</c:choose>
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
									</c:if>
									<c:if test="${param.mnId eq '349e3b90-4c33-4688-92b4-c83305d02431'}">
										<%--// 
											종료된 입찰
										//--%>
			
										<c:if test="${authYn eq 'Y' || createYn eq 'Y'}">
											<td>${fn:split(item.sbCompany,'@_@')[0]}</td>
											<td><fmt:formatNumber value="${fn:split(item.sbCompany,'@_@')[1]}" type="number"/></td>
										</c:if>
			
										<c:if test="${companyYn eq 'Y'}">
											<td>
												<c:choose>
													<c:when test="${fn:split(item.myCompany,'@_@')[0] eq 'SB'}">낙찰</c:when>
													<c:otherwise>
														<c:if test="${item.bidState eq 'SB'}">미선정</c:if>
													</c:otherwise>
												</c:choose>
											</td>
											<td class="text-end">
												<fmt:formatNumber value="${fn:split(item.myCompany,'@_@')[1]}" type="number"/>
											</td>
										</c:if>
			
									</c:if>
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
	<div class="col-md-12 col-12">
		${paging:pagingText(pagingInfo)}		
	</div>
</div>

