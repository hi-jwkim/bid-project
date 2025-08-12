<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"			prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"					prefix="file" %>
<%@ taglib uri="/WEB-INF/tlds/XssTaglib.tld"					prefix="xss" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:import url="/project/bidding/info.do">
	<c:param name="projectNo"	value="${param.projectNo}" />
	<c:param name="bidNo"		value="${param.bidNo}" />
	<c:param name="mnId"		value="${param.mnId}" />
</c:import>

<c:if test="${projectBidSel.bidIsWithinRange eq 'Y' || projectBidSel.bidIsWithinRange eq 'E'}">

	<c:if test="${projectBidSel.bidType eq '02'}">
	
		<div class="card border border-dark border-opacity-50 shadow-none mb-3">
			<div class="card-header bg-light p-2">
				<div class="d-flex justify-content-between align-items-center">
					<span class="mb-0 fw-bolder fs-lg">지명 업체 현황</span>
					<span>
						<%--
							재견적일 경우에만 지명 업체 추가, 견적제외된 업체는 추가 불가능
						--%>
	
						<c:set var="cnoNotOutTotal" value="0" />
						<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
							<c:if test="${item.cnoState ne 'O'}">
								<c:set var="cnoNotOutTotal" value="${cnoNotOutTotal+1}" />
							</c:if>
						</c:forEach>

<%--						<c:if test="${projectBidSel.bidState eq 'BI'}">--%>
<%--							<button type="button" name="submitReqBatchReSend" class="btn btn-outline-dark bg-dark text-white py-1">--%>
<%--								<small>참여 요청 일괄 발송</small>--%>
<%--							</button>--%>
<%--						</c:if>--%>
	
						<c:if test="${projectBidSel.bidState eq 'RE' }">
							<c:if test="${cnoNotOutTotal le 1}">
								<button type="button" name="addCompanySearch" class="btn btn-outline-dark bg-dark text-white py-1">업체 추가</button>
							</c:if>					
						</c:if>
	
					</span>
				</div>
			</div>
			<div class="card-body px-md-2 px-2 pt-md-2 pt-2 pb-md-0 pb-0">
				<div class="row companyInfo">
					<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
						<div class="row companyInfo">
							<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
								<form id="frm6" name="frm6">
									<ul class="list-cno list-group list-group-bordered pt-0">
										<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
											<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2" style="background:#f9fafb">
												<span>
													<c:choose>
														<c:when test="${item.cnoState eq 'O'}">
															<del>${item.userId} - <strong>${item.companyKor}</strong></del>
															-
															<c:choose>
																<c:when test="${not empty item.giveupRegdate}">
																	<strong class="text-danger">견적 포기</strong>
																	<input type="hidden" name="giveupCno" value="${item.cno}" />
																	<button type="button" name="giveupReason" class="badge bg-dark text-pink-600 ms-1 pt-1">포기 사유</button>
																</c:when>
																<c:otherwise>
																	<strong class="text-danger">견적 제외</strong>
																</c:otherwise>
															</c:choose>
														</c:when>
														<c:otherwise>
															<input type="hidden" name="nominateCno" value="${item.cno}" />
															${item.userId} - <strong>${item.companyKor}</strong>
<%--															<c:if test="${item.cnoState ne 'O' and projectBidSel.bidState eq 'BI'}">--%>
<%--																<button type="button" name="submitReqReSend" class="btn btn-sm btn-outline-dark bg-dark text-white py-0 px-1 ms-2" >--%>
<%--																	<i class="icon-envelop2" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true" title="참여 요청 재발송">--%>
<%--																		<input type="hidden" name="companyKor" value="${item.companyKor}"/>--%>
<%--																		<input type="hidden" name="projectNo" value="${item.projectNo}" />--%>
<%--																		<input type="hidden" name="bidNo" value="${item.bidNo}" />--%>
<%--																	</i>--%>
<%--																</button>--%>
<%--															</c:if>--%>
														</c:otherwise>
													</c:choose>
												</span>
												<span class="pe-2"></span>
											</li>
										</c:forEach>
									</ul>
								</form>
							</div>
						</div>				
					</div>
				</div>				
			</div>
		</div>
	
		<div id="modal-giveup-reason" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-dialog-centered">
				<div class="modal-content">
		
					<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
						<span class="mb-0 fw-bolder fs-lg">견적 포기 사유</span>
						<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
					</div>
					<div class="modal-body p-2">
	
						<div class="card mb-0" style="min-height: 200px;">
							<div class="card-body px-2 py-2">
								<span class="reason"></span>
							</div>
						</div>	
	
					</div>
					<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
						<button type="button" name="close" class="btn btn-light close hte-button-75">닫기</button>
					</div>
	
				</div>
			</div>
		</div>
	
	</c:if>

	<%--//
		입찰 기간 중이거나 입찰 기간이 종료되었을 경우
	//--%>
	
	<%@ include file="projectBiddingManagerFinalEstimate.jsp" %>
	
	<c:choose>
		<c:when test="${projectBidSel.bidTbeYn eq 'Y'}">
			<%--//
				TBE 포함 일 경우
			//--%>

			<c:choose>
				<c:when test="${projectBidSel.bidType eq '01'}">
					<%--// 공개 입찰 일 경우 //--%>
					<%@ include file="projectBiddingManagerTbePublic.jsp" %>
				</c:when>
				<c:otherwise>
					<%--// 지명 입찰 일 경우 //--%>
					<%@ include file="projectBiddingManagerTbeCno.jsp" %>
				</c:otherwise>
			</c:choose>						
		
			<%--//
				TBE 포함 일 경우, End
			//--%>
		</c:when>
		<c:otherwise>
			<%--//
				TBE 포함이 아닐 경우
			//--%>
		
			<c:choose>
				<c:when test="${projectBidSel.bidType eq '01'}">
					<%--// 공개 입찰 일 경우 //--%>
					<%@ include file="projectBiddingManagerTbeNoPublic.jsp" %>
				</c:when>
				<c:otherwise>
					<%--// 지명 입찰 일 경우 //--%>
					<%@ include file="projectBiddingManagerTbeNoCno.jsp" %>
				</c:otherwise>
			</c:choose>						
		
			<%--//
				TBE 포함이 아닐 경우, End
			//--%>
		</c:otherwise>
	</c:choose>
	
</c:if>


<div id="modal-estimate" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">

			<form id="frm4" name="frm4" onsubmit="return false;">
				<input type="hidden" name="mnId"			value="${param.mnId}" />
				<input type="hidden" name="projectNo"		value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo"			value="${projectBidSel.bidNo}" />
				<input type="hidden" name="bidOrder"		value="${projectBidSel.bidOrder}" />
				<input type="hidden" name="estimateOrder"	value="${projectBidSel.estimateOrder}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">재견적</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-1 pb-2">
							<label class="form-label mb-0">재견적 종료일</label>
							<div class="input-group">
								<input type="text" name="bidEnd" min="10" maxlength="10" class="form-control start minDate" autocomplete="off" title="재견적 종료일" placeholder="재견적 종료일" readonly="readonly" />
								<button type="button" name="calendar" class="btn btn-light bg-white bidEnd"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="reRequest" class="btn btn-dark">재견적 요청</button>
					<button type="button" name="close" class="btn btn-light close">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>

<div id="modal-final-estimate" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">

			<form id="frm7" name="frm7" onsubmit="return false;">
				<input type="hidden" name="mnId"			value="${param.mnId}" />
				<input type="hidden" name="projectNo"		value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo"			value="${projectBidSel.bidNo}" />
				<input type="hidden" name="bidOrder"		value="${projectBidSel.bidOrder}" />
				<input type="hidden" name="estimateOrder"	value="${projectBidSel.estimateOrder}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">최종견적</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-1 pb-2">
							<label class="form-label mb-0">최종견적 종료일</label>
							<div class="input-group">
								<input type="text" name="bidEnd" min="10" maxlength="10" class="form-control" autocomplete="off" title="최종견적 종료일" placeholder="최종견적 종료일" readonly="readonly" />
								<button type="button" name="calendar" class="btn btn-light bg-white bidEnd"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="feRequest" class="btn btn-dark">최종견적 요청</button>
					<button type="button" name="close" class="btn btn-light close">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>

<div id="modal-company" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-xl">
		<div class="modal-content">

			<form id="frm5" name="frm5" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="projectNo" value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
				<c:if test="${projectBidSel.bidState eq 'RE'}">
					<input type="hidden" name="bidOrder" value="${projectBidSel.bidOrder}" />
				</c:if>

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">업체 찾기</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-md-3 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label mb-0">검색</label>
							<select name="schKeyWord" class="form-select">
								<option value="companyKor" <c:if test="${param.schKeyWord eq 'companyKor'}">selected</c:if>>회사명(국문)</option>
								<option value="companyEng" <c:if test="${param.schKeyWord eq 'companyEng'}">selected</c:if>>회사명(영문)</option>
								<option value="userId" <c:if test="${param.schKeyWord eq 'userId'}">selected</c:if>>사업자 번호</option>
								<option value="ceo" <c:if test="${param.schKeyWord eq 'ceo'}">selected</c:if>>대표자명</option>
							</select>
						</div>
						<div class="col-md-7 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
							<label class="form-label mb-0">검색어</label>
							<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="검색어" />
						</div>
						<div class="col-md-2 col-12 ps-md-0 pb-md-2 pb-2">
							<div>
								<label class="d-none d-md-block mt-0">&nbsp;</label>
								<button type="button" name="search" class="btn btn-dark col-12">검색</button>
							</div>
						</div>
					</div>

					<div class="row mb-2 cnoList"></div>

					<div class="row mb-2 cnoListTemp display-none">
						<div class="col-md-auto col-6">
							<input type="hidden" name="tmpCno" value="" />
							<span class="tmpCnoName"></span>
							<i class="ph-trash me-4" style="cursor:pointer"></i>
						</div>
					</div>

					<div id="tableInfo" class="row">


					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="selected" class="btn btn-dark hte-button-75">추가</button>
					<button type="button" name="close" class="btn btn-light close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>

