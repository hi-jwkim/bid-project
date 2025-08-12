<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"	 		prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="companyAllView" value="N" />
<c:set var="companyServiceView" value="N" />
<c:set var="companyFacilitiesView" value="N" />
<c:set var="companyConstructView" value="N" />

<c:set var="managerYn" value="N" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'SUPERADMIN' || item eq 'ADMIN'}">
			<c:set var="managerYn" value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<div class="card border border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">협력업체 정보</span>
			<div>
				<c:if test="${isReferee}">
					<!-- 추천인 요청 일 때 -->
					<c:if test="${userSel.approval eq '06' or userSel.approval eq '08'}">
						<%--//
							협력업체 요청이 들어왔을 경우, 버튼 활성화
						//--%>
						<button type="button" name="approvalComplete" class="btn btn-outline-dark bg-secondary text-white py-1">승인</button>
						<button type="button" name="approvalReject" class="btn btn-outline-dark bg-danger text-white py-1">반려</button>
					</c:if>
				</c:if>

				<c:if test="${not isReferee}">
					<!-- 일반 요청 일 때 -->
					<c:if test="${userSel.approval eq '02'}">
						<%--//
							협력업체 요청이 들어왔을 경우, 버튼 활성화
						//--%>
						<button type="button" name="approvalComplete" class="btn btn-outline-dark bg-secondary text-white py-1">승인</button>
						<button type="button" name="approvalReject" class="btn btn-outline-dark bg-danger text-white py-1">반려</button>
						<c:if test="${managerYn eq 'Y'}">
							<a href="/member/cmmn/passwd/upd.do?userKey=${param.userKey}&userGubun=company&mnId=${param.mnId}" class="btn btn-outline-dark bg-dark text-white py-1">비밀번호 변경</a>
						</c:if>
					</c:if>
				</c:if>
				<c:if test="${fn:length(approvalDenyReasonList) gt 1 }">
					<button name="approvalHistory" class="btn bg-dark text-white py-1">반려 이력</button>
				</c:if>
			</div>		
		</div>
	</div>
	<div class="card-body p-2">

		<fieldset disabled="disabled">

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">회사명(국문)</label>
					<input type="text" value="${userCompanySel.companyKor}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">회사명(영문)</label>
					<input type="text" value="${userCompanySel.companyEng}" class="form-control " />
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">사업자 번호</label>
					<input type="text" value="${userSel.userId}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">법인등록번호 / 주민등록번호</label>
					<input type="text" value="${userCompanySel.cssn}" class="form-control " />
				</div>
			</div>				

			<div class="row">
				<div class="col-md-6 col-12 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">대표자명</label>
					<input type="text" value="${userCompanySel.ceo}" class="form-control " />
				</div>

				<div class="col-md-6 col-12 ps-md-0 ps-2 pb-md-2 pb-2">
					<label class="form-label mb-0">업체 종류(국내/외)</label>
					<div class="pt-1 mt-1 ms-2">
						${code:codeCheckboxTagStyle1('USER',codeLst,'companyType','form-check-input form-check-input-dark','disabled=\'disabled\'','COMPANY_TYPE',userCompanySel.companyType,'')}
						<div class="form-check form-check-inline">
							<input type="checkbox" name="companyForegin" value="Y" id="companyForegin" class="form-check-input form-check-input-dark" <c:if test="${userCompanySel.companyForegin eq 'Y'}">checked="checked"</c:if> disabled="disabled" /> 
							<label class="form-check-label" for="companyForegin">국외</label>
						</div>
					</div>
				</div>
			</div>				


			<c:choose>
				<c:when test="${userCompanySel.companyForegin eq 'Y'}">
					<c:set var="companyAllView" value="Y" />	
				</c:when>
				<c:otherwise>
				
					<c:set var="text" value="${fn:split(userCompanySel.companyType,'@_@')}" />
					<c:forEach var="gubun" items="${text}" varStatus="status3">
						<c:if test="${gubun eq '01'}">
							<c:set var="companyServiceView" value="Y" />
						</c:if>
						<c:if test="${gubun eq '02'}">
							<c:set var="companyFacilitiesView" value="Y" />						
						</c:if>
						<c:if test="${gubun eq '03'}">
							<c:set var="companyConstructView" value="Y" />						
						</c:if>
					</c:forEach>
				
				</c:otherwise>
			</c:choose>

			<div class="row">
				<div class="col-12 pb-md-2 pb-2">

					<label class="form-label mb-0">사업자 등록증 사본</label>
					<div class="border rounded pe-md-1" style="background:#f9fafb;height: 40px;">

						<c:set var="fileCnt" value="0" />
						<c:forEach items="${fileLst}" var="item" varStatus="status">
							<c:if test="${item.gubun eq '00'}">
								<c:set var="fileCnt" value="${fileCnt + 1}" />
							</c:if>
						</c:forEach>
						<c:choose>
							<c:when test="${fileCnt ne 0}">
								<c:forEach items="${fileLst}" var="item" varStatus="status">
									<c:if test="${item.gubun eq '00'}">
										<c:if test="${userCompanySel.linkId eq item.linkId}">
											<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
												<input type="hidden" name="linkId" value="${item.linkId}" />
												<input type="hidden" name="fileSn" value="${item.fileSn}" />
												<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
													<i class="icon-attachment fs-base me-1"></i>${item.lfile}
												</a>
												<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
											</div>

											<%--
											<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2">
												<span>
													<i class="icon-file-empty fs-base d-block d-md-none me-1"></i>
													<span class="d-none d-md-block">${item.lfile}</span>
												</span>
												<span>
													<i class="icon-download4 fs-sm mx-1" title="${item.lfile}"></i>
													<input type="hidden" name="linkId" value="${item.linkId}" />
													<input type="hidden" name="fileSn" value="${item.fileSn}" />
													<a class="download text-secondary font-size-sm mx-0" style="cursor:pointer">다운로드</a>
												</span>
											</li>
											 --%>
										</c:if>
									</c:if>
								</c:forEach>
							</c:when>
							<c:otherwise>
								<li class="list-group-item d-flex justify-content-between align-items-center py-2 px-2">
									<span>등록되어 있는 통장 사본이 없습니다</span>
								</li>
							</c:otherwise>
						</c:choose>
					</div>

				</div>
			</div>
			
			<div class="row">
				<div class="col-md-3 col-3 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">은행</label>
					<input type="text" value="${userCompanySel.paymentBank}" class="form-control " />
				</div>
				<div class="col-md-3 col-9 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-2 pb-2">
					<label class="form-label mb-0">예금자</label>
					<input type="text" value="${userCompanySel.paymentDepositor}" class="form-control " />
				</div>
				<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
					<label class="form-label mb-0">계좌번호</label>
					<input type="text" value="${userCompanySel.paymentNumber}" class="form-control " />
				</div>
			</div>

			<div class="row">
				<div class="col-12 pb-md-2 pb-2">

					<label class="form-label mb-0">통장 사본</label>
					<div class="border rounded pe-md-1" style="background:#f9fafb;height: 40px;">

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
										<c:if test="${userCompanySel.linkId eq item.linkId}">
											<div class="list-group-item d-flex justify-content-between ps-2 pe-1 py-2">
												<input type="hidden" name="linkId" value="${item.linkId}" />
												<input type="hidden" name="fileSn" value="${item.fileSn}" />
												<a class="download text-dark mx-0" style="cursor:pointer" title="${item.lfile}">
													<i class="icon-attachment fs-base me-1"></i>${item.lfile}
												</a>
												<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
											</div>
											<%--
											<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2">
												<span>
													<i class="icon-file-empty fs-base d-block d-md-none me-1"></i>
													<span class="d-none d-md-block">${item.lfile}</span>
												</span>
												<span>
													<i class="icon-download4 fs-sm mx-1"></i>
													<input type="hidden" name="linkId" value="${item.linkId}" />
													<input type="hidden" name="fileSn" value="${item.fileSn}" />
													<a class="download text-secondary font-size-sm mx-0" style="cursor:pointer">다운로드</a>
												</span>
											</li>
											 --%>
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
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">대표 전화</label>
					<input type="text" value="${userCompanySel.tel}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">대표 이메일</label>
					<input type="text" value="${userCompanySel.email}" class="form-control " />
				</div>
			</div>				

	
			<div class="row">
				<div class="col-md-3 col-3 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">우편번호</label>
					<input type="text" value="${userCompanySel.post}" class="form-control " />
				</div>
				<div class="col-md-5 col-9 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-2 pb-2">
					<label class="form-label mb-0">주소</label>
					<input type="text" value="${userCompanySel.address}" class="form-control " />
				</div>
				<div class="col-md-4 col-12 ps-md-0 pb-md-2 pb-2">
					<label class="form-label mb-0">나머지 주소</label>
					<input type="text" value="${userCompanySel.addressMod}" class="form-control " />
				</div>
			</div>


			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">업체상태</label>
					<input type="text" value="${code:codeNm('USER',codeLst,'BIZ_STATE',userCompanySel.bizState,'')}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">협력업체 승인 상태</label>
					<input type="text" value="${code:codeNm('USER',codeLst,'APPROVAL',userSel.approval,'')}" class="form-control " />
				</div>
			</div>		

			<c:if test="${userSel.approval eq '04' or userSel.approval eq '07' or userSel.approval eq '08'}">
				<div class="row">
					<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
						<div>
							<label class="form-label mb-0">반려 사유</label>
						</div>
						<textarea rows="3" class="form-control maxlength-badge-position">${userSel.denyReason}</textarea>
					</div>
				</div>
			</c:if>

			<c:if test="${userSel.approval eq '02'}">
				<c:if test="${not empty userSel.refUno}">
					<div class="row">
						<div class="col-12 ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
							<div>
								<label class="form-label mb-0">추천인 의견/검토</label>
							</div>
							<textarea rows="3" class="form-control maxlength-badge-position">${userSel.refReason}</textarea>
						</div>
					</div>
				</c:if>
			</c:if>

		<%--
			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
					<label class="form-label mb-0">업체상태</label>
					<input type="text" value="${code:codeNm('USER',codeLst,'BIZ_STATE',userCompanySel.bizState,'')}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
					<label class="form-label mb-0">회원상태</label>
					<input type="text" value="${code:codeNm('USER',codeLst,'USER_STATE',userSel.userState,'')}" class="form-control " />
				</div>
			</div>				
 --%>
			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1">
					<label class="form-label mb-0">수정일자</label>
					<input type="text" value="${fn:substring(userSel.upddate,0,19)}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0">
					<label class="form-label mb-0">등록일자</label>
					<input type="text" value="${fn:substring(userSel.regdate,0,19)}" class="form-control " />
				</div>
			</div>

			<div class="row">
				<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2 mt-2">
					<label class="form-label mb-0">추천인 이름</label>
					<input type="text" value="${userSel.refName}" class="form-control " />
				</div>

				<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2 mt-2">
					<label class="form-label mb-0">추천인 메일</label>
					<input type="text" value="${userSel.refEmail}" class="form-control " />
				</div>
			</div>

		</fieldset>

	</div>
</div>

<div class="row my-2 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/member/user/company/application/lst.do?mnId=${param.mnId}<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if><c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if><c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		   class="btn bg-dark text-white">
			협력업체 목록
		</a>
	</div>
</div>

<div class="card border border border-dark border-opacity-50 shadow-none mb-4">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">담당자 정보</span>
			<div></div>		
		</div>
	</div>
	<div class="card-body p-2">

		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="10%" />
					<col width="10%" />
					<col width="10%" />
					<col width="5%" />
					<col width="10%" />
					<col width="10%" />
					<col width="15%" />
					<col width="*" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>번호</th>
						<th>직원명</th>
						<th>직함</th>
						<th>담당</th>
						<th>영업구분</th>
						<th>직통전화</th>
						<th>휴대전화</th>
						<th>이메일</th>
						<th>비고</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty userCompanyManagerLst}">
							<c:forEach items="${userCompanyManagerLst}" var="item" varStatus="status">
								<tr class="text-center">
									<td scope="row">${fn:length(userCompanyManagerLst) - (status.count-1)}</td>
									<td>${item.userName}</td>
									<td>${item.duty}</td>
									<td>${item.task}</td>
									<td>
										<c:if test="${item.salesGubun eq 'Y'}">영업</c:if>
									</td>
									<td>${item.tel}</td>
									<td>${item.hp}</td>
									<td>${item.email}</td>
									<td class="text-start">${item.note}</td>
								</tr>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="8" class="text-center">담당자 정보가 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>	


	</div>
</div>







<c:if test="${companyServiceView eq 'Y' || companyAllView eq 'Y'}">
	<div class="card border border border-dark border-opacity-50 shadow-none mb-4">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(용역)</span>
				<div></div>		
			</div>
		</div>
		<div class="card-body p-2">
	
			<div class="table-responsive">
				<table id="table-service" class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="10%" />
						<col width="15%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="*" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>Level 1</th>
							<th>Level 2</th>
							<th>Level 3</th>
							<th>인력현황(상시/가용)</th>
							<th>면허(자격)현황</th>
							<th>보유장비(프로그램등)</th>
							<th>설립일자</th>
							<th>비고</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyServiceLst}">
								<c:forEach items="${userCompanyServiceLst}" var="item" varStatus="status">
									<tr>
									    <c:set var="td_1" />
									    <c:set var="td_2" />
									    <c:set var="td_3" />
									    <c:set var="td_4" />
										<c:set var="text" />
									    <c:if test="${not empty handlingItemServiceLst}">
											<c:forEach items="${handlingItemServiceLst}" var="item2" varStatus="status2">
												<c:if test="${item.ctgrId eq item2.ctgrId}">
													<c:set var="text" value="${fn:split(item2.ctgrNmPath,'/')}" />
												</c:if>
											</c:forEach>
										</c:if>
									    <c:forEach var="textValue" items="${text}" varStatus="status3">
											<c:if test="${status3.index eq 1}">
												<c:set var="td_1" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 2}">
												<c:set var="td_2" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 3}">
												<c:set var="td_3" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 4}">
												<c:set var="td_4" value="${textValue}" />
											</c:if>
										</c:forEach>
										<td>
											<c:choose>
												<c:when test="${not empty td_2}">${td_2}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_3}">${td_3}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_4}">${td_4}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td class="text-center">${item.manpower}</td>
										<td class="text-center">${item.certified}</td>
										<td>${item.equipment}</td>
										<td class="text-center">${item.dateOfEstablishment}</td>
										<td class="text-start">${item.note}&nbsp;</td>
									</tr>					
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="8" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
								</tr>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>
	
		</div>
	</div>
</c:if>


<c:if test="${companyFacilitiesView eq 'Y' || companyAllView eq 'Y'}">
	<div class="card border border border-dark border-opacity-50 shadow-none mb-4">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(설비)</span>
				<div></div>		
			</div>
		</div>
		<div class="card-body p-2">
	
			<div class="table-responsive">
					
				<table id="table-facilities" class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="10%" />
						<col width="15%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="10%" />
						<col width="*" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>Level 1</th>
							<th>Level 2</th>
							<th>Level 3</th>
							<th>PQ자료첨부</th>
							<th>취급 ITEM MAKER</th>
							<th>주요거래처</th>
							<th>주요납품실적</th>
<%--							<th>PQ자료첨부</th>--%>
							<th>비고</th>
						</tr>
					</thead>
					<tbody>
						
						<c:choose>
							<c:when test="${not empty userCompanyFacilitiesLst}">
								<c:forEach items="${userCompanyFacilitiesLst}" var="item" varStatus="status">
									<tr>
									    <c:set var="td_1" />
									    <c:set var="td_2" />
									    <c:set var="td_3" />
									    <c:set var="td_4" />
										<c:set var="text" />
									    <c:if test="${not empty handlingItemFacilitiesLst}">
											<c:forEach items="${handlingItemFacilitiesLst}" var="item2" varStatus="status2">
												<c:if test="${item.ctgrId eq item2.ctgrId}">
													<c:set var="text" value="${fn:split(item2.ctgrNmPath,'/')}" />
												</c:if>
											</c:forEach>
										</c:if>
									    <c:forEach var="textValue" items="${text}" varStatus="status3">
											<c:if test="${status3.index eq 1}">
												<c:set var="td_1" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 2}">
												<c:set var="td_2" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 3}">
												<c:set var="td_3" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 4}">
												<c:set var="td_4" value="${textValue}" />
											</c:if>
										</c:forEach>
										<td>
											<c:choose>
												<c:when test="${not empty td_2}">${td_2}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_3}">${td_3}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_4}">${td_4}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td class="text-center">
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item3" varStatus="status3">
														<c:if test="${item.linkId eq item3.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item3.linkId}" />
																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
										<td class="text-start">${item.note}&nbsp;</td>
										<td class="text-center">${item.itemMaker}</td>
										<td class="text-center">${item.majorClient}</td>
										<td>${item.majorDelivery}</td>
<%--										<td class="text-center">--%>
<%--											<c:if test="${not empty fileLst}">--%>
<%--												<ul class="list-group" style="list-style: none">--%>
<%--													<c:forEach items="${fileLst}" var="item3" varStatus="status3">--%>
<%--														<c:if test="${item.linkId eq item3.linkId}">--%>
<%--															<li>--%>
<%--																<span>--%>
<%--																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>--%>
<%--																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>--%>
<%--																	<input type="hidden" name="linkId" value="${item3.linkId}" />--%>
<%--																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />--%>
<%--																</span>--%>
<%--															</li>--%>
<%--														</c:if>--%>
<%--													</c:forEach>--%>
<%--												</ul>--%>
<%--											</c:if>												--%>
<%--										</td>--%>
<%--										<td class="text-start">${item.note}&nbsp;</td>--%>
									</tr>					
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="8" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
								</tr>
							</c:otherwise>
						</c:choose>					
						
					</tbody>
				</table>
			</div>	
	
		</div>
	</div>
</c:if>


<c:if test="${companyConstructView eq 'Y' || companyAllView eq 'Y'}">
	<div class="card border border border-dark border-opacity-50 shadow-none mb-4">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">품목 <small>&amp;</small> 공종 <small>&amp;</small> 주요거래처(공사)</span>
				<div></div>
			</div>
		</div>
		<div class="card-body p-2">
			<div class="table-responsive">
					
				<table id="table-construct" class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="10%" />
						<col width="15%" />
						<col width="10%" />
						<col width="10%" />
						<col width="*" />
						<col width="10%" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>Level 1</th>
							<th>Level 2</th>
							<th>Level 3</th>
							<th>공사지명원 첨부파일</th>
							<th>보유면허</th>
							<th>주요거래처</th>
							<th>공사실적</th>
<%--							<th>공사지명원 첨부파일</th>							--%>
						</tr>
					</thead>
					<tbody>
						
						<c:choose>
							<c:when test="${not empty userCompanyConstructLst}">
								<c:forEach items="${userCompanyConstructLst}" var="item" varStatus="status">
									<tr>
									    <c:set var="td_1" />
									    <c:set var="td_2" />
									    <c:set var="td_3" />
									    <c:set var="td_4" />
										<c:set var="text" />
									    <c:if test="${not empty handlingItemConstructLst}">
											<c:forEach items="${handlingItemConstructLst}" var="item2" varStatus="status2">
												<c:if test="${item.ctgrId eq item2.ctgrId}">
													<c:set var="text" value="${fn:split(item2.ctgrNmPath,'/')}" />
												</c:if>
											</c:forEach>
										</c:if>
									    <c:forEach var="textValue" items="${text}" varStatus="status3">
											<c:if test="${status3.index eq 1}">
												<c:set var="td_1" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 2}">
												<c:set var="td_2" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 3}">
												<c:set var="td_3" value="${textValue}" />
											</c:if>
											<c:if test="${status3.index eq 4}">
												<c:set var="td_4" value="${textValue}" />
											</c:if>
										</c:forEach>
										<td>
											<c:choose>
												<c:when test="${not empty td_2}">${td_2}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_3}">${td_3}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td>
											<c:choose>
												<c:when test="${not empty td_4}">${td_4}</c:when>
												<c:otherwise>
													<small class="d-none">${status.index}</small>
												</c:otherwise>
											</c:choose>
										</td>
										<td class="text-center">
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item3" varStatus="status3">
														<c:if test="${item.linkId eq item3.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item3.linkId}" />
																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
										<td class="text-center">${item.certified}</td>
										<td class="text-center">${item.majorClient}</td>
										<td>${item.constructResult}&nbsp;</td>
<%--										<td class="text-center">--%>
<%--											<c:if test="${not empty fileLst}">--%>
<%--												<ul class="list-group" style="list-style: none">--%>
<%--													<c:forEach items="${fileLst}" var="item3" varStatus="status3">--%>
<%--														<c:if test="${item.linkId eq item3.linkId}">--%>
<%--															<li>--%>
<%--																<span>--%>
<%--																	<a class="download text-dark mx-0" style="cursor:pointer" title="${item3.lfile}">다운로드</a>--%>
<%--																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item3.lfile}"></i>--%>
<%--																	<input type="hidden" name="linkId" value="${item3.linkId}" />--%>
<%--																	<input type="hidden" name="fileSn" value="${item3.fileSn}" />--%>
<%--																</span>--%>
<%--															</li>--%>
<%--														</c:if>--%>
<%--													</c:forEach>--%>
<%--												</ul>--%>
<%--											</c:if>												--%>
<%--										</td>--%>
									</tr>					
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="8" class="text-center no-ctgr">등록된 분류가 없습니다.</td>
								</tr>
							</c:otherwise>
						</c:choose>				
						
					</tbody>
				</table>
			</div>	
		
		</div>
	</div>
</c:if>


<div class="card border border border-dark border-opacity-50 shadow-none mb-2">
	<div class="card-header bg-light p-2">
		<div class="d-flex justify-content-between align-items-center">
			<span class="mb-0 fw-bolder fs-lg">
				신용평가(
				<c:set var="companyCheckView" value="N" />
				<c:choose>
					<c:when test="${companyAllView eq 'Y'}">
						용역,설비,공사
					</c:when>
					<c:otherwise>
						<c:if test="${companyServiceView eq 'Y'}">
							용역
							<c:set var="companyCheckView" value="Y" />
						</c:if>
						<c:if test="${companyFacilitiesView eq 'Y'}">
							<c:if test="${companyCheckView eq 'Y'}">,</c:if>
							설비
							<c:set var="companyCheckView" value="Y" />
						</c:if>
						<c:if test="${companyConstructView eq 'Y'}">
							<c:if test="${companyCheckView eq 'Y'}">,</c:if>
							공사
						</c:if>
					</c:otherwise>
				</c:choose>
				)
			</span>
			<div></div>
		</div>
	</div>
	<div class="card-body p-2">

		<div class="table-responsive">
			<table class="table table-bordered table-hover table-xs">
				<colgroup>
					<col width="5%" />
					<col width="5%" />
					<col width="10%" />
					<col width="10%" />
					<col width="10%" />
					<col width="10%" />
					<col width="*" />
				</colgroup>
				<thead>
					<tr class="table-light text-center">
						<th>순번</th>
						<th>년도</th>
						<th>매출액</th>
						<th>신용 등급</th>
						<th>현금 흐름 등급</th>
						<th>증빙 서류</th>
						<th>기타</th>
					</tr>
				</thead>
				<tbody>
					<c:choose>
						<c:when test="${not empty userCompanyCreditRatingLst}">
							<c:forEach items="${userCompanyCreditRatingLst}" var="item" varStatus="status">
								<c:if test="${status.count < 6}">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyCreditRatingLst) - (status.count-1)}</td>
										<td>${item.creditYear}</td>
										<td class="text-end"><strong>${item.sales}</strong>&nbsp;<c:if test="${not empty item.sales}">원</c:if></td>
										<td>${item.creditRank}</td>
										<td>${item.moneyRank}</td>
										<td>
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item2" varStatus="status2">
														<c:if test="${item.linkId eq item2.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item2.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item2.linkId}" />
																	<input type="hidden" name="fileSn" value="${item2.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>										
										</td>
										<td class="text-start">${item.note}</td>
									</tr>
								</c:if>
							</c:forEach>
						</c:when>
						<c:otherwise>
							<tr>
								<td colspan="7" class="text-center">신용평가 정보가 없습니다</td>
							</tr>
						</c:otherwise>
					</c:choose>
				</tbody>
			</table>
		</div>	

	</div>
</div>

<c:if test="${companyConstructView eq 'Y' || companyAllView eq 'Y'}">
	<div class="card border border border-dark border-opacity-50 shadow-none mb-4">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">보유면허</span>
				<div></div>
			</div>
		</div>
		<div class="card-body p-2">
	
			<div class="table-responsive">
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="20%" />
						<col width="20%" />
						<col width="15%" />
						<col width="10%" />
						<col width="*" />
						<col width="10%" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>순번</th>
							<th>업종명</th>
							<th>주력분야</th>
							<th>등록번호</th>
							<th>등록일자</th>
							<th>발행기관</th>
							<th>사본파일</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyLicenseLst}">
								<c:forEach items="${userCompanyLicenseLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyLicenseLst) - (status.count-1)}</td>
										<td>${item.business}</td>
										<td>${item.mainField}</td>
										<td>${item.registerNumber}</td>
										<td>${item.registerDate}</td>
										<td>${item.issuingInstitution}</td>
										<td>
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item2" varStatus="status2">
														<c:if test="${item.linkId eq item2.linkId}">
															<li>
																<span>
																	<a class="download text-dark mx-0" style="cursor:pointer">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item2.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item2.linkId}" />
																	<input type="hidden" name="fileSn" value="${item2.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
									</tr>
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="7" class="text-center">보유면허(공사) 정보가 없습니다</td>
								</tr>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>	
		</div>
	</div>
</c:if>


<c:if test="${companyConstructView eq 'Y' || companyAllView eq 'Y'}">
	<div class="card border border border-dark border-opacity-50 shadow-none mb-1">
		<div class="card-header bg-light p-2">
			<div class="d-flex justify-content-between align-items-center">
				<span class="mb-0 fw-bolder fs-lg">인증 및 기타(공사)</span>
				<div></div>
			</div>
		</div>
		<div class="card-body p-2">
			<div class="table-responsive">
				<table class="table table-bordered table-hover table-xs">
					<colgroup>
						<col width="5%" />
						<col width="20%" />
						<col width="25%" />
						<col width="25%" />
						<col width="10%" />
						<col width="*" />
					</colgroup>
					<thead>
						<tr class="table-light text-center">
							<th>순번</th>
							<th>인증번호</th>
							<th>인증명</th>
							<th>인증기관</th>
							<th>인증일</th>
							<th>사본파일</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${not empty userCompanyCertifiedLst}">
								<c:forEach items="${userCompanyCertifiedLst}" var="item" varStatus="status">
									<tr class="text-center">
										<td scope="row">${fn:length(userCompanyCertifiedLst) - (status.count-1)}</td>
										<td>${item.certifiedNumber}</td>
										<td>${item.certifiedName}</td>
										<td>${item.certifiedOrgan}</td>
										<td>${item.certifiedDate}</td>
										<td>
											<c:if test="${not empty fileLst}">
												<ul class="list-group" style="list-style: none">
													<c:forEach items="${fileLst}" var="item2" varStatus="status2">
														<c:if test="${item.linkId eq item2.linkId}">
															<li>
																<%--
																<span>
																	<i class="icon-file-empty me-1"></i>${item2.lfile}
																</span>
																 --%>
																<span>
																	<%--
																	<span class="px-3"><fmt:formatNumber value="${item2.fileSize}" type="number"/> byte</span>
																	 --%>
																	<a class="download text-dark mx-0" style="cursor:pointer">다운로드</a>
																	<i class="icon-download4 fs-base pt-0 me-md-0 mx-0" title="${item2.lfile}"></i>
																	<input type="hidden" name="linkId" value="${item2.linkId}" />
																	<input type="hidden" name="fileSn" value="${item2.fileSn}" />
																</span>
															</li>
														</c:if>
													</c:forEach>
												</ul>
											</c:if>
										</td>
									</tr>
								</c:forEach>
							</c:when>
							<c:otherwise>
								<tr>
									<td colspan="7" class="text-center">인증 및 기타 정보가 없습니다</td>
								</tr>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>	
		</div>
	</div>
</c:if>

<%--<div class="row my-2 d-flex justify-content-center">--%>
<%--	<div class="col-12 d-flex justify-content-end">--%>
<%--		<a href="/member/user/company/lst.do?mnId=${param.mnId}" class="btn bg-dark text-white">협력업체 목록</a>--%>
<%--	</div>--%>
<%--</div>--%>

<div id="modal-refer" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm2" name="frm2" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="userKey" value="${userSel.userKey}" />
				<input type="hidden" name="userId" value="${userSel.userId}" />
				<input type="hidden" name="refUno" value="${userSel.refUno}" />
				<%--				<input type="hidden" name="approval" value="03" />--%>
				<c:choose>
					<c:when test="${userSel.approval eq '06' or userSel.approval eq '08'}">
						<input type="hidden" name="approval" value="02" />
					</c:when>
					<c:otherwise>
						<input type="hidden" name="approval" value="03" />
					</c:otherwise>
				</c:choose>

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">추천인 승인</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">
							<label class="form-label mb-0">의견/검토</label>
							<textarea name="refReason" rows="5" maxlength="500" class="form-control  maxlength-badge-position" autocomplete="off" title="비고"></textarea>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="referSave" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="referClose" class="btn btn-light close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>


<div id="modal-reject" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">

			<form id="frm1" name="frm1" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="userKey" value="${userSel.userKey}" />
				<input type="hidden" name="userId" value="${userSel.userId}" />
<%--				<input type="hidden" name="approval" value="03" />--%>
				<c:choose>
					<c:when test="${userSel.approval eq '06' or userSel.approval eq '08'}">
						<input type="hidden" name="approval" value="02" />
					</c:when>
					<c:otherwise>
						<input type="hidden" name="approval" value="03" />
					</c:otherwise>
				</c:choose>
				<input type="hidden" name="refUno" value="${userSel.refUno}" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">반려 사유</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>
				<div class="modal-body p-2">

					<div class="row">
						<div class="col-12 ps-2 ps-md-2">
							<label class="form-label mb-0">사유</label>
							<textarea name="denyReason" rows="5" maxlength="500" class="form-control  maxlength-badge-position" autocomplete="off" title="비고"></textarea>
						</div>
					</div>

				</div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="save" class="btn btn-dark hte-button-75">저장</button>
					<button type="button" name="close" class="btn btn-light close hte-button-75">취소</button>
				</div>
			</form>
		</div>
	</div>
</div>

<div id="modal-deny-history" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-sm">
		<div class="modal-content">
			<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
				<span class="mb-0 fw-bolder fs-lg">반려처리 이력</span>
				<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
			</div>
			<div class="m-2" style="border-top:solid #ddd 1px">
				<div class="modal-body p-0 sticky-header" style="height: 300px">
					<table class="table table-bordered table-hover table-xs">
						<colgroup>
							<col width="80px;"/>
							<col />
							<col width="127px" />
						</colgroup>
						<thead>
							<tr>
								<th class="text-center">순번</th>
								<th class="text-center">보완요청 내용</th>
								<th class="text-center">반려일시</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${approvalDenyReasonList}" var="item" varStatus="status">
								<tr>
									<td class="text-center py-1">${status.count}</td>
									<td class="px-2 py-1">${item.denyReason}</td>
									<td class="text-center py-1">${fn:split(item.regdate,'.')[0]}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>

				</div>
			</div>
			<div>
				<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
					<button type="button" name="close" class="btn btn-light close hte-button-75">닫기</button>
				</div>
			</div>
		</div>
	</div>
</div>
