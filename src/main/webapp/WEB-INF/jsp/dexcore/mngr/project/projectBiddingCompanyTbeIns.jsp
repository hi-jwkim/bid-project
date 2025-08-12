<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"	prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 	prefix="fmt" %>

<c:set var="outCheck"			value="false" />	<%--견적 제외가 있는지 체크 --%>
<c:set var="participationCheck"	value="false" />	<%--참여 내역이 있는지 체크 --%>

<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
	<c:if test="${item.cno eq user.getUserInfoVO().cno}">
		<c:if test="${item.cnoState eq 'O'}">
			<c:set var="outCheck" value="true" />
		</c:if>
	</c:if>
</c:forEach>

<c:if test="${not empty user.getUserInfoVO().cno && empty user.getUserInfoVO().uno}">
	<c:if test="${projectBidSel.bidType eq '02'}">
		<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
			<c:if test="${item.cno eq user.getUserInfoVO().cno}">
				<c:if test="${item.cnoState eq 'O' && not empty item.giveupRegdate}">
					<c:set var="giveupReason" value="${item.giveupReason}" />
				</c:if>
			</c:if>
		</c:forEach>
	</c:if>
</c:if>

<c:choose>
	<c:when test="${projectBidSel.bidOrder ne 0 || not empty projectBidSel.estimateOrder}">
		<%--//
			입찰 1차가 아니거나, 최종견적 일 경우
		//--%>
		<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
			<c:if test="${empty item.estimateOrder}">
				<c:if test="${item.cno eq user.getUserInfoVO().cno}">
					<%--//
						입찰에 참여했는지 확인
					//--%>
					<c:set var="participationCheck" value="true" />
				</c:if>
			</c:if>
		</c:forEach>
	</c:when>
	<c:otherwise>
		<%--//
			입찰 1차는 참여 여부 체크 할 필요 없음
		//--%>
		<c:set var="participationCheck" value="true" />	
	</c:otherwise>
</c:choose>



<c:if test="${projectBidSel.bidIsWithinRange eq 'Y'}">

	<%--
		체크 필요 할듯
	 --%>
	<c:if test="${empty projectBidCnoEstimateUniqueSel.estimateId}">
		<%--//
			현재 차수에 견적서 제출 유무
		//--%>
		<c:if test="${!outCheck}">
			<c:if test="${projectBidSel.bidState ne 'LB' && (projectBidSel.bidState eq 'BI' || projectBidSel.bidState eq 'RE' || projectBidSel.bidState eq 'FE')}">

				<c:set var="cnoCheck" value="false" />				
				<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
					<c:if test="${item.cno eq user.getUserInfoVO().cno}">
						<c:if test="${item.cnoState eq 'O'}">
							<c:set var="cnoCheck" value="true" />
						</c:if>
					</c:if>
				</c:forEach>

				<c:if test="${!cnoCheck}">
					<c:if test="${participationCheck}">
						<input type="hidden" name="estimateSubmissionCheck" value="N" />
					</c:if>
				</c:if>
				
			</c:if>
		</c:if>
	</c:if>
</c:if>
	
<c:choose>
	<c:when test="${not empty giveupReason}">
		<input type="hidden" name="giveupCheck" value="Y" />
	</c:when>
	<c:otherwise>
		<input type="hidden" name="giveupCheck" value="N" />
	</c:otherwise>
</c:choose>


<c:choose>
	<c:when test="${not empty giveupReason}">
		<div class="border p-2 rounded border-dark border-opacity-50" style="background:#ffffff">
			<div class="py-2 px-2 text-center">
				<div class="py-2 px-2 text-center">
					<strong class="text-danger">견적 포기</strong> : ${giveupReason}
				</div>
			</div>
		</div>														
	</c:when>
	<c:otherwise>

		<c:if test="${participationCheck}">
		
			<div class="ms-0 mt-2 mb-1">
				<h6 class="mb-0">
					입찰 내역
					<c:if test="${projectBidSel.bidState eq 'SB'}">
						<c:set var="successBidCheck" value="N" />
						<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
							<c:if test="${item.cno eq user.getUserInfoVO().cno}">
								<c:if test="${item.cnoState eq 'SB'}">
									<c:set var="successBidCheck" value="Y" />
									<input hidden="hidden" name="successBidCheck" value="${successBidCheck}"/>
								</c:if>
							</c:if>
						</c:forEach>
						<c:choose>
							<c:when test="${successBidCheck eq 'Y'}">
								- <strong class="text-success">낙찰</strong>	
							</c:when>
							<c:otherwise>
								- <strong class="text-danger">미선정</strong>
							</c:otherwise>
						</c:choose>
					</c:if>
		
					<c:if test="${projectBidSel.bidState eq 'RT'}">
						- <strong class="text-danger">유찰</strong>
					</c:if>
				</h6>
			</div>
			
			<%--//////////////////////////////////////////////////////
				 최종견적 일 경우, Start
			//////////////////////////////////////////////////////--%>
			<c:if test="${not empty projectBidSel.estimateOrder}">
				<div class="card border border-dark border-opacity-50 shadow-none mb-1">
					<div class="card-header bg-light p-2">
						<div class="d-flex justify-content-between align-items-center">
							<span class="mb-0 fw-bolder fs-lg">입찰 내역 - 최종견적</span>
							<div class="d-inline-flex pe-2">
								<a class="text-body" data-card-action="collapse">
									<i class="ph-caret-down"></i>
								</a>
							</div>
						</div>
					</div>
					<div class="collapse show">
						<div class="card-body px-md-2 px-2 pt-md-2 pt-2 pb-md-2 pb-2">
				
							<c:set var="loopOrder"	value="1" />
							<c:forEach var="order" begin="1" end="${projectBidSel.estimateOrder}" step="1" varStatus="orderStatus">
								<c:if test="${((projectBidSel.estimateOrder) - order) ne projectBidSel.estimateOrder}">
									<c:set var="loopOrder"	value="${(projectBidSel.estimateOrder + 1) - order}" />

									<legend class="fs-base fw-bold border-bottom pb-md-1 pb-1"><span class="text-danger">${loopOrder}</span> 차 - 입찰 내역</legend>

									<c:set var="orderEstimateCount" value="false" />
									<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
										<c:if test="${not empty item.estimateOrder}">
											<c:if test="${item.estimateOrder eq loopOrder}">
												<c:if test="${item.cno eq user.getUserInfoVO().cno}">
													<c:set var="orderEstimateCount" value="true" />
												</c:if>
											</c:if>
										</c:if>
									</c:forEach>

									<c:choose>
										<c:when test="${orderEstimateCount}">


											<%--//////////////////////////////////////////////////////
												 최종견적서를 제출한 업체 출력 Start
											//////////////////////////////////////////////////////--%>

											<c:set var="cnt" value="1" />
											<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
												<c:if test="${not empty item.estimateOrder}">
													<c:if test="${item.estimateOrder eq loopOrder}">
														<c:if test="${item.cno eq user.getUserInfoVO().cno}">
															<div class="border p-2 rounded" style="background:#f9fafb;">
																<div class="row pb-0">
																	<div class="col-12 pe-md-2 pe-2 pb-md-0 pb-0">
																		<div class="row pe-md-2 pb-0">

																			<div class="col-md-3 col-12 ps-md-2 pe-md-1 px-2">
																				<label class="form-label fw-bold mb-0">업체명</label>
																				<c:if test="${item.cnoState eq 'O'}">
																					- <strong class="text-danger">견적제외</strong>
																				</c:if>
																				<div class="border p-2 rounded" style="background:#ffffff">
																					<div class="pt-0">
																						${item.companyKor}
																					</div>
																				</div>

																			</div>
																			<div class="col-md-3 col-12 px-md-1 px-2">
																				<c:choose>
																					<c:when test="${not empty item.estimateOrder}">
																						<label class="form-label fw-bold mb-0">최종 금액</label>
																					</c:when>
																					<c:otherwise>
																						<label class="form-label fw-bold mb-0">입찰 금액</label>
																					</c:otherwise>
																				</c:choose>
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
																				<c:choose>
																					<c:when test="${not empty item.estimateOrder}">
																						<label class="form-label fw-bold mb-0">최종견적서</label>
																					</c:when>
																					<c:otherwise>
																						<label class="form-label fw-bold mb-0">견적서</label>
																					</c:otherwise>
																				</c:choose>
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

																		</div>
																	</div>

																</div>

															</div>
															<c:set var="cnt" value="${cnt+1}" />
														</c:if>
													</c:if>
												</c:if>
											</c:forEach>
										</c:when>
										<c:otherwise>

											<div class="border p-2 rounded" style="background:#ffffff">
												<div class="py-2 px-2 text-center">
													<c:choose>
														<c:when test="${outCheck}">
															<span>해당 입찰 참여가 불가능합니다.</span>
														</c:when>
														<c:otherwise>
															<span>최종견적서를 제출하여 주시기 바랍니다.</span>
														</c:otherwise>
													</c:choose>
												</div>
											</div>

										</c:otherwise>
									</c:choose>


								</c:if>
							</c:forEach>
						</div>
					</div>
				</div>	
			</c:if>
			
			
			<%--//////////////////////////////////////////////////////
				 최종견적 일 경우, End
			//////////////////////////////////////////////////////--%>
			
			
		
		
		
		
		
		
		
			
			<%--//////////////////////////////////////////////////////
				 TBE 일 경우, Start
			//////////////////////////////////////////////////////--%>
		<c:if test="${projectBidSel.bidState ne 'BI' && projectBidSel.bidOrder gt 0}">
			<div class="card border border-dark border-opacity-50 shadow-none mb-3">
				<div class="card-header bg-light p-2">
					<div class="d-flex justify-content-between align-items-center">
						<span class="mb-0 fw-bolder fs-lg">
							TBE 실행 입찰 견적
						</span>
						<div class="d-inline-flex pe-2">
							<div class="d-inline-flex pe-0">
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
				</div>
				<div class="collapse <c:choose><c:when test="${empty projectBidSel.estimateOrder}">show</c:when><c:otherwise>hide</c:otherwise></c:choose>">
					<div class="card-body p-2">
					
						<c:set var="loopOrder"	value="1" />
						<c:forEach var="order" begin="1" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
							<c:if test="${((projectBidSel.bidOrder) - order) ne projectBidSel.bidOrder}">
								<c:set var="loopOrder"	value="${(projectBidSel.bidOrder+1) - order}" />
								<legend class="fs-base fw-bold border-bottom <c:if test="${loopOrder ne projectBidSel.bidOrder}">pt-md-2</c:if> pb-md-1 pb-1">
									<span class="text-danger">${loopOrder}</span> 차 - 입찰 내역
									<c:if test="${item.cnoState eq 'SB'}">
										- <strong class="text-success">최종 낙찰</strong>
									</c:if>
									<c:if test="${item.cnoState eq 'O'}">
										- <strong class="text-danger">견적 제외</strong>
									</c:if>
								</legend>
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
														<c:choose>
															<c:when test="${item.cno eq user.getUserInfoVO().cno}">
																<div class="border p-2 <c:if test="${cnt ne 1}">mt-md-2 mt-2</c:if> rounded" style="background:#f9fafb;">
																	<div class="row me-md-2 pb-0">

																		<div class="col-12 pe-md-0 pe-2 pb-md-0 pb-1">

																			<div class="row pb-0">

																				<c:choose>
																					<c:when test="${projectBidSel.bidState eq 'LB' && projectBidSel.bidOrder eq loopOrder}">
																						<div class="col-12 d-flex justify-content-center align-items-center py-md-3">
																							TBE 평가 진행 중입니다.
																						</div>
																					</c:when>
																					<c:otherwise>
																						<div class="col-md-2 col-12 ps-md-2 pe-md-1 px-2">
																							<label class="form-label fw-bold mb-0">TBE 평가서</label>
																							<div class="border rounded pe-md-1 le-result" style="background:#ffffff">

																								<c:choose>
																									<c:when test="${projectBidSel.bidOrder eq loopOrder && not empty item.resultId}">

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

																									</c:when>
																									<c:otherwise>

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




																									</c:otherwise>
																								</c:choose>



																							</div>
																						</div>

																						<c:set var="colMd2" value="col-md-3"/>
																						<c:if test="${not empty item.estimateId}">
																							<c:set var="colMd2" value="col-md-2"/>
																						</c:if>
																						<c:choose>
																							<c:when test="${item.inappropriateYn eq 'Y'}">
																								<div class="col-md-2 col-12 px-md-1 px-2">
																									<label class="form-label fw-bold mb-0">TBE 평가</label>
																									<div class="border p-2 rounded" style="background:#ffffff">
																										<c:choose>
																											<c:when test="${projectBidSel.bidOrder eq loopOrder && not empty item.resultId}">
																												<c:choose>
																													<c:when test="${item.inappropriateYn eq 'Y'}"><span class="text-danger">부적합(견적제외)</span></c:when>
																													<c:otherwise>적합</c:otherwise>
																												</c:choose>
																											</c:when>
																											<c:otherwise>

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
																											</c:otherwise>
																										</c:choose>
																									</div>
																								</div>
																							</c:when>
																							<c:otherwise>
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
																							</c:otherwise>
																						</c:choose>

																					</c:otherwise>
																				</c:choose>
																				<c:if test="${not empty item.estimateId}">

																					<div class="col-md-2 col-12 px-md-1 px-2">
																						<label class="form-label fw-bold mb-0">재견적 금액</label>
																						<div class="border p-2 rounded" style="background:#ffffff">
																							<fmt:formatNumber value="${item.bidMoney}" type="number"/>
																						</div>
																					</div>
																					<div class="col-md-3 col-12 px-md-1 px-2">
																						<label class="form-label fw-bold mb-0">금액이 있는 재견적서(price)</label>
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

																			</div>

																		</div>
																	</div>
																</div>
																<c:set var="cnt" value="${cnt+1}" />

															</c:when>

														</c:choose>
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
					
					</div>
				</div>
			</div>
		</c:if>	
			<%--//////////////////////////////////////////////////////
				 TBE 일 경우, End
			//////////////////////////////////////////////////////--%>
		
		
			
			<%--//////////////////////////////////////////////////////
				 최초 견적 일 경우, Start
			//////////////////////////////////////////////////////--%>
			<div class="card border border-dark border-opacity-50 shadow-none mb-1">
				<div class="card-header bg-light p-2">
					<div class="d-flex justify-content-between align-items-center">
						<span class="mb-0 fw-bolder fs-lg">초기 입찰 견적</span>
						<div class="d-inline-flex pe-2">
							<a class="text-body" data-card-action="collapse">
								<c:choose>
									<c:when test="${not empty projectBidSel.estimateOrder}"><i class="ph-caret-up"></i></c:when>
									<c:otherwise><i class="ph-caret-down"></i></c:otherwise>
								</c:choose>
							</a>
						</div>
					</div>
				</div>
				<div class="collapse <c:choose><c:when test="${not empty projectBidSel.estimateOrder}">hide</c:when><c:otherwise>show</c:otherwise></c:choose>">
					<div class="card-body p-2">
					
						<c:set var="loopOrder"	value="0" />
						<c:forEach var="order" begin="0" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
							<c:if test="${order eq 0}">
								<c:set var="loopOrder"	value="${order}" />
								<div class="border p-2 rounded" style="background:#f9fafb;">
									<div class="row me-md-2 pb-0">
										<c:set var="orderBidCount" value="false" />
										<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
											<c:if test="${empty item.estimateOrder}">
												<c:if test="${item.bidOrder eq loopOrder}">
													<c:if test="${item.cno eq user.getUserInfoVO().cno}">
														<c:set var="orderBidCount" value="true" />
													</c:if>
												</c:if>
											</c:if>
										</c:forEach>
										<c:choose>
											<c:when test="${orderBidCount}">

												<%--//////////////////////////////////////////////////////
													 견적서를 제출한 업체 출력 Start
												//////////////////////////////////////////////////////--%>
												<c:set var="cnt" value="1" />
												<c:forEach items="${projectBidCnoEstimateLst}" var="item" varStatus="status">
													<c:if test="${empty item.estimateOrder}">
														<c:if test="${item.bidOrder eq loopOrder}">
															<c:if test="${item.cno eq user.getUserInfoVO().cno}">
																<div class="col-12 pe-md-0 pe-2 pb-md-0 pb-1">
																	<div class="row pb-0">
																		<div class="col-md-3 col-12 ps-md-2 pe-md-1 px-2">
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
																		<div class="col-md-3 col-12 px-md-1 px-2">
																			<label class="form-label fw-bold mb-0">금액이 있는 견적서(price)</label>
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
																		<div class="col-md-3 col-12 ps-md-1 px-2">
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
																	</div>
																</div>
																<c:set var="cnt" value="${cnt+1}" />
															</c:if>
														</c:if>
													</c:if>
												</c:forEach>

											</c:when>
											<c:otherwise>

												<div class="py-2 px-2 text-center">
													<c:choose>
														<c:when test="${giveupCheck}">
															<span>견적 포기 상태입니다.</span>
														</c:when>
														<c:otherwise>
															<span>견적서 제출 내역이 없습니다.</span>
														</c:otherwise>
													</c:choose>
												</div>

											</c:otherwise>
										</c:choose>
									</div>
								</div>
			
							</c:if>
						</c:forEach>			
					
					</div>
				</div>
			</div>
		
			<%--//////////////////////////////////////////////////////
				 최초 견적 일 경우, End
			//////////////////////////////////////////////////////--%>
		
		
		
		</c:if>
	</c:otherwise>
</c:choose>

<div id="congratulation-modal" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-sm">
		<div class="modal-content">
			<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
				<span class="mb-0 fw-bolder fs-lg">낙찰을 축하드립니다.</span>
				<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
			</div>
			<div class="modal-body p-2">

				<div class="row">
					<div class="col-12 ps-2 ps-md-2">
						<span>${projectBidSel.bidTitle} 낙찰업체로 선정되셨습니다.</span>
					</div>
				</div>

			</div>
			<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
				<button type="button" class="btn btn-light close hte-button-75">닫기</button>
			</div>
		</div>
	</div>
</div>

<div id="snackbar-bottom"></div>
		