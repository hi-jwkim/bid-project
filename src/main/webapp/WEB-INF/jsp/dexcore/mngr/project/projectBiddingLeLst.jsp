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

<c:if test="${projectBidSel.bidState ne 'BI' && projectBidSel.bidOrder gt 0}">

	<div class="card border border-dark border-opacity-50 shadow-none mb-3">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">
					TBE 실행 입찰 견적
				</span>
				<div class="d-inline-flex pe-2 align-items-center">
					<c:if test="${empty projectBidSel.estimateOrder}">
						<c:if test="${projectBidSel.bidState eq 'LB'}">						
	 						<button type="button" name="tbeSaveRequest" class="btn btn-outline-dark bg-dark text-white py-1 me-1">TBE 저장</button>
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
			<div class="card-body p-2">

				<form id="frm3" name="frm3" onsubmit="return false;">
	
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" value="${projectBidSel.projectNo}" />
					<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
					<input type="hidden" name="bidOrder" value="${projectBidSel.bidOrder}" />
					<input type="hidden" name="estimateOrder" value="${projectBidSel.estimateOrder}" />
					<input type="hidden" name="temp" />
					<div class="file-delete-list"></div>	
					
					<c:set var="loopOrder"	value="1" />
					<c:forEach var="order" begin="1" end="${projectBidSel.bidOrder}" step="1" varStatus="orderStatus">
						<c:if test="${((projectBidSel.bidOrder) - order) ne projectBidSel.bidOrder}">
							<c:set var="loopOrder"	value="${(projectBidSel.bidOrder+1) - order}" />
							<legend class="fs-base fw-bold border-bottom <c:if test="${loopOrder ne projectBidSel.bidOrder}">pt-md-2</c:if> pb-md-1 pb-1"><span class="text-danger">${loopOrder}</span> 차 - 입찰 내역</legend>		
	
							<div class="col-12 pe-md-0 pe-0">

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
																	<div class="col-md-3 col-12 ps-md-2 pe-md-1 px-2">
																		<label class="form-label fw-bold mb-0">
																			업체명
																		</label>
																		<c:if test="${item.cnoState eq 'O'}">
																			- <strong class="text-danger">견적 제외</strong>
																		</c:if>
																		<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">
																				<c:if test="${projectBidSel.bidOrder eq loopOrder}">
																					<input type="hidden" name="arrCno" value="${item.cno}" />
																				</c:if>

																				<c:choose>
																					<c:when test="${projectBidSel.bidState eq 'LB'}">

																						<c:choose>
																							<c:when test="${projectBidSel.bidOrder eq item.bidOrder && projectBidSel.estimateOrder eq item.estimateOrder}">
																								<c:choose>
																									<c:when test="${projectBidSel.bidState eq 'ET' || projectBidSel.bidState eq 'LE' || projectBidSel.bidState eq 'FE'}">
																										<div class="form-check form-check-inline">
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


																					</c:when>
																					<c:otherwise>

																						${item.companyKor}

																					</c:otherwise>
																				</c:choose>
																		</div>
																	</div>

																	<div class="col-md-3 col-12 px-md-1 px-2">
																		<label class="form-label fw-bold mb-0 ">TBE 평가서</label>
																		<c:choose>
																			<c:when test="${projectBidSel.bidOrder eq loopOrder}">


																				<c:choose>
																					<c:when test="${projectBidSel.bidState eq 'LB'}">

																						<c:set var="fileCnt" value="0" />
																						<c:forEach items="${fileLst}" var="item2" varStatus="status2">
																							<c:if test="${item.resultId eq item2.linkId}">
																								<c:if test="${item2.gubun eq '04'}">
																									<c:set var="fileCnt" value="${fileCnt + 1}" />
																								</c:if>
																							</c:if>
																						</c:forEach>

																						<input type="hidden" name="frmName" value="frm3" />
																						<input type="hidden" name="gubun" value="04" disabled="disabled" />
																						<input type="hidden" name="uploadType" value="01" disabled="disabled" />
																						<input type="hidden" name="inflowType" value="01" disabled="disabled" />
																						<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
																						<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />

																						<c:choose>
																							<c:when test="${not empty item.resultId}">
																								<input type="file" name="files" class="form-control fileUpload mt-0 pt-1" accept="${propFileUploadExts}" <c:if test="${fileCnt gt 0}">style="display:none"</c:if> />
																							</c:when>
																							<c:otherwise>
																								<c:choose>
																									<c:when test="${loopOrder ne projectBidSel.bidOrder}">
																										<input type="file" name="files" class="form-control fileUpload mt-0 pt-1" accept="${propFileUploadExts}" <c:if test="${fileCnt gt 0}">style="display:none"</c:if> disabled="disabled" />
																									</c:when>
																									<c:otherwise>
																										<input type="file" name="files" class="form-control fileUpload mt-0 pt-1" accept="${propFileUploadExts}" <c:if test="${fileCnt gt 0}">style="display:none;"</c:if> />
																									</c:otherwise>
																								</c:choose>
																							</c:otherwise>
																						</c:choose>

																						<div class="progress mt-2 mb-3" style="display:none; height: 1.375rem;">
																							<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
																						</div>

																						<ul class="file-upload-list list-group list-group-bordered mt-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>" style="background:#ffffff">
																							<c:if test="${not empty fileLst}">
																								<c:forEach items="${fileLst}" var="item2" varStatus="status2">
																									<c:if test="${item.resultId eq item2.linkId}">
																										<c:if test="${item2.gubun eq '04'}">

																											<li class="list-group-item d-flex justify-content-between align-items-center p-2" style="height:37px;background:#ffffff;">
																												<input type="hidden" name="arrTempFileSn" value="${item2.fileSn}" />
																												<input type="hidden" name="arrFileSn" value="${item2.fileSn}" />
																												<input type="hidden" name="arrTitle" value=" " />
																												<input type="hidden" name="arrNote" value=" " />

																												<span class="txt_line_free">
																													<i class="icon-attachment fs-base me-1"></i>
																													<a class="download text-dark mx-0" style="cursor:pointer">${item2.lfile}</a>
																													<input type="hidden" name="linkId" value="${item2.linkId}" />
																													<input type="hidden" name="fileSn" value="${item2.fileSn}" />
																												</span>

																												<a class="file-trash" style="cursor:pointer">
																													<i class="icon-bin file-trash text-danger"></i>
																												</a>
																											</li>
																										</c:if>
																									</c:if>
																								</c:forEach>
																							</c:if>
																						</ul>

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

																						<ul class="list-group list-group-bordered mt-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>" style="background:#ffffff">
																							<c:choose>
																								<c:when test="${fileCnt ne 0}">
																									<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																										<c:if test="${item.resultId eq item3.linkId}">
																											<c:if test="${item3.gubun eq '04'}">

																												<div class="list-group-item d-flex justify-content-between px-2 py-1 <c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">result-list</c:if>" style="height:37px">
																													<input type="hidden" name="linkId" value="${item3.linkId}" />
																													<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																													<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																														<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																													</a>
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
																						</ul>

																					</c:otherwise>
																				</c:choose>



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

																			<ul class="list-group list-group-bordered mt-0 <c:if test="${fn:length(fileLst) eq 0}">display-none</c:if>" style="background:#ffffff">
																					<c:choose>
																						<c:when test="${fileCnt ne 0}">
																							<c:forEach items="${fileLst}" var="item3" varStatus="status3">
																								<c:if test="${item.resultId eq item3.linkId}">
																									<c:if test="${item3.gubun eq '04'}">
																										<div class="list-group-item d-flex justify-content-between ps-2 pe-md-2 pe-1 py-1" style="height:37px">
																											<input type="hidden" name="linkId" value="${item3.linkId}" />
																											<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																											<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																												<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																											</a>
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
																				</ul>


																			</c:otherwise>
																		</c:choose>
																	</div>

																	<c:set var="colMd3" value="ps-md-1 pe-md-2 px-2" />
																	<c:if test="${not empty item.estimateId}">
																		<c:set var="colMd3" value="px-md-1 px-2" />
																	</c:if>
																	<c:choose>
																		<c:when test="${loopOrder eq projectBidSel.bidOrder and projectBidSel.bidState eq 'LB'}">
																			<div class="col-md-3 col-12 ${colMd3}">
																				<label class="form-label fw-bold mb-0">TBE 평가</label>
																				<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">
																					<div class="form-check form-check-inline cursor-pointer" style="margin-top:-10px">
																						<input type="hidden" name="arrInappropriateYn" value="<c:choose><c:when test="${item.inappropriateYn eq 'Y'}">Y</c:when><c:otherwise>N</c:otherwise></c:choose>" />
																						<input type="checkbox" name="inappropriateYn" value="Y" id="cno_${item.cno}" class="form-check-input form-check-input-dark mt-2" <c:if test="${item.inappropriateYn eq 'Y'}">checked="checked"</c:if> />
																						<label class="form-check-label pt-2" for="cno_${item.cno}" style="cursor:pointer">부적합</label>
																					</div>
																				</div>
																			</div>
																		</c:when>
																		<c:otherwise>
																			<c:choose>
																				<c:when test="${item.inappropriateYn eq 'Y'}">
																					<div class="col-md-3 col-12 ${colMd3}">
																						<label class="form-label fw-bold mb-0">TBE 평가</label>
																						<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">
																							<span class="text-danger">부적합(견적제외)</span>
																						</div>
																					</div>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${projectBidSel.showCnoManager eq 'Y'}">
																						<div class="col-md-3 col-12 ${colMd3}">
																							<label class="form-label fw-bold mb-0">영업담당자</label>
																							<div class="border rounded px-2 py-1" style="height:37px;background:#ffffff">
																								<div class="d-flex justify-content-between align-items-center">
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
																							</div>
																						</div>
																					</c:if>
																				</c:otherwise>
																			</c:choose>
																		</c:otherwise>
																	</c:choose>
<%--																	<c:choose>--%>
<%--																		<c:when test="${item.inappropriateYn eq 'Y'}">--%>
<%--																			<div class="col-md-3 col-12 ${colMd3}">--%>
<%--																				<label class="form-label fw-bold mb-0">TBE 평가</label>--%>
<%--																				<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">--%>
<%--																					<span class="text-danger">부적합(견적제외)</span>--%>
<%--																				</div>--%>
<%--																			</div>--%>
<%--																		</c:when>--%>
<%--																		<c:otherwise>--%>
<%--																			<div class="col-md-3 col-12 ${colMd3}">--%>
<%--																				<label class="form-label fw-bold mb-0">영업담당자</label>--%>
<%--																				<c:choose>--%>
<%--																					<c:when test="${loopOrder eq projectBidSel.bidOrder}">--%>
<%--																						<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">--%>
<%--																							<div class="form-check form-check-inline cursor-pointer" style="margin-top:-10px">--%>
<%--																								<input type="hidden" name="arrInappropriateYn" value="<c:choose><c:when test="${item.inappropriateYn eq 'Y'}">Y</c:when><c:otherwise>N</c:otherwise></c:choose>" />--%>
<%--																								<input type="checkbox" name="inappropriateYn" value="Y" id="cno_${item.cno}" class="form-check-input form-check-input-dark mt-2" <c:if test="${item.inappropriateYn eq 'Y'}">checked="checked"</c:if> />--%>
<%--																								<label class="form-check-label pt-2" for="cno_${item.cno}" style="cursor:pointer">부적합</label>--%>
<%--																							</div>--%>
<%--																						</div>--%>
<%--																					</c:when>--%>
<%--																					<c:otherwise>--%>
<%--																						<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">--%>
<%--																							<c:choose>--%>
<%--																								<c:when test="${not empty item.cnoManager}">--%>
<%--																									<div class="d-flex justify-content-between">--%>
<%--																										<span name="manager-name-duty">--%>
<%--																											${item.cnoManager.userName} ${item.cnoManager.duty}--%>
<%--																										</span>--%>
<%--																										<div>--%>
<%--																											<i class="icon-person" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.userName} ${item.cnoManager.duty}<br />${item.cnoManager.email}<br />${item.cnoManager.tel} <c:if test="${(item.cnoManager.tel ne item.cnoManager.hp)}"><br />${item.cnoManager.hp}</c:if>">--%>
<%--																											</i>--%>
<%--																											<i class="icon-mail5" name="email" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.email}">--%>
<%--																											</i>--%>
<%--																											<i class="icon-phone" name='tel' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.tel}">--%>
<%--																											</i>--%>
<%--																											<c:if test="${item.cnoManager.tel ne item.cnoManager.hp}">--%>
<%--																												<i class="icon-phone2" name='phone' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																												   title="${item.cnoManager.hp}">--%>
<%--																												</i>--%>
<%--																											</c:if>--%>
<%--																										</div>--%>
<%--																									</div>--%>
<%--																								</c:when>--%>
<%--																								<c:otherwise>--%>
<%--																									담당자 정보가 없습니다.--%>
<%--																								</c:otherwise>--%>
<%--																							</c:choose>--%>
<%--																						</div>--%>
<%--																					</c:otherwise>--%>
<%--																				</c:choose>--%>
<%--																			</div>--%>
<%--																		</c:otherwise>--%>
<%--																	</c:choose>--%>
<%--																	<c:if test="${item.inappropriateYn eq 'Y'}">--%>
<%--																		<div class="col-md-3 col-12 ${colMd3}">--%>
<%--																			<label class="form-label fw-bold mb-0">TBE 평가</label>--%>
<%--																			<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">--%>
<%--																				<span class="text-danger">부적합(견적제외)</span>--%>
<%--																			</div>--%>
<%--																		</div>--%>
<%--																	</c:if>--%>
<%--																	<div class="col-md-3 col-12 ${colMd3}">--%>
<%--																		<c:choose>--%>
<%--																			<c:when test="${item.inappropriateYn eq 'Y'}">--%>
<%--																				<label class="form-label fw-bold mb-0">TBE 평가${item.inappropriateYn}</label>--%>
<%--																			</c:when>--%>
<%--																			<c:otherwise>--%>
<%--																				<c:if test="${not empty item.cnoManager}">--%>
<%--																					<label class="form-label fw-bold mb-0">영업담당자${item.inappropriateYn}</label>--%>
<%--																				</c:if>--%>
<%--																			</c:otherwise>--%>
<%--																		</c:choose>--%>
<%--																		<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">--%>
<%--																			<c:choose>--%>
<%--																				<c:when test="${projectBidSel.bidOrder eq loopOrder}">--%>

<%--																					<c:choose>--%>
<%--																						<c:when test="${projectBidSel.bidState eq 'LB'}">--%>

<%--																							<div class="form-check form-check-inline cursor-pointer" style="margin-top:-10px">--%>
<%--																								<input type="hidden" name="arrInappropriateYn" value="<c:choose><c:when test="${item.inappropriateYn eq 'Y'}">Y</c:when><c:otherwise>N</c:otherwise></c:choose>" />--%>
<%--																								<input type="checkbox" name="inappropriateYn" value="Y" id="cno_${item.cno}" class="form-check-input form-check-input-dark mt-2" <c:if test="${item.inappropriateYn eq 'Y'}">checked="checked"</c:if> />--%>
<%--																								<label class="form-check-label pt-2" for="cno_${item.cno}" style="cursor:pointer">부적합</label>--%>
<%--																							</div>--%>

<%--																						</c:when>--%>
<%--																						<c:otherwise>--%>

<%--																					<c:choose>--%>
<%--																						<c:when test="${item.inappropriateYn eq 'Y'}"><span class="text-danger">부적합(견적제외)</span></c:when>--%>
<%--																						<c:otherwise>--%>
<%--																							<c:choose>--%>
<%--																								<c:when test="${not empty item.cnoManager}">--%>
<%--																									<div class="d-flex justify-content-between">--%>
<%--																										<span name="manager-name-duty">--%>
<%--																											${item.cnoManager.userName} ${item.cnoManager.duty}--%>
<%--																										</span>--%>
<%--																										<div>--%>
<%--																											<i class="icon-person" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.userName} ${item.cnoManager.duty}<br />${item.cnoManager.email}<br />${item.cnoManager.tel} <c:if test="${(item.cnoManager.tel ne item.cnoManager.hp)}"><br />${item.cnoManager.hp}</c:if>">--%>
<%--																											</i>--%>
<%--																											<i class="icon-mail5" name="email" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.email}">--%>
<%--																											</i>--%>
<%--																											<i class="icon-phone" name='tel' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																											   title="${item.cnoManager.tel}">--%>
<%--																											</i>--%>
<%--																											<c:if test="${item.cnoManager.tel ne item.cnoManager.hp}">--%>
<%--																												<i class="icon-phone2" name='phone' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																												   title="${item.cnoManager.hp}">--%>
<%--																												</i>--%>
<%--																											</c:if>--%>
<%--																										</div>--%>
<%--																									</div>--%>
<%--																								</c:when>--%>
<%--																								<c:otherwise>--%>
<%--																									담당자 정보가 없습니다.--%>
<%--																								</c:otherwise>--%>
<%--																							</c:choose>--%>
<%--																						</c:otherwise>--%>
<%--																					</c:choose>--%>

<%--																						</c:otherwise>--%>
<%--																					</c:choose>--%>


<%--																				</c:when>--%>
<%--																				<c:otherwise>--%>

<%--																					<c:choose>--%>
<%--																						<c:when test="${not empty item.cnoManager and item.inappropriateYn eq 'N'}">--%>
<%--																							<div class="d-flex justify-content-between">--%>
<%--																								<span name="manager-name-duty">--%>
<%--																									${item.cnoManager.userName} ${item.cnoManager.duty}--%>
<%--																								</span>--%>
<%--																								<div>--%>
<%--																									<i class="icon-person" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																									   title="${item.cnoManager.userName} ${item.cnoManager.duty}<br />${item.cnoManager.email}<br />${item.cnoManager.tel} <c:if test="${(item.cnoManager.tel ne item.cnoManager.hp)}"><br />${item.cnoManager.hp}</c:if>">--%>
<%--																									</i>--%>
<%--																									<i class="icon-mail5" name="email" type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																									   title="${item.cnoManager.email}">--%>
<%--																									</i>--%>
<%--																									<i class="icon-phone" name='tel' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																									   title="${item.cnoManager.tel}">--%>
<%--																									</i>--%>
<%--																									<c:if test="${item.cnoManager.tel ne item.cnoManager.hp}">--%>
<%--																										<i class="icon-phone2" name='phone' type="button" onclick="onClickCopyButton($(this))" data-bs-toggle="tooltip" data-bs-placement="top" data-bs-html="true"--%>
<%--																										   title="${item.cnoManager.hp}">--%>
<%--																										</i>--%>
<%--																									</c:if>--%>
<%--																								</div>--%>
<%--																							</div>--%>
<%--																						</c:when>--%>
<%--																						<c:otherwise>--%>
<%--																							<span class="text-danger">부적합(견적제외)</span>--%>
<%--																						</c:otherwise>--%>
<%--																					</c:choose>--%>

<%--																				</c:otherwise>--%>
<%--																			</c:choose>--%>
<%--																		</div>--%>
<%--																	</div>--%>
																	<c:if test="${not empty item.estimateId and projectBidSel.bidState ne 'ET' and projectBidSel.bidState ne 'RE'}">
																		<div class="col-md-3 col-12 ps-md-1 pe-md-2 px-2">
																			<label class="form-label fw-bold mb-0">${loopOrder}차 TBE평가서 반영 금액이 없는 재견적서</label>
																			<div class="border rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">

																				<c:choose>
																					<c:when test="${projectBidSel.bidState eq 'ET' || projectBidSel.bidState eq 'RE'}">

																						<c:choose>
																							<c:when test="${projectBidSel.bidOrder eq loopOrder}">
																							<span>
																								TBE진행 시 공개
																							</span>
																							</c:when>
																							<c:otherwise>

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
																													<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-1" style="height:36px">
																														<input type="hidden" name="linkId" value="${item3.linkId}" />
																														<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																														<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																															<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																														</a>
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

																							</c:otherwise>
																						</c:choose>

																					</c:when>
																					<c:otherwise>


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
																											<input type="hidden" name="linkId" value="${item3.linkId}" />
																											<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																											<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																												<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																											</a>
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
			<div class="d-inline-flex pe-2 align-items-center">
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


							<c:if test="${estimateTotal ne 0}">
								<c:if test="${projectBidSel.bidOrder eq 0}">
									<button type="button" name="lbRequest" class="btn btn-outline-dark bg-dark text-white py-0 me-2">TBE 시작</button>
								</c:if>
							</c:if>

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
																<c:set var="colMd2" value="col-md-6" />
																<c:if test="${projectBidSel.showCnoManager eq 'Y'}">
																	<c:set var="colMd2" value="col-md-4" />
																</c:if>

																<c:choose>
																	<c:when test="${(projectBidSel.bidState eq 'BI' || projectBidSel.bidState eq 'ET') && projectBidSel.bidOrder eq 0}">
																		<%--
																			입찰 기간 중, 입찰 생성, 재견적 일 경우
																		 --%>

																		<c:if test="${projectBidSel.bidOrder eq loopOrder && empty projectBidSel.estimateOrder}">
																			<%--// 현재 차수에 제출한 업체 --%>
																			<input type="hidden" name="submitCno" value="${item.cno}" />
																		</c:if>

																		<div class="${colMd2} col-12 ps-md-2 pe-md-1 px-2">
																			<label class="form-label fw-bold mb-0">업체명</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				TBE진행 시 공개
																			</div>
																		</div>

																		<c:if test="${projectBidSel.showCnoManager eq 'Y'}">
																			<div class="col-md-4 col-12 px-md-1 px-2">
																				<label class="form-label fw-bold mb-0">영업담당자</label>
																				<div class="border p-2 rounded" style="background:#ffffff">
																					TBE진행 시 공개
																				</div>
																			</div>
																		</c:if>

																		<div class="${colMd2} col-12 ps-md-1 pe-md-2 px-2">
																			<label class="form-label fw-bold mb-0">금액이 없는 견적서</label>
																			<div class="border p-2 rounded" style="background:#ffffff">
																				TBE진행 시 공개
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
																		<div class="${colMd2} col-12 ps-md-2 pe-md-1 px-2">
																			<label class="form-label fw-bold mb-0">
																				업체명
																				<c:if test="${item.cnoState eq 'SB'}">
																					- <strong class="text-success">최종 낙찰</strong>
																				</c:if>
																				<c:if test="${item.cnoState eq 'O'}">
																					- <strong class="text-danger">견적 제외</strong>
																				</c:if>
																			</label>
																			<div class="border p-2 rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">
																					<c:choose>
																						<c:when test="${projectBidSel.bidOrder eq item.bidOrder && projectBidSel.estimateOrder eq item.estimateOrder}">
																							<c:choose>
																								<c:when test="${projectBidSel.bidState eq 'LE' || projectBidSel.bidState eq 'FE'}">
																									<div class="form-check form-check-inline">
																										<input type="hidden" name="bidMoney" value="${item.bidMoney}" />
																										<input type="checkbox" name="arrCno" value="${item.cno}" id="cno_${item.cno}" class="form-check-input form-check-input-dark" <c:if test="${item.cnoState eq 'O'}">disabled="disabled"</c:if> />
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
																		<c:if test="${projectBidSel.showCnoManager eq 'Y'}">
																			<div class="col-md-4 col-12 px-md-1 px-2">
																				<label class="form-label fw-bold mb-0">영업담당자</label>
																				<div class="border p-2 rounded px-2 py-1" style="height:37px;background:#ffffff">
																					<c:choose>
																						<c:when test="${not empty item.cnoManager}">
																							<div class="d-flex justify-content-between align-items-center">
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
																		</c:if>
																		<div class="${colMd2} col-12 ps-md-1 pe-md-2 px-2">
																			<label class="form-label fw-bold mb-0">금액이 없는 견적서</label>
																			<div class="border p-2 rounded d-flex justify-content-start align-items-center px-2 py-1" style="height:37px;background:#ffffff">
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
																									<input type="hidden" name="linkId" value="${item3.linkId}" />
																									<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																									<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">
																										<i class="icon-attachment fs-base me-1"></i>${item3.lfile}
																									</a>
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