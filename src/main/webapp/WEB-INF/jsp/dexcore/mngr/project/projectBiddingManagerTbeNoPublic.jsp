<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>

<div class="card border border-dark border-opacity-50 shadow-none mb-3">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">
				입찰 내역
			</span>
			<div class="d-inline-flex pe-2">
				<c:if test="${empty projectBidSel.estimateOrder}">
					<c:if test="${projectBidSel.reguser eq user.getUserInfoVO().uno || projectBidSel.createUno eq user.getUserInfoVO().uno}">
						<c:if test="${projectBidSel.bidState eq 'ET'}">
							<c:set var="estimateTotal" value="0" />
							<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
								<c:if test="${empty item.estimateOrder}">
									<c:if test="${item.bidOrder eq projectBidSel.bidOrder}">
										<c:set var="estimateTotal" value="${estimateTotal+1}" />
									</c:if>
								</c:if>
							</c:forEach>
							<c:choose>
								<c:when test="${estimateTotal eq 0}">
									<button type="button" name="rtRequest" class="btn btn-outline-dark bg-dark text-white mx-1 py-0">유찰</button>
								</c:when>
								<c:otherwise>
									<button type="button" name="feFormRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-1">최종견적</button>
									<button type="button" name="scRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-1">낙찰</button>
									<button type="button" name="rtRequest" class="btn btn-outline-dark bg-dark text-white py-0">유찰</button>
								</c:otherwise>
							</c:choose>
						</c:if>
					</c:if>			
				</c:if>
			
				<a class="text-body" data-card-action="collapse">
					<c:choose>
						<c:when test="${empty projectBidSel.estimateOrder}">
							<i class="ph-caret-down"></i>
						</c:when>
						<c:otherwise>
							<i class="ph-caret-up"></i>
						</c:otherwise>
					</c:choose>
				</a>
			</div>
		</div>
	</div>
	<div class="collapse <c:choose><c:when test="${empty projectBidSel.estimateOrder}">show</c:when><c:otherwise>hide</c:otherwise></c:choose>">
		<div class="card-body p-2">
			<form id="frm3" name="frm3" onsubmit="return false;">

				<input type="hidden" name="mnId"			value="${param.mnId}" />
				<input type="hidden" name="projectNo"		value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo"			value="${projectBidSel.bidNo}" />
				<input type="hidden" name="bidOrder"		value="${projectBidSel.bidOrder}" />
				<input type="hidden" name="estimateOrder"	value="${projectBidSel.estimateOrder}" />
				
				<c:set var="loopOrder"	value="0" />
				<c:forEach var="order" begin="0" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
					<c:if test="${projectBidSel.bidOrder eq order}">
						<c:set var="loopOrder"	value="${projectBidSel.bidOrder}" />
						<div class="<c:choose><c:when test="${loopOrder eq 0}">mb-0</c:when><c:otherwise>mb-2</c:otherwise></c:choose> rounded">
							<div class="row pb-0">
								<div class="col-12 pe-md-2 pe-2 pb-md-0 pb-0">

									<c:set var="orderBidCount" value="false" />		
									<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
										<c:if test="${empty item.estimateOrder}">
											<c:if test="${item.bidOrder eq loopOrder}">
												<c:set var="orderBidCount" value="true" />
											</c:if>
										</c:if>
									</c:forEach>

									<c:choose>
										<c:when test="${orderBidCount}">
											<%--// 입찰 내역이 있을 경우 //--%>

											<c:set var="cnt" value="1" />
											<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
												<c:if test="${empty item.estimateOrder}">
													<c:if test="${item.bidOrder eq loopOrder}">

														<div class="border p-2 <c:if test="${cnt ne 1}">mt-md-2 mt-2</c:if> rounded" style="background:#f9fafb;">
															<div class="row me-md-2 pb-0">
																<div class="col-12 pe-md-2 pe-2 pb-md-0 pb-0">
																	<div class="row pb-0">
																		<div class="col-12 pe-md-0 pe-2 pb-md-0 pb-0">
																			<div class="row pb-0">

																				<c:choose>
																					<c:when test="${projectBidSel.bidIsWithinRange eq 'Y' && (projectBidSel.bidState eq 'BI' || projectBidSel.bidState eq 'RE')}">
																						<%--
																							입찰 기간 중, 입찰 생성, 재견적 일 경우
																						 --%>

																						<c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">
																							<%--// 현재 차수에 제출한 업체 --%>
																							<input type="hidden" name="submitCno" value="${item.cno}" />
																						</c:if>
																						<div class="d-flex justify-content-center align-items-center py-md-3">
																							<span type="button" data-bs-toggle="tooltip" data-bs-placement="top"
																								  title="견적종료 이후 조회 가능">${cnt}개 업체 참여</span>
																						</div>
																						<%--
																							입찰 기간 중, 입찰 생성, 재견적 일 경우, end
																						 --%>
																					</c:when>
																					<c:otherwise>
																						<%--
																							견적 종료 상태 일 경우
																						 --%>
																						<div class="col-md-3 col-12 ps-md-2 pe-md-1 px-2">
																							<label class="form-label fw-bold mb-0">
																								업체명
																								<c:if test="${item.cnoState eq 'SB'}">
																									- <strong class="text-success">최종 낙찰</strong>
																								</c:if>
																								<c:if test="${item.cnoState eq 'O'}">
																									- <strong class="text-danger">견적 제외</strong>
																								</c:if>
																							</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								<div class="pt-0">

																									<c:choose>
																										<c:when test="${projectBidSel.bidOrder eq item.bidOrder && projectBidSel.estimateOrder eq item.estimateOrder}">
																											<c:choose>
																												<c:when test="${projectBidSel.bidState eq 'ET' || projectBidSel.bidState eq 'LE' || projectBidSel.bidState eq 'FE'}">
																													<div class="form-check form-check-inline">
																														<input type="hidden" name="bidMoney" value="${item.bidMoney}" />
																														<input type="hidden" name="companyKor" value="${item.companyKor}" />
																														<input type="checkbox" name="arrCno" value="${item.cno}" id="cno_${item.cno}" class="form-check-input form-check-input-dark" checked="checked" <c:if test="${item.cnoState eq 'O'}">disabled="disabled"</c:if> /> 
																														<label class="form-check-label" for="cno_${item.cno}" style="cursor:pointer">${item.companyKor}</label>
																													</div>
																												</c:when>
																												<c:otherwise>
																													${item.companyKor}
																												</c:otherwise>
																											</c:choose>
																										</c:when>
																										<c:otherwise>
																											${item.companyKor}
																										</c:otherwise>
																									</c:choose>

																								</div>
																							</div>
																						</div>
																						<div class="col-md-3 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">입찰 금액</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								<fmt:formatNumber value="${item.bidMoney}" type="number"/>&nbsp;
																							</div>																						
																						</div>
																						<div class="col-md-3 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">영업담당자</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								<c:choose>
																									<c:when test="${not empty item.cnoManager}">
																										<div class="d-flex justify-content-between">
																											<span name="manager-name-duty" class="txt_line_free">
																												${item.cnoManager.userName} ${item.cnoManager.duty}
																											</span>
																											<div>
																												<i class="icon-person" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"
																												   title="${item.cnoManager.userName} ${item.cnoManager.duty}<br />${item.cnoManager.email}<br />${item.cnoManager.tel} <c:if test="${(item.cnoManager.tel ne item.cnoManager.hp)}"><br />${item.cnoManager.hp}</c:if>">
																												</i>
																												<i class="icon-mail5" name="email" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"
																												   title="${item.cnoManager.email}">
																												</i>
																												<i class="icon-phone" name='tel' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"
																												   title="${item.cnoManager.tel}">
																												</i>
																												<c:if test="${item.cnoManager.tel ne item.cnoManager.hp}">
																													<i class="icon-phone2" name='phone' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"
																													   title="${item.cnoManager.hp}">
																													</i>
																												</c:if>
																											</div>
																										</div>
																									</c:when>
																									<c:otherwise>
																										담당자 정보가 없습니다.
																									</c:otherwise>
																								</c:choose>
																							</div>
																						</div>
																						<div class="col-md-3 col-12 ps-md-1 pe-md-2 px-2">
																							<label class="form-label fw-bold mb-0">견적서</label>
																							<div class="border rounded pe-md-1" style="background:#ffffff">
																								<c:set var="fileCnt" value="0" />
																								<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																									<c:if test="${item.estimateId eq item3.linkId}">
																										<c:if test="${item3.gubun eq '02'}">
																											<c:set var="fileCnt" value="${fileCnt + 1}" />
																										</c:if>
																									</c:if>
																								</c:forEach>
																								<c:choose>
																									<c:when test="${fileCnt ne 0}">
																										<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																											<c:if test="${item.estimateId eq item3.linkId}">
																												<c:if test="${item3.gubun eq '02'}">
																													<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
																														<input type="hidden" name="linkId" value="${item3.linkId}" />
																														<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																														<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																															<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																														</a>
																														<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
																													</div>
																												</c:if>
																											</c:if>
																										</c:forEach>
																									</c:when>
																									<c:otherwise>
																										<div class="py-2 px-2">
																											<span>등록된 견적서가 없습니다.</span>
																										</div>
																									</c:otherwise>
																								</c:choose>
																							</div>																						
																						</div>
																						<%--
																							견적 종료 상태 일 경우, end
																						 --%>
																					</c:otherwise>
																				</c:choose>

																			</div>
																		</div>
																	</div>


																</div>
															</div>
														</div>
														<c:set var="cnt" value="${cnt+1}" />
													</c:if>
												</c:if>
											</c:forEach>

											<%--// 입찰 내역이 있을 경우,end //--%>
										</c:when>
										<c:otherwise>
		
											<div class="py-2 px-2 text-center">
												<span>견적서 제출 내역이 없습니다.</span>
											</div>
								
										</c:otherwise>
									</c:choose>

								</div>
							</div>
						</div>

					</c:if>
				</c:forEach>
			</form>
		</div>		
	</div>		
</div>

<div id="snackbar-bottom"></div>