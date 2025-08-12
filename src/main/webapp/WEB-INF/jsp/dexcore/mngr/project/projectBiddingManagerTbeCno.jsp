<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<c:if test="${projectBidSel.bidState ne 'BI' && projectBidSel.bidOrder gt 0}">

	<div class="card border border-dark border-opacity-50 shadow-none mb-3">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">
					TBE 실행 입찰 견적
				</span>
				<div class="d-inline-flex pe-2 align-items-center">
					<c:if test="${empty projectBidSel.estimateOrder}">

						<c:if test="${projectBidSel.reguser eq user.getUserInfoVO().uno || projectBidSel.createUno eq user.getUserInfoVO().uno}">
							<c:if test="${projectBidSel.bidTbeYn eq 'Y'}">

								<c:if test="${projectBidSel.bidState eq 'ET'}">

									<c:set var="cnoNotOutTotal" value="0" />
									<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
										<c:if test="${empty item.estimateOrder}">
											<c:if test="${item.bidOrder eq projectBidSel.bidOrder}">
												<c:if test="${item.cnoState ne 'O'}">
													<c:set var="cnoNotOutTotal" value="${cnoNotOutTotal+1}" />
												</c:if>
											</c:if>
										</c:if>
									</c:forEach>

									<%--// 견적 종료 상태이며, TBE 포함일 경우 --%>
									<c:if test="${cnoNotOutTotal != 0}">
										<button type="button" name="lbRequest" class="btn btn-outline-dark bg-dark text-white py-1 mx-1">TBE 시작</button>
										<c:if test="${projectBidSel.bidOrder gt 0}">
											<button type="button" name="feFormRequest" class="btn btn-outline-dark bg-dark text-white py-1 me-1">최종견적</button>
										</c:if>
									</c:if>

									<button type="button" name="rtRequest" class="btn btn-outline-dark bg-dark text-white py-1">유찰</button>
									
								</c:if>

								<c:if test="${projectBidSel.bidState eq 'LE'}">
									<button type="button" name="reFormRequest" class="btn btn-outline-dark bg-dark text-white py-1">재견적</button>
									<c:if test="${projectBidSel.bidOrder gt 0}">
										<button type="button" name="feFormRequest" class="btn btn-outline-dark bg-dark text-white py-1 mx-1">최종견적</button>
									</c:if>
								</c:if>

								<c:if test="${projectBidSel.bidState eq 'LB'}">
									<%--// 
										LE 평가 시작을 했을 경우, 등록된 결과서가 전부 등록되어야 LE 평가 종료가 가능 
									//--%>
									<button type="button" name="leRequest" class="btn btn-outline-dark bg-dark text-white py-1">TBE 종료</button>
								</c:if>

								<c:if test="${projectBidSel.bidState eq 'RE'}">
									<%--//	1차 및 재견적 상태	//--%>
									
									<c:set var="estimateTotal" value="0" />
									<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
										<c:if test="${empty item.estimateOrder}">
											<c:if test="${item.bidOrder eq projectBidSel.bidOrder}">
												<c:if test="${not empty item.estimateId}">
													<c:set var="estimateTotal" value="${estimateTotal+1}" />
												</c:if>
											</c:if>
										</c:if>
									</c:forEach>
									
									<c:set var="cnoNotOutTotal" value="0" />
									<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
										<c:if test="${empty item.estimateOrder}">
											<c:if test="${item.cnoState ne 'O'}">
												<c:set var="cnoNotOutTotal" value="${cnoNotOutTotal+1}" />
											</c:if>
										</c:if>
									</c:forEach>			

									<c:if test="${cnoNotOutTotal eq estimateTotal}">
										<%--//
											제출 가능한 업체와 견적 제출한 업체가 동일할 경우, 견적 종료 버튼이 나옴
										//--%>
										<button type="button" name="etRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-1"><c:if test="${projectBidSel.bidOrder gt 1}">재</c:if>견적 종료</button>
									</c:if>
								</c:if>


							</c:if>
						</c:if>
						
						
						
					</c:if>

					<div class="d-inline-flex pe-0">
						<a class="text-body ms-2" data-card-action="collapse">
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
		</div>
		<div class="collapse <c:choose><c:when test="${empty projectBidSel.estimateOrder}">show</c:when><c:otherwise>hide</c:otherwise></c:choose>">
			<div class="card-body px-md-2 px-2 pt-md-2 pt-2 pb-md-1 pb-0">

				<form id="frm3" name="frm3" onsubmit="return false;">
	
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" value="${projectBidSel.projectNo}" />
					<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
					<input type="hidden" name="bidOrder" value="${projectBidSel.bidOrder}" />
					<input type="hidden" name="estimateOrder" value="${projectBidSel.estimateOrder}" />
					<input type="hidden" name="temp" />
					
					<c:set var="loopOrder"	value="1" />
					<c:forEach var="order" begin="1" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
						<c:if test="${((projectBidSel.bidOrder) - order) ne projectBidSel.bidOrder}">
							<c:set var="loopOrder"	value="${(projectBidSel.bidOrder+1) - order}" />
							<legend class="fs-base fw-bold border-bottom <c:if test="${loopOrder ne projectBidSel.bidOrder}">pt-md-2</c:if> pb-md-1 pb-1"><span class="text-danger">${loopOrder}</span> 차 - 입찰 내역</legend>
	
							<div class="col-12 pe-md-0 pe-0 pb-md-1 pb-2">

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
														
															<div class="col-12 pe-md-0 pe-2 pb-md-0 pb-1">

																<div class="row pb-0">

																	<c:choose>
																		<c:when test="${projectBidSel.bidIsWithinRange eq 'Y' && projectBidSel.bidState eq 'RE' && projectBidSel.bidOrder eq loopOrder}">
																			<%--
																				입찰 기간 중, 입찰 생성, 재견적 일 경우
																			 --%>
																			<c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">
																				<input type="hidden" name="submitCno" value="${item.cno}" />
																			</c:if>

																			<div class="col-md-2 col-12 ps-md-2 pe-md-1 px-2">
																				<label class="form-label fw-bold mb-0">업체명</label>
																				<c:if test="${item.cnoState eq 'O'}">
																					- <strong class="text-danger">견적 제외</strong>
																				</c:if>
																				<div class="border p-2 rounded" style="background:#ffffff">
																					<div class="pt-0">
																						${item.companyKor}
																					</div>																			
																				</div>																							
																			</div>
																			
																			<div class="col-md-2 col-12 px-md-1 px-2">
																				<label class="form-label fw-bold mb-0">TBE 평가서</label>
																				<div class="border rounded pe-md-1" style="background:#ffffff">

																					<c:choose>
																						<c:when test="${empty item.resultId}">

																							<div class="py-2 px-2 text-center">
																								&nbsp;
																							</div>
																						
																						</c:when>
																						<c:otherwise>
																						
																							<c:set var="fileCnt" value="0" />
																							<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																								<c:if test="${item.resultId eq item3.linkId}">
																									<c:if test="${item3.gubun eq '04'}">
																										<c:set var="fileCnt" value="${fileCnt + 1}" />
																									</c:if>
																								</c:if>
																							</c:forEach>
																							
																							<c:choose>
																								<c:when test="${fileCnt ne 0}">
																									<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																										<c:if test="${item.resultId eq item3.linkId}">
																											<c:if test="${item3.gubun eq '04'}">

																												<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2 <c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">result-list</c:if>">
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
																									<div class="py-2 px-2 text-center">
																										<span>등록된 결과서가 없습니다</span>
																									</div>
																								</c:otherwise>
																							</c:choose>
									
																						</c:otherwise>
																					</c:choose>
																				</div>
																			</div>
																			<c:set var="colMd1" value="ps-md-1 pe-md-2 px-2"/>
																			<c:if test="${not empty item.estimateId}">
																				<c:set var="colMd1" value="px-md-1 px-2"/>
																			</c:if>


																			<div class="col-md-2 col-12 ${colMd1}">
																				<label class="form-label fw-bold mb-0">TBE 평가</label>
																				<div class="border p-2 rounded" style="background:#ffffff">
																					<div class="pt-0">
																						<c:choose>
																							<c:when test="${empty item.resultId}">
																								&nbsp;
																							</c:when>
																							<c:otherwise>
																								<c:choose>
																									<c:when test="${item.inappropriateYn eq 'Y'}"><span class="text-danger">부적합(견적제외)</span></c:when>
																									<c:otherwise>적합</c:otherwise>
																								</c:choose>
																							</c:otherwise>
																						</c:choose>
																					</div>
																				</div>
																			</div>

																			<c:if test="${item.cnoState ne 'O'}">
																				<c:choose>
																					<c:when test="${not empty item.estimateId}">
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">재견적 금액</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적종료 이후 공개
																							</div>
																						</div>
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">견적서(price)</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적종료 이후 공개
																							</div>
																						</div>
																						<div class="col-md-2 col-12 ps-md-1 pe-md-2 px-2">
																							<label class="form-label fw-bold mb-0">금액이 없는 재견적서(unprice)</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적종료 이후 공개
																							</div>
																						</div>
																					</c:when>
																					<c:otherwise>
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">재견적 금액</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적서 제출 전
																							</div>
																						</div>
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">견적서(price)</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적서 제출 전
																							</div>
																						</div>
																						<div class="col-md-2 col-12 ps-md-1 pe-md-2 px-2">
																							<label class="form-label fw-bold mb-0">금액이 없는 재견적서(unprice)</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								견적서 제출 전
																							</div>
																						</div>
																					</c:otherwise>
																				</c:choose>
																			</c:if>

																			<%--
																				입찰 기간 중, 입찰 생성, 재견적 일 경우, end
																			 --%>
																		</c:when>
																		<c:otherwise>
																			<%--
																				견적 종료 상태 일 경우
																			 --%>
																			<div class="col-md-2 col-12 ps-md-2 pe-md-1 px-2">
																				<label class="form-label fw-bold mb-0">
																					업체명
																				</label>
																				<c:if test="${item.cnoState eq 'SB'}">
																					- <strong class="text-success">최종 낙찰</strong>
																				</c:if>
																				<c:if test="${item.cnoState eq 'O'}">
																					- <strong class="text-danger">견적 제외</strong>
																				</c:if>
																				<div class="border p-2 rounded" style="background:#ffffff">
																					<div class="pt-0">

																						<c:choose>
																							<c:when test="${projectBidSel.bidOrder eq item.bidOrder && projectBidSel.estimateOrder eq item.estimateOrder}">
																								<c:choose>
																									<c:when test="${projectBidSel.bidState eq 'ET' || projectBidSel.bidState eq 'LE' || projectBidSel.bidState eq 'FE'}">
																										<div class="form-check form-check-inline">
																											<input type="hidden" name="bidMoney" value="${item.bidMoney}" />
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

																			<div class="col-md-2 col-12 px-md-1 px-2">
																				<c:choose>
																					<c:when test="${item.inappropriateYn eq 'Y'}">
																						<label class="form-label fw-bold mb-0">TBE 평가</label>
																						<div class="border p-2 rounded" style="background:#ffffff">
																							<div class="pt-0">
																								<c:choose>
																									<c:when test="${empty item.resultId}">
																										&nbsp;
																									</c:when>
																									<c:otherwise>
																										<c:if test="${item.inappropriateYn eq 'Y'}"><span class="text-danger">부적합<c:if test="${item.tempCnoState eq 'O' || item.cnoState eq 'O'}">(견적제외)</c:if></span></c:if>
																									</c:otherwise>
																								</c:choose>
																							</div>
																						</div>
																					</c:when>
																					<c:otherwise>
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
																					</c:otherwise>
																				</c:choose>
																			</div>
																			<div class="col-md-2 col-12 px-md-1 px-2">
																				<label class="form-label fw-bold mb-0">TBE 평가서</label>
																				<div class="border <c:if test="${empty item.resultId}">p-2</c:if> rounded le-result" style="background:#ffffff">
																					<div class="pt-0">
																						<c:choose>
																							<c:when test="${empty item.resultId}">
																								TBE평가 진행중입니다.
																							</c:when>
																							<c:otherwise>

																								<c:set var="fileCnt" value="0" />
																								<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																									<c:if test="${item.resultId eq item3.linkId}">
																										<c:if test="${item3.gubun eq '04'}">
																											<c:set var="fileCnt" value="${fileCnt + 1}" />
																										</c:if>
																									</c:if>
																								</c:forEach>

																								<c:choose>
																									<c:when test="${fileCnt ne 0}">
																										<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																											<c:if test="${item.resultId eq item3.linkId}">
																												<c:if test="${item3.gubun eq '04'}">
																													<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2 <c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">result-list</c:if>">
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
																										<div class="py-2 px-2 text-center">
																											<span>등록된 결과서가 없습니다</span>
																										</div>
																									</c:otherwise>
																								</c:choose>

																							</c:otherwise>
																						</c:choose>
																					</div>

																				</div>
																			</div>

																			<c:if test="${empty item.resultId}">
																				<input type="hidden" name="cno" value="${item.cno}" />
																			</c:if>
																			
																			<c:choose>
																				<c:when test="${projectBidSel.bidOrder ne loopOrder || projectBidSel.bidState eq 'ET' || projectBidSel.bidState eq 'FE' || projectBidSel.bidState eq 'FT' || projectBidSel.bidState eq 'SB' || projectBidSel.bidState eq 'RT'}">

																				 	<c:if test="${(item.cnoState ne 'O' || not empty item.estimateId) and not empty item.bidMoney}">
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">재견적 금액</label>
																							<div class="border p-2 rounded" style="background:#ffffff">
																								<fmt:formatNumber value="${item.bidMoney}" type="number"/>&nbsp;
																							</div>
																						</div>
																						<div class="col-md-2 col-12 px-md-1 px-2">
																							<label class="form-label fw-bold mb-0">견적서(price)</label>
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
																						<div class="col-md-2 col-12 ps-md-1 pe-md-2 px-2">
																							<label class="form-label fw-bold mb-0">금액이 없는 재견적서(unprice)</label>
																							<div class="border rounded pe-md-1" style="background:#ffffff">

																								<c:set var="fileCnt" value="0" />
																								<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																									<c:if test="${item.estimateId eq item3.linkId}">
																										<c:if test="${item3.gubun eq '03'}">
																											<c:set var="fileCnt" value="${fileCnt + 1}" />
																										</c:if>
																									</c:if>
																								</c:forEach>
																								<c:choose>
																									<c:when test="${fileCnt ne 0}">
																										<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																											<c:if test="${item.estimateId eq item3.linkId}">
																												<c:if test="${item3.gubun eq '03'}">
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


																					</c:if>
																			 	</c:when>
																			 	<c:otherwise>
																			 	


																					<div class="col-md-2 col-12 ps-md-1 ps-2 pe-md-0 pe-2 pb-1">
																					
																						<c:if test="${projectBidSel.bidOrder eq loopOrder && projectBidSel.bidState eq 'LB'}">
																							<input type="hidden" name="cno" value="${item.cno}" />
																							<label class="form-label fw-bold mb-0">&nbsp;</label>
		
																							<c:choose>
																								<c:when test="${item.inappropriateYn eq 'Y'}">
																									<%--
																										부적합 일 경우, 
																									--%>
																									<c:choose>
																										<c:when test="${item.tempCnoState eq 'O'}">
																											<button type="button" name="eliminateCancelRequest" class="btn btn-outline-dark bg-dark text-white col-12 mt-0 py-1 temp" style="height:42px">견적 제외 취소</button>
																										</c:when>
																										<c:otherwise>
																											<input type="hidden" name="estimateException" value="N" />
																											<button type="button" name="eliminateRequest" class="btn btn-outline-dark bg-dark text-white col-12 mt-0 py-1 temp" style="height:42px">견적 제외</button>
																										</c:otherwise>
																									</c:choose>
																								</c:when>
																								<c:otherwise>
																									<%--
																										부적합이 아닐 경우, 핑퐁 치면서 부적합이고 견적 제외였다가, 부적합 취소를 했을 경우 
																									--%>					
																									<c:if test="${item.tempCnoState eq 'O'}">
																										<input type="hidden" name="inappropriateException" value="N" />
																										<button type="button" name="eliminateCancelRequest" class="btn btn-outline-dark bg-dark text-white col-12 mt-0 py-1 temp" style="height:42px">견적 제외 취소</button>
																									</c:if>
																								</c:otherwise>
																							</c:choose>
		
																						</c:if>
																					</div>
																			 	
																			 	</c:otherwise>
																			</c:choose>
																			<%--
																				견적 종료 상태 일 경우, end
																			 --%>
																		</c:otherwise>
																	</c:choose>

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
	
						</c:if>
					</c:forEach>
				</form>



			</div>
		</div>
	</div>

</c:if>



<div class="card border border-dark border-opacity-50 shadow-none mb-3">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">
				초기 입찰 견적
			</span>
			<div class="d-inline-flex pe-2">
				<c:if test="${empty projectBidSel.estimateOrder}">
					<c:if test="${projectBidSel.reguser eq user.getUserInfoVO().uno || projectBidSel.createUno eq user.getUserInfoVO().uno}">
						
						<c:if test="${projectBidSel.bidState eq 'BI'}">

							<c:set var="estimateTotal" value="0" />
							<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
								<c:if test="${empty item.estimateOrder}">
									<c:if test="${item.bidOrder eq projectBidSel.bidOrder}">
										<c:set var="estimateTotal" value="${estimateTotal+1}" />
									</c:if>
								</c:if>
							</c:forEach>


							<%--
								// 견적 제외되지 않을 수량과 제출된 견적서 수량이 같을 경우, 지정된 업체가 전부 제출했다고 판단 
							 --%>
							<c:set var="cnoNotOutTotal" value="0" />
							<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
								<c:if test="${empty item.estimateOrder}">
									<c:if test="${item.cnoState ne 'O'}">
										<c:set var="cnoNotOutTotal" value="${cnoNotOutTotal+1}" />
									</c:if>
								</c:if>
							</c:forEach>			

							<c:if test="${cnoNotOutTotal eq estimateTotal}">
								<button type="button" name="etRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-1">견적 종료</button>
							</c:if>

						</c:if>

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
									<%--
										제출한 견적서가 한건도 없을 경우 유찰 버튼만 보이도록 처리
									 --%>
									<button type="button" name="rtRequest" class="btn btn-outline-dark bg-dark text-white mx-1 py-0">유찰</button>
								</c:when>
								<c:otherwise>
									<%--// 견적 종료 상태이며, TBE 포함일 경우 --%>
									<c:if test="${projectBidSel.bidOrder eq 0}">
										<button type="button" name="lbRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-1">TBE 시작</button>
										<button type="button" name="rtRequest" class="btn btn-outline-dark bg-dark text-white py-0">유찰</button>
									</c:if>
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
		<div class="card-body px-md-2 px-2 pt-md-2 pt-2 pb-md-1 pb-0">
			
			
			<form <c:if test="${projectBidSel.bidOrder eq 0}">id="frm3" name="frm3"</c:if> onsubmit="return false;">

				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="projectNo" value="${projectBidSel.projectNo}" />
				<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
				<input type="hidden" name="bidOrder" value="${projectBidSel.bidOrder}" />
				<input type="hidden" name="estimateOrder" value="${projectBidSel.estimateOrder}" />
		
				<c:set var="loopOrder"	value="0" />
				<c:forEach var="order" begin="0" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
					<c:if test="${order eq 0}">
						<c:set var="loopOrder"	value="${order}" />
						<div class="col-12 pe-md-0 pe-0 pb-md-1 pb-2">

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
													
														<div class="col-12 pe-md-0 pe-2 pb-md-0 pb-1">

															<div class="row pb-0">

																<c:choose>
																	<c:when test="${projectBidSel.bidIsWithinRange eq 'Y' && projectBidSel.bidState eq 'BI'}">
																		<%--
																			입찰 기간 중, 입찰 생성, 재견적 일 경우
																		 --%>
																		<c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">
																			<%--// 현재 차수에 제출한 업체 --%>
																			<input type="hidden" name="submitCno" value="${item.cno}" />
																		</c:if>

																		<div class="col-md-2 col-12 ps-md-2 pe-md-1 px-2">
																			<label class="form-label fw-bold mb-0">업체명</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				<div class="pt-0">
																					${item.companyKor}
																				</div>																			
																			</div>																							
																		</div>
																		<div class="col-md-2 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">영업담당자</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				견적종료 이후 공개
																			</div>
																		</div>
																		<div class="col-md-2 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">입찰 금액</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				견적종료 이후 공개
																			</div>
																		</div>
																		<div class="col-md-3 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">견적서(price)</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				견적종료 이후 공개
																			</div>
																		</div>
																		<div class="col-md-3 col-12 ps-md-1 pe-md-2 px-2">
																			<label class="form-label fw-bold mb-0">금액이 없는 견적서(unprice)</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				견적종료 이후 공개
																			</div>
																		</div>
																	
																		<%--
																			입찰 기간 중, 입찰 생성, 재견적 일 경우, end
																		 --%>
																	</c:when>
																	<c:otherwise>
																		<%--
																			견적 종료 상태 일 경우
																		 --%>
																		<div class="col-md-2 col-12 ps-md-2 pe-md-1 px-2">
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
																								<c:when test="${projectBidSel.bidState eq 'LE' || projectBidSel.bidState eq 'FE'}">
																									<div class="form-check form-check-inline">
																										<input type="hidden" name="bidMoney" value="${item.bidMoney}" />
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
																		
																		<div class="col-md-2 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">입찰 금액</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				<fmt:formatNumber value="${item.bidMoney}" type="number"/>&nbsp;
																			</div>																						
																		</div>
																		<div class="col-md-2 col-12 px-md-1 px-2">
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
																		<div class="col-md-3 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">견적서(price)</label>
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
																		<div class="col-md-3 col-12 ps-md-1 pe-md-2 px-2">
																			<label class="form-label fw-bold mb-0">금액이 없는 견적서(unprice)</label>
																			<div class="border rounded pe-md-1" style="background:#ffffff">

																				<c:set var="fileCnt" value="0" />
																				<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																					<c:if test="${item.estimateId eq item3.linkId}">
																						<c:if test="${item3.gubun eq '03'}">
																							<c:set var="fileCnt" value="${fileCnt + 1}" />
																						</c:if>
																					</c:if>
																				</c:forEach>
																				<c:choose>
																					<c:when test="${fileCnt ne 0}">
																						<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																							<c:if test="${item.estimateId eq item3.linkId}">
																								<c:if test="${item3.gubun eq '03'}">
																									<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
																										<input type="hidden" name="linkId" value="${item3.linkId}" />
																										<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																										<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																											<i class="icon-attachment fs-base me-1"></i>
																											${item3.lfile}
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
																	</c:otherwise>
																</c:choose>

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

					</c:if>
				</c:forEach>
			</form>
		</div>		
	</div>		
</div>

<div id="snackbar-bottom"></div>
