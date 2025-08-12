<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 		prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="companyYn"	value="N" />

<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'COMPANY'}">
			<c:set var="companyYn"	value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<span class="mb-0 fw-bolder fs-lg">전자계약 상세 <c:if test="${projectContractSel.contractState eq 'C'}"><span class="text-danger">- 취소된 계약</span></c:if></span>
	</div>
	<div class="card-body p-2">
	
		<form id="sendData" class="form-horizontal">
			<input type="hidden" name="mnId"			value="${param.mnId}" />
			<input type="hidden" name="projectNo"		value="${projectContractSel.projectNo}" />
			<input type="hidden" name="contractNo"		value="${projectContractSel.contractNo}" />
			<input type="hidden" name="hashVal"			id="hashVal" />
			<input type="hidden" name="contentHashStr"	id="contentHashStr" />
			<input type="hidden" name="authAttrStr"		id="authAttrStr" />
			<input type="hidden" name="seq"				id="seq" />		
			<input type="hidden" name="signatureStr"	id="signatureStr"/>		
		</form>
		<form id="frm1" name="frm1" method="post">
			<input type="hidden" name="mnId"			value="${param.mnId}" />
			<input type="hidden" name="projectNo"		value="${projectContractSel.projectNo}" />
			<input type="hidden" name="contractNo"		value="${projectContractSel.contractNo}" />
           	<input type="hidden" name="signCert"		id="signCert" />

			<fieldset disabled="disabled">
			
				<div class="row">
					<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">프로젝트</label>
						<input type="text" value="${projectContractSel.jobName}" class="form-control " />
					</div>
				</div>				

				<div class="row">
					<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">계약 제목</label>
						<input type="text" value="${projectContractSel.title}" class="form-control " />
					</div>
					<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">전자수입인지 여부</label>
						<input type="text" value="${projectContractSel.revenueStamp}" class="form-control " />
<%--						${code:codeSelectTagStyle1('PROJECT', codeLst,'revenueStamp','form-select ','','REVENUE_STAMP',projectContractSel.revenueStamp,'선택')}--%>
					</div>
				</div>				
	
				<div class="row">
					<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">업체명</label>
						<input type="text" value="${projectContractSel.companyKor}" class="form-control " />
						<input type="text" name="userId" hidden="hidden" value="${projectContractSel.userId}" />
					</div>
					<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">계약담당자</label>
						<input type="text" value="${projectContractSel.cnoManagerNm}" class="form-control " />
					</div>
				</div>				

				<div class="row">
					<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">PONO</label>
						<c:choose>
							<c:when test="${projectContractSel.contractOrder gt 0}">
								<input type="text" value="${projectContractSel.pono}R${projectContractSel.contractOrder}" class="form-control" />
							</c:when>
							<c:otherwise>
								<input type="text" value="${projectContractSel.pono}" class="form-control" />
							</c:otherwise>
						</c:choose>
					</div>
					<div class="col-md-3 col-12 ps-md-1 pe-md-0 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">계약일</label>
						<input type="text" value="${projectContractSel.contractDay}" class="form-control" />
					</div>
					
					<div class="col-md-3 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">계약 종료일</label>
						<input type="text" value="${projectContractSel.contractFinalDay}" class="form-control" />
					</div>
				</div>				
	
				<div class="row">
					<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">계약금</label>
						<input type="text" value="<fmt:formatNumber value="${projectContractSel.downPayment}" type="number"/>" class="form-control" />
					</div>
					<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
						<label class="form-label fw-bold mb-0">화폐 단위</label>
						<input type="text" value="${code:codeNm('PROJECT',codeLst,'MONETARY_UNIT',projectContractSel.monetaryUnit,'')}" class="form-control" />
					</div>
				</div>				
	
				<div class="row">
					<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
						<label class="form-label fw-bold mb-0">계약서</label>
						<div class="border px-2 py-2 rounded">

							<c:forEach items="${projectContractLst}" var="item2" varStatus="status2">
								<label class="form-label fw-bold mb-0 <c:if test="${status2.count ne 1}">pt-md-2 pt-2</c:if>"><c:if test="${item2.contractOrder ne 0}">
									<span class="text-danger">${item2.contractOrder}</span> 차 - </c:if><c:if test="${fn:length(projectContractLst) eq item2.contractOrder+1}">
									<span class="text-danger">최종</span> </c:if>계약서
								</label>
								<div class="border rounded pe-md-1" style="background:#f9fafb;">
									<c:choose>
										<c:when test="${not empty fileLst}">

											<c:choose>
												<c:when test="${projectContractSel.contractOrder eq item2.contractOrder}">
												

													<c:choose>
														<c:when test="${projectContractSel.contractState eq 'F' || projectContractSel.contractState eq 'S'}">
														
															<c:forEach items="${fileLst}" var="item" varStatus="status">
																<c:if test="${item.gubun eq '02'}">
																	<c:if test="${item2.files eq item.linkId}">
																		<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
																			<input type="hidden" name="linkId" value="${item.linkId}" />
																			<input type="hidden" name="fileSn" value="${item.fileSn}" />
																			<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
																				<i class="icon-attachment fs-base me-1"></i>${item.lfile}
																			</a>
																			<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
																		</div>
																	</c:if>
																</c:if>
															</c:forEach>
														
														</c:when>
														<c:otherwise>
														
															<c:forEach items="${fileLst}" var="item" varStatus="status">
																<c:if test="${item.gubun eq '01'}">
																	<c:if test="${item2.files eq item.linkId}">
																		<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
																			<input type="hidden" name="linkId" value="${item.linkId}" />
																			<input type="hidden" name="fileSn" value="${item.fileSn}" />
																			<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
																				<i class="icon-attachment fs-base me-1"></i>${item.lfile}
																			</a>
																			<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
																		</div>
																	</c:if>
																</c:if>
															</c:forEach>
														
														</c:otherwise>
													</c:choose>


																				
												</c:when>
												<c:otherwise>

													<c:forEach items="${fileLst}" var="item" varStatus="status">
														<c:if test="${item.gubun eq '01'}">
															<c:if test="${item2.files eq item.linkId}">
																<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2" style="background:#f9fafb">
																	<input type="hidden" name="linkId" value="${item.linkId}" />
																	<input type="hidden" name="fileSn" value="${item.fileSn}" />
																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
																		<i class="icon-attachment fs-base me-1"></i>${item.lfile}
																	</a>
																	<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
																</div>
															</c:if>
														</c:if>
													</c:forEach>
												
												</c:otherwise>
											</c:choose>
											
										</c:when>
										<c:otherwise>
											<li class="list-group-item d-flex justify-content-between align-items-center py-2 px-2">
												<span>등록되어 있는 첨부파일이 없습니다</span>
											</li>
										</c:otherwise>
									</c:choose>
								</div>
							</c:forEach>
							
						</div>

					</div>
				</div>				
			</fieldset>

		</form>
	</div>
</div>

<div class="row my-2 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-between">
		<a class="btn btn-dark hte-button-100"
		   href="/project/contract/lst.do?projectNo=${param.projectNo}&amp;contractNo=${param.contractNo}&amp;mnId=${param.mnId}
			<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
			<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
			<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
			<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
			<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		>
			계약 목록
		</a>
		<div>
			<c:if test="${companyYn eq 'Y'}">
				<c:if test="${projectContractSel.contractState eq 'I'}">
					<button type="button" name="digitalSign" class="btn btn-dark close hte-button-100 ms-1">전자서명</button>
				</c:if>

				<c:if test="${projectContractSel.contractState eq 'S'}">
					<c:if test="${projectContractSel.revenueStamp eq 'Y'}">
						<fmt:parseNumber var="totalAmount" type="number" value="${projectContractSel.downPayment}" />
						<c:if test="${totalAmount * 1.1 > 10000000}">
							<button type="button" name="revenueStampPurchase" class="btn btn-dark close ms-1">전자수입인지 구매</button>
							<button type="button" name="revenueStampPurchaseCheck" class="btn btn-dark close ms-1">전자수입인지 구매 확인</button>
						</c:if>
					</c:if>
				</c:if>

			</c:if>
			<c:if test="${projectContractSel.contractState eq 'I'}">
				<c:if test="${companyYn ne 'Y'}">
					<c:if test="${projectContractSel.reguser eq user.getUserInfoVO().userKey}">
						<a class="btn btn-dark hte-button-100 ms-1"
						   href="/project/contract/upd.do?projectNo=${param.projectNo}&amp;contractNo=${param.contractNo}&amp;mnId=${param.mnId}
							<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
							<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
							<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
							<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
							<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
						>
							계약 편집
						</a>
					</c:if>
				</c:if>
			</c:if>
			<c:if test="${projectContractSel.contractState eq 'F'}">
				<c:if test="${companyYn ne 'Y'}">
					<c:if test="${projectContractSel.reguser eq user.getUserInfoVO().userKey}">
						<form id="frm2" name="frm2" method="post">
							<input hidden name="mnId" value="${param.mnId}" />
							<input hidden name="projectNo" value="${projectContractSel.projectNo}"/>
							<input hidden name="contractNo" value="${projectContractSel.contractNo}"/>
							<input hidden name="contractState" value="C" />
						</form>
						<button name="contractCancel" class="btn btn-danger ms-1 hte-button-100">계약 취소</button>
						<a class="btn btn-success hte-button-100 ms-1"
						   href="/project/contract/change/upd.do?projectNo=${param.projectNo}&amp;contractNo=${param.contractNo}&amp;mnId=${param.mnId}
									<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
									<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
									<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
									<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
									<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
						>
							변경 계약
						</a>
					</c:if>
				</c:if>
			</c:if>
			<c:if test="${projectContractSel.contractState eq 'C'}">
				<c:if test="${companyYn ne 'Y'}">
					<form id="frm2" name="frm2" method="post">
						<input hidden name="mnId" value="${param.mnId}" />
						<input hidden name="projectNo" value="${projectContractSel.projectNo}"/>
						<input hidden name="contractNo" value="${projectContractSel.contractNo}"/>
						<input hidden name="contractState" value="F" />
					</form>
					<button name="contractCancel" class="btn btn-secondary text-white hte-button-100 ms-1">계약 복원</button>
				</c:if>
			</c:if>
		</div>
	</div>
</div>

