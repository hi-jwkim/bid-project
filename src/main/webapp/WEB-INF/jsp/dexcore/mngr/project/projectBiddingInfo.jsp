<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"					prefix="file" %>
<%@ taglib uri="/WEB-INF/tlds/XssTaglib.tld"					prefix="xss" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="authYn"		value="N" />
<c:set var="companyYn"	value="N" />
<c:set var="createYn"	value="N" />
<c:set var="leYn"		value="N" />
<%-- <c:set var="editingYn"	value="N" /> --%>
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'COMPANY'}">
			<c:set var="companyYn"	value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<c:if test="${user.getUserInfoVO().uno eq projectBidSel.createUno || user.getUserInfoVO().uno eq projectBidSel.reguser}">
	<c:set var="createYn"	value="Y" />
</c:if>

<c:if test="${projectBidSel.bidTbeYn eq 'Y' and not empty projectBidSel.leUno and user.getUserInfoVO().uno eq projectBidSel.leUno}">
	<c:set var="createYn"	value="N" />
	<c:set var="leYn"		value="Y" />
</c:if>

<c:set var="inputCheck" value="true" />
<c:set var="giveupCheck" value="false" />

<c:if test="${not empty user.getUserInfoVO().cno && empty user.getUserInfoVO().uno}">
	<c:if test="${projectBidSel.bidType eq '02'}">
		<c:set var="inputCheck" value="false" />
		<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
			<c:if test="${item.cno eq user.getUserInfoVO().cno}">
				<c:set var="inputCheck" value="true" />
			</c:if>
		</c:forEach>
		<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
			<c:if test="${item.cno eq user.getUserInfoVO().cno}">
				<c:if test="${item.cnoState eq 'O' && not empty item.giveupRegdate}">
					<c:set var="giveupCheck" value="true" />
				</c:if>
			</c:if>
		</c:forEach>
	</c:if>
</c:if>

<c:choose>
	<c:when test="${inputCheck}">


		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">전자입찰 상세</span>
				<c:if test="${projectBidSel.reguser eq user.getUserInfoVO().userKey}">
					<%--//
                        작성자만 편집 가능[1차 때 편집, 견적 종료일 때 편집]
                    //--%>
					<c:if test="${projectBidSel.bidState ne 'SB'}">
						<a class="btn btn-dark hte-button-100 py-1"
						   href="/project/bidding/upd.do?projectNo=${param.projectNo}&amp;bidNo=${param.bidNo}&amp;mnId=${param.mnId}
							<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
							<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
							<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
							<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
							<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
						>
							편집
						</a>
					</c:if>
				</c:if>
			</div>
			<div class="card-body p-2">
				<form id="frm0" name="frm0">
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" />
				</form>
				
				<fieldset disabled="disabled">
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">프로젝트</label>
							<input type="text" value="${projectSel.jobName}" class="form-control " />
						</div>
					</div>				
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">입찰 제목</label>
							<input type="text" value="${projectBidSel.bidTitle}" class="form-control "/>
						</div>
					</div>				
		
					<div class="row">
						<div class="col-md-3 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">입찰 종류</label>
							<div class="pt-0">
								<div class="border px-2 py-1 rounded" style="background:#f9fafb;height:40px; line-height: 28px">
									${code:codeNm('PROJECT',codeLst,'BID_TYPE',projectBidSel.bidType,'')}
								</div>
							</div>
						</div>
						<div class="col-md-3 col-6 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">TBE 포함여부</label>
							<div class="pt-0">
								<div class="border px-2 py-1 rounded" style="background:#f9fafb;height:40px; line-height: 28px">
									<div class="form-check form-check-inline">
										<input type="checkbox" name="bidTbeYn" value="Y" id="bidTbeYn" <c:if test="${projectBidSel.bidTbeYn eq 'Y'}">checked="checked"</c:if> class="form-check-input form-check-input-dark" style="margin-top: 3px">
										<label class="form-check-label" for="bidTbeYn">포함</label>
									</div>
								</div>					
							</div>
						</div>
						<div class="col-md-3 col-6 ps-md-0 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">견적시작일</label>
							<input type="text" value="${projectBidSel.bidBegin}" class="form-control " />
						</div>
						<div class="col-md-3 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">견적종료일</label>
							<input type="text" value="${projectBidSel.bidEnd}" class="form-control " />
						</div>
					</div>				
		
					<c:if test="${projectBidSel.bidType eq '02'}">
						<c:if test="${createYn eq 'Y' or (leYn eq 'Y' and projectBidSel.bidState ne 'BI')  }">
							<%--//
								업체 일 경우, 경쟁 업체가 보이지 않아야 하기 때문 업체가 아닐 경우에만 보여짐
							//--%>
							<form id="frm1" name="frm1" onsubmit="return false;">
								<div class="row companyInfo">
									<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
										<label class="form-label fw-bold mb-0">업체</label>
										<ul class="list-cno list-group list-group-bordered pt-0">
											<c:forEach items="${projectBidCnoLst}" var="item" varStatus="status">
												<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2" style="background:#f9fafb;">
													<input type="hidden" name="arrCno" value="${item.cno}" />
													<span class="arrCnoName">${item.userId} - ${item.companyKor}</span>
													<span class='pe-2'>
													</span>
												</li>
											</c:forEach>
										</ul>
									</div>
								</div>
							</form>				
						</c:if>
					</c:if>

					<c:if test="${createYn eq 'Y'}">
						<%--//
							협력업체가 아닐 경우에만 실행금액 보여짐 
						//--%>
						<div class="row">
							<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">실행금액</label>
								<input type="hidden" name="money" value="${projectBidSel.bidPrice}" />
								<input type="text" value="<fmt:formatNumber value="${projectBidSel.bidPrice}" type="number"/>" class="form-control "/>
							</div>
						</div>				
					</c:if>
		
					<label class="form-label fw-bold mb-0">구매담당자</label>
		
					<div class="border px-2 pt-1 mb-2 rounded">
						<div class="row">
							<div class="col-md-4 col-4 pe-md-1 pe-1 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">이름</label>
								<input type="text" value="${createUnoSel.userName}"  class="form-control "/>
							</div>
							<div class="col-md-4 col-4 ps-md-0 ps-0 pe-md-1 pe-1 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">연락처</label>
								<input type="text" name="createTel" value="${projectBidSel.createTel}" class="form-control " />
							</div>
							<div class="col-md-4 col-4 ps-md-0 ps-0 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">이메일</label>
								<input type="text" name="createEmail" value="${projectBidSel.createEmail}" class="form-control " />
							</div>
						</div>
					</div>

					<c:set var="colMd" value="col-md-3" />
					<c:if test="${createYn ne 'Y'}">
						<c:set var="colMd" value="col-md-4" />
					</c:if>
		
					<c:if test="${projectBidSel.bidTbeYn eq 'Y'}">
						<label class="form-label fw-bold mb-0">기술담당자</label>
						<div class="border px-2 pt-2 mb-2 rounded">
							<div id="le" class="row">
								<div class="${colMd} col-4 pe-md-1 pe-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">이름</label>
									<input type="text" value="${leUnoSel.userName}" class="form-control "/>
								</div>
								<div class="${colMd} col-4 ps-md-0 ps-0 pe-md-1 pe-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">전화번호</label>
									<input type="text" value="${projectBidSel.leTel}" class="form-control " />
								</div>
								<div class="${colMd} col-4 ps-md-0 ps-0 pe-md-2 pe-2 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">이메일</label>
									<input type="text" value="${projectBidSel.leEmail}" class="form-control "/>
								</div>
								<c:if test="${createYn eq 'Y'}">
									<div class="${colMd} col-12 ps-md-0 pe-md-2 pe-2 pb-md-2 pb-2">
										<label class="form-label fw-bold mb-0">
											협력업체 영업담당자 공개 여부
											<i class="fs-md icon-question3 cursor-pointer ms-1"
											   data-bs-toggle="tooltip"
											   data-bs-placement="top"
											   data-bs-html="true"
											   title="공개일 경우 기술담당자가 협력업체의 영업담당자 정보를 조회할 수 있습니다."></i>
										</label>
										<div class="pt-0">
											<div class="border px-2 py-1 rounded" style="background:#f9fafb;height:40px; line-height: 28px">
												<c:choose>
													<c:when test="${projectBidSel.showCnoManager eq 'Y'}">
														<label class="form-check-label">공개</label>
													</c:when>
													<c:otherwise>
														<label class="form-check-label">비공개</label>
													</c:otherwise>
												</c:choose>
											</div>
										</div>
									</div>
								</c:if>
							</div>
						</div>
					</c:if>
		
					<div class="row">
						<div class="col-12 file-upload ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">첨부파일</label>
							<div class="border rounded pe-md-1" style="background:#f9fafb;">
								<c:set var="fileCnt" value="0" />
								<c:forEach items="${fileLst}" var="item" varStatus="status">
									<c:if test="${item.gubun eq '01'}">
										<c:set var="fileCnt" value="${fileCnt + 1}" />
									</c:if>
								</c:forEach>
								<c:choose>
									<c:when test="${fileCnt ne 0}">
										<c:forEach items="${fileLst}" var="item" varStatus="status">
											<c:if test="${item.gubun eq '01'}">
												<c:if test="${projectBidSel.files eq item.linkId}">
													<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
														<input type="hidden" name="linkId" value="${item.linkId}" />
														<input type="hidden" name="fileSn" value="${item.fileSn}" />
														<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
															<i class="icon-attachment fs-base me-1"></i>${item.lfile}
														</a>
														<i class="icon-download4 pt-1 me-md-0 mx-1"></i>
													</div>
												</c:if>
											</c:if>
										</c:forEach>
									</c:when>
									<c:otherwise>
										<li class="list-group-item d-flex justify-content-between align-items-center py-2 px-2">
											<span>등록되어 있는 첨부파일이 없습니다</span>
										</li>
									</c:otherwise>
								</c:choose>
							</div>
						</div>
					</div>
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-1">
							<label class="form-label fw-bold mb-0">입찰 내용</label>
							<div class="card mb-0" style="min-height: 200px;">
								<div class="card-body px-2 py-2">
									${xss:unescape(projectBidSel.bidNote)}
								</div>
							</div>	
						</div>
					</div>				
		
				</fieldset>
			</div>
		</div>
	
	</c:when>
	<c:otherwise>
	
		<div class="border p-2 rounded" style="background:#ffffff">
			<div class="py-2 px-2 text-center">
				<span>참여할 권한이 없습니다.</span>
			</div>
		</div>
	
	</c:otherwise>
</c:choose>

<div class="row my-2 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-between">
		<a class="btn btn-dark hte-button-100"
			href="/project/bidding/lst.do?mnId=${param.mnId}
					<c:if test="${not empty param.searchStartDate}">&amp;searchStartDate=${param.searchStartDate}</c:if>
					<c:if test="${not empty param.searchEndDate}">&amp;searchEndDate=${param.searchEndDate}</c:if>
					<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
					<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
					<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		>
			입찰 목록
		</a>
		<div>
			<c:if test="${projectBidSel.bidState eq 'SB' }">
				<c:if test="${projectContractBidNoCnt eq 0}">
					<c:if test="${createYn eq 'Y'}">
						<button type="button" name="contractCreate" class="btn btn-outline-dark bg-primary text-white ms-1">전자계약 생성</button>
					</c:if>
				</c:if>
			</c:if>

			<button type="button" name="estimateSubmit" class="btn btn-outline-dark bg-primary text-white ms-1 ms-1" style="display:none">
				<c:choose>
					<c:when test="${projectBidSel.bidState eq 'FE'}">최종견적서 제출</c:when>
					<c:when test="${projectBidSel.bidState eq 'RE'}">재견적서 제출</c:when>
					<c:otherwise>입찰 참여</c:otherwise>
				</c:choose>
			</button>

			<c:if test="${projectBidSel.bidOrder eq 0 && empty projectBidSel.estimateOrder }">
				<c:if test="${!giveupCheck}">
					<button type="button" name="estimateGiveupSubmit" class="btn btn-outline-dark bg-danger text-white ms-1 ms-1" style="display:none">
						견적 포기
					</button>
				</c:if>
			</c:if>
		</div>
	</div>
</div>



<c:if test="${projectBidSel.bidState eq 'BI'}">
	<div id="modal-giveup" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">

				<form id="frmGiveup" name="frmGiveup">
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" value="${projectSel.jno}" />
					<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
	
					<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
						<span class="mb-0 fw-bolder fs-lg">견적 포기</span>
						<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
					</div>
					<div id="giveupInfo" class="modal-body p-2">
						<div class="row">
							<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
								<textarea name="giveupReason" class="form-control  maxlength-badge-position" maxlength="150" rows="5" title="포기사유"></textarea>
							</div>
						</div>				
					</div>
					<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
						<button type="button" name="giveupIns" class="btn btn-dark">저장</button>
						<button type="button" name="close" class="btn btn-light close">취소</button>
					</div>
				</form>

			</div>
		</div>
	</div>
</c:if>



<c:if test="${projectBidSel.bidState eq 'SB'}">
	<%--//	종료일 때만 사용	//--%>



	<%--// 전자계약 모달 --%>
	<div id="modal-contract" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
		<div class="modal-dialog modal-xl">
			<div class="modal-content">
	
				<form id="frm2" name="frm2" onsubmit="return false;">
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" value="${projectSel.jno}" />
					<input type="hidden" name="inputGubun" value="01" />
					<input type="hidden" name="bidNo" value="${projectBidSel.bidNo}" />
	
					<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
						<span class="mb-0 fw-bolder fs-lg">전자계약 생성</span>
						<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
					</div>
					
					<div class="modal-body p-2">
	
						<div class="row">
							<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">프로젝트</label>
								<input type="text" value="${projectSel.jobName}" class="form-control bg-light" disabled="disabled" />
							</div>
						</div>				
			
						<div class="row">
							<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">계약 제목</label>
								<input type="text" name="title" value="${projectBidSel.bidTitle}" class="form-control  bg-light" readonly="readonly" />
							</div>
							<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">전자수입인지 여부</label><strong class="text-danger ps-1">*</strong>
								${code:codeSelectTagStyle1('PROJECT', codeLst,'revenueStamp','form-select ','','REVENUE_STAMP','','선택')}
							</div>
						</div>

						<div class="row">
							<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">업체명</label>
								<input type="hidden" name="cno" value="${projectBidCnoEstimateSbSel.cno}" />
								<input type="hidden" name="userKey" value="${projectBidCnoEstimateSbSel.userKey}" />
								<input type="text" value="${projectBidCnoEstimateSbSel.companyKor}" class="form-control  bg-light" disabled="disabled" />
							</div>
							<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">계약담당자</label><strong class="text-danger ps-1">*</strong>
								<select name="cnoManager" class="form-select ">
									<c:forEach items="${userCompanyManagerLst}" var="item" varStatus="status">
										<option value="${item.code}" <c:if test="${item.salesGubun eq 'Y'}">selected</c:if>>${item.userName}</option>
									</c:forEach>
								</select>
							</div>
						</div>				

						<div class="row">
							<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">PONO</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="pono" maxlength="30" class="form-control  maxlength-badge-position" autocomplete="off" title="PONO" placeholder="PONO" />
							</div>
							<div class="col-md-3 col-12 ps-md-1 pe-md-0 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">계약일</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group">
									<input type="text" name="contractDay" min="10" maxlength="10" class="form-control start" autocomplete="off" title="계약일" placeholder="계약일" readonly="readonly" />
									<button type="button" name="calendar" class="btn btn-light bg-white contractDay"><i class="icon-calendar2 fs-base"></i></button>
								</div>
							</div>
							<div class="col-md-3 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">계약 종료일</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group">
									<input type="text" name="contractFinalDay" min="10" maxlength="10" class="form-control start2" autocomplete="off" title="계약 종료일" placeholder="계약 종료일" readonly="readonly" />
									<button type="button" name="calendar" class="btn btn-light bg-white contractFinalDay"><i class="icon-calendar2 fs-base"></i></button>
								</div>
							</div>
						</div>				

						<div class="row">
							<div class="col-md-6 col-12 pe-md-0 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">계약금</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="downPayment" value="<fmt:formatNumber value="${projectBidCnoEstimateSbSel.bidMoney}" type="number"/>" class="form-control  bg-light" readonly/>
							</div>
							<div class="col-md-6 col-12 ps-md-1 pe-md-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">화폐 단위</label><strong class="text-danger ps-1">*</strong>
								${code:codeSelectTagStyle1('PROJECT', codeLst,'monetaryUnit','form-select ','','MONETARY_UNIT','KRW','')}
							</div>
						</div>				

						<div class="row">
							<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
								<div class="d-flex justify-content-between">
									<div>
										<label class="form-label fw-bold mb-0">계약서(PDF)</label><strong class="text-danger ps-1">*</strong>
									</div>
									<small class="text-muted">
										<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
									</small>
								</div>
								<input type="hidden" name="frmName" value="frm2" />
								<input type="hidden" name="gubun" value="01" disabled="disabled" />
								<input type="hidden" name="uploadType" value="01" disabled="disabled" />
								<input type="hidden" name="inflowType" value="01" disabled="disabled" />
								<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
								<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
								<input type="hidden" name="fileMultiUpload" value="N" />
								<input type="file" name="files" id="filesContract" class="form-control  fileUpload" accept="${propFileUploadExts}" />
								<div class="progress mt-1 mb-3" style="display:none; height: 1.375rem;">
									<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
								</div>
								<ul id="fileContract" class="file-upload-list list-group list-group-bordered display-none mt-1"></ul>
							</div>
						</div>				
	
					</div>
					<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
						<button type="button" name="contractIns" class="btn btn-dark hte-button-75">저장</button>
						<button type="button" name="close" class="btn btn-light hte-button-75 close">취소</button>
					</div>
				</form>
			</div>
		</div>
	</div>

</c:if>