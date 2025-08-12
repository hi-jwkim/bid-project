<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"					prefix="file" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="registerYn" value="Y"/>
<c:set var="managerYn" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'MANAGER'}">
			<c:set var="managerYn"	value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<c:if test="${managerYn eq 'Y'}">
	<c:if test="${ebidManaAssiProjCnt eq 0}">
		<c:set var="registerYn" value="N" />
	</c:if>
</c:if>

<c:choose>
	<c:when test="${registerYn eq 'Y'}">

		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2">
				<span class="mb-0 fw-bolder fs-lg">전자입찰 등록</span>
			</div>
			<div class="card-body p-2">
				<%
					String mainProjectJno = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectJno")));
					String mainProjectNm = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectNm")));
				%>
				<c:set var="mainProjectJno" value="${mainProjectJno}" />
				<c:set var="mainProjectNm" value="${mainProjectNm}" />
		
				<form id="frm1" name="frm1">
					<input type="hidden" name="mnId" value="${param.mnId}" />
					<input type="hidden" name="projectNo" <c:if test="${not empty mainProjectJno}">value="${mainProjectJno}"</c:if> />
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">프로젝트</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="projectNm" <c:if test="${not empty mainProjectJno}">value="${mainProjectNm}"</c:if> maxlength="50" class="form-control fs-base bg-light" autocomplete="off" title="프로젝트" readonly="readonly" disabled="disabled" placeholder="프로젝트" />
								<button type="button" name="projectSearch" class="input-group-text bg-dark text-white border-secondary">프로젝트 찾기</button>
							</div>
						</div>
					</div>				
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">입찰 제목</label><strong class="text-danger ps-1">*</strong>
							<input type="text" name="bidTitle" maxlength="50" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="입찰 제목" min="2" placeholder="입찰 제목" />
						</div>
					</div>				
		
					<div class="row">
						<div class="col-md-3 col-12 pe-md-1 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">입찰 종류</label><strong class="text-danger ps-1">*</strong>
							<div class="pt-0">
								<div class="border px-2 py-1 rounded" style="height:40px;line-height: 28px">
									${code:codeRadioTagStyle1('PROJECT',codeLst,'bidType','form-check-input form-check-input-dark','style="margin-top: 3px"','BID_TYPE','01','')}
								</div>
							</div>
						</div>
						<div class="col-md-3 col-12 ps-md-0 ps-2 pe-md-1 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">TBE 포함여부</label>
							<div class="pt-0">
								<div class="border px-2 py-1 rounded" style="height:40px">
									<div class="form-check form-check-inline" style="vertical-align: text-top" >
										<input type="checkbox" name="bidTbeYn" value="Y" id="bidTbeYn" class="form-check-input form-check-input-dark">
										<label class="form-check-label" for="bidTbeYn">포함</label>
									</div>
								</div>					
							</div>
						</div>
						<div class="col-md-3 col-6 ps-md-0 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">견적시작일</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="bidBegin" min="10" maxlength="10" class="form-control fs-base" autocomplete="off" title="견적시작일" placeholder="견적시작일" />
								<button type="button" name="calendar" class="btn btn-light bg-white start bidBegin"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
						<div class="col-md-3 col-6 ps-md-0 ps-0 pb-md-2 pb-0">
							<label class="form-label fw-bold mb-0">견적종료일</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="bidEnd" min="10" maxlength="10" class="form-control fs-base" autocomplete="off" title="견적종료일" placeholder="견적종료일" />
								<button type="button" name="calendar" class="btn btn-light bg-white end bidEnd"><i class="icon-calendar2 fs-base"></i></button>
							</div>
						</div>
					</div>				
		
					<div class="row companyInfo" style="display:none">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-0">
							<label class="form-label fw-bold mb-0">업체</label><strong class="text-danger ps-1">*</strong>
							<div class="input-group">
								<input type="text" name="companyNm" maxlength="50" class="form-control  bg-light" autocomplete="off" title="분류명" readonly="readonly" disabled="disabled" placeholder="업체" />
								<button type="button" name="companySearch" class="input-group-text bg-dark text-white border-secondary">업체 찾기</button>
							</div>
							<ul class="list-cno list-group list-group-bordered pt-1">
							</ul>
						</div>
					</div>				
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">실행금액</label>
							<input type="text" name="bidPrice" maxlength="15" class="form-control " autocomplete="off" title="실행금액" placeholder="실행금액" />
						</div>
					</div>				
		
					<label class="form-label fw-bold mb-0">구매담당자</label>
					<div class="border px-2 pt-1 mb-2 rounded">
						<div class="row">
							<div class="col-md-4 col-12 pe-md-1 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">이름</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group ">
									<input type="hidden" name="createUno" value="${user.getUserInfoVO().uno}" />
									<input type="text" name="createNm" value="${user.getUserInfoVO().usernm}" maxlength="50" class="form-control bg-light" autocomplete="off" title="구매담당자 이름" readonly="readonly" placeholder="구매담당자 이름" />
									<button type="button" name="managerSearch" class="input-group-text bg-dark text-white border-secondary"><i class="icon-search4 px-1 fs-base"></i></button>
								</div>
							</div>
							<div class="col-md-4 col-12 ps-md-0 ps-2 pe-md-1 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">연락처</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="createTel" value="${user.getUserInfoVO().tel}" maxlength="20" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="구매담당자 연락처" min="2" placeholder="구매담당자 연락처" />
							</div>
							<div class="col-md-4 col-12 ps-md-0 ps-2 pe-2 pb-md-2 pb-2">
								<label class="form-label fw-bold mb-0">이메일</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="createEmail" value="${user.getUserInfoVO().email}" maxlength="70" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="구매담당자 이메일" min="2" placeholder="구매담당자 이메일" />
							</div>
						</div>				
					</div>
							
					<div id="le" style="display:none">

						<label class="form-label fw-bold mb-0">기술담당자</label>
						<div class="border px-2 pt-2 mb-2 rounded">
							<div class="row">
								<div class="col-md-3 col-12 pe-md-1 pe-2 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">이름</label><strong class="text-danger ps-1">*</strong>
									<div class="input-group">
										<input type="hidden" name="leUno" />
										<input type="text" name="leNm" maxlength="50" class="form-control  bg-light" autocomplete="off" title="기술담당자 이름" readonly="readonly" placeholder="기술담당자 이름" />
										<button type="button" name="leSearch" class="input-group-text bg-dark text-white border-secondary"><i class="icon-search4 px-1 fs-base"></i></button>
									</div>
								</div>
								<div class="col-md-3 col-12 ps-md-0 ps-2 pe-md-1 pe-2 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">전화번호</label><strong class="text-danger ps-1">*</strong>
									<input type="text" name="leTel" maxlength="20" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="기술담당자 연락처" min="2" placeholder="기술담당자 연락처" />
								</div>
								<div class="col-md-3 col-12 ps-md-0 ps-2 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">이메일</label><strong class="text-danger ps-1">*</strong>
									<input type="text" name="leEmail" maxlength="70" class="form-control  maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="기술담당자 이메일" min="2" placeholder="기술담당자 이메일" />
								</div>
								<div class="col-md-3 col-12 ps-md-0 ps-2 pe-2 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">
										협력업체 영업담당자 공개
										<i class="fs-md icon-question3 cursor-pointer ms-1"
										   data-bs-toggle="tooltip"
										   data-bs-placement="top"
										   data-bs-html="true"
										   title="체크할 경우 기술담당자가 협력업체의 영업담당자 정보를 조회할 수 있습니다."></i>
									</label>
									<div class="input-group my-md-0 my-1 border rounded" style="height: 40px;">
										<input type="checkbox" name="showCnoManager" id="reveal-manager-checkbox" value="Y" class="form-check-input form-check-input-dark my-md-2 mx-1"/>
										<label id="reveal-manager-label" for="reveal-manager-checkbox" class="d-flex align-items-center">비공개</label>
									</div>
								</div>
							</div>
						</div>

					</div>				
		
		
					<div class="row">
						<div class="col-12 file-upload ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
							<div class="d-flex justify-content-between">
								<div>
									<label class="form-label fw-bold mb-0">첨부파일</label>
								</div>
								<small class="text-muted">
									<strong>${file:readableByteCount(500 * 1024 * 1024)}</strong> 미만의 파일만 업로드가능합니다.
								</small>
							</div>
							<input type="hidden" name="frmName" value="frm1" />
							<input type="hidden" name="gubun" value="01" disabled="disabled" />
							<input type="hidden" name="uploadType" value="01" disabled="disabled" />
							<input type="hidden" name="inflowType" value="01" disabled="disabled" />
							<input type="hidden" name="fileExt" value="*" disabled="disabled" />
							<input type="hidden" name="fileSize" value="${500 * 1024 * 1024}" disabled="disabled" />
							<input type="hidden" name="fileMultiUpload" value="Y" />
							<input type="file" name="files" id="filesCompany" class="form-control fileUpload" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
		
							<div class="progress mt-1 mb-3" style="display:none; height: 1.375rem;">
								<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
							</div>
		
							<ul id="fileCompany" class="file-upload-list list-group list-group-bordered display-none mt-1"></ul>
						</div>
					</div>
		
					<div class="row">
						<div class="col-md-12 pe-md-2 pe-2 pb-md-0 pb-0">
							<label class="form-label fw-bold mb-0">내용</label><strong class="text-danger ps-1">*</strong>
							<textarea name="bidNote" class="form-control " rows="5" title="내용"></textarea>
						</div>
					</div>				
		
		
				</form>
			
			</div>
		</div>
		<div class="row mb-5 d-flex justify-content-center">
			<div class="col-3 d-flex justify-content-between">
				<button type="button" name="ins" class="btn btn-primary hte-button-100">저장</button>
				<a href="javascript:window.history.back()" class="btn btn-light hte-button-100">취소</a>
			</div>
		</div>
			
			
		<div id="modal-project" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-full" style="max-width: 1400px;">
				<div class="modal-content">
		
					<form id="frm2" name="frm2">
						<input type="hidden" name="mnId" value="${param.mnId}" />
		
						<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
							<span class="mb-0 fw-bolder fs-lg">프로젝트</span>
							<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
						</div>
						<div class="modal-body p-2">
		
							<div class="row">
								<div class="col-md-2 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색</label>
									<select name="schKeyWord" class="form-select">
										<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트명</option>
										<option value="jobNo" <c:if test="${param.schKeyWord eq 'jobNo'}">selected</c:if>>프로젝트 번호</option>
										<option value="orderCompName" <c:if test="${param.schKeyWord eq 'orderCompName'}">selected</c:if>>발주처</option>
										<option value="jobPmName" <c:if test="${param.schKeyWord eq 'jobPmName'}">selected</c:if>>PM</option>
									</select>
								</div>
								<div class="col-md-3 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색어</label>
									<input type="text" name="schKeyValue" value="${param.schKeyValue}" min="2" maxlength="10" class="form-control " autocomplete="off" title="검색어" placeholder="검색어" />
								</div>
								<div class="col-md-1 col-12 ps-md-0 pb-md-2 pb-2">
									<div>
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<button type="button" name="search" class="btn btn-dark col-12">검색</button>
									</div>
								</div>
							</div>
		
							<div id="tableInfo" class="row">
							</div>
		
						</div>
						<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
							<button type="button" name="close" class="btn btn-dark hte-button-100">닫기</button>
						</div>
					</form>
				</div>
			</div>
		</div>
			
			
			
			
			
			
			
		<div id="modal-company" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-xl">
				<div class="modal-content">
		
					<form id="frm3" name="frm3" onsubmit="return false;">
						<input type="hidden" name="mnId" value="${param.mnId}" />
		
						<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
							<span class="mb-0 fw-bolder fs-lg">업체 찾기</span>
							<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
						</div>
						<div class="modal-body p-2">
		
							<div class="row">
								<div class="col-md-3 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색</label>
									<select name="schKeyWord" class="form-select">
										<option value="companyKor" <c:if test="${param.schKeyWord eq 'companyKor'}">selected</c:if>>회사명(국문)</option>
										<option value="companyEng" <c:if test="${param.schKeyWord eq 'companyEng'}">selected</c:if>>회사명(영문)</option>
										<option value="userId" <c:if test="${param.schKeyWord eq 'userId'}">selected</c:if>>사업자 번호</option>
										<option value="ceo" <c:if test="${param.schKeyWord eq 'ceo'}">selected</c:if>>대표자명</option>
									</select>
								</div>
								<div class="col-md-7 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색어</label>
									<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="검색어" />
								</div>
								<div class="col-md-2 col-12 ps-md-0 pb-md-2 pb-2">
									<div>
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<button type="button" name="search" class="btn btn-dark col-12">검색</button>
									</div>
								</div>
							</div>

							<div class="row mb-2 cnoList">
							</div>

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
							<button type="button" name="cancel" class="btn btn-dark hte-button-100">확인</button>
						</div>
					</form>
				</div>
			</div>
		</div>
			
			
		<div id="modal-manager" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-lg">
				<div class="modal-content">
		
					<form id="frm4" name="frm4" onsubmit="return false;">
						<input type="hidden" name="mnId" value="${param.mnId}" />
						<input type="hidden" name="schKeyWord" value="userIdName" />
		
						<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
							<span class="mb-0 fw-bolder fs-lg">구매담당자</span>
							<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
						</div>
						
						<div class="modal-body p-2">
		
							<div class="row">
								<div class="col-md-9 col-12 ps-md-2 ps-2 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색어</label>
									<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="아이디/이름/팀명/직급 통합검색" />
								</div>
								<div class="col-md-3 col-12 ps-md-0 pb-md-2 pb-2">
									<div>
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<button type="button" name="search" class="btn btn-dark col-12">검색</button>
									</div>
								</div>
							</div>
		
		
							<div id="tableInfo" class="row">
		
		
							</div>
		
						</div>
<%--						<div class="modal-footer bg-white d-flex justify-content-center align-items-end p-1">--%>
<%--							<button type="button" name="closeManager" class="btn btn-sm btn-light hte-button-100">선택 취소</button>--%>
<%--						</div>--%>
					</form>
				</div>
			</div>
		</div>
		
		
		<div id="modal-le" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-lg">
				<div class="modal-content">
		
					<form id="frm5" name="frm5" onsubmit="return false;">
						<input type="hidden" name="mnId" value="${param.mnId}" />
						<input type="hidden" name="schKeyWord" value="userIdName" />
		
						<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
							<span class="mb-0 fw-bolder fs-lg">기술담당자</span>
							<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
						</div>
						
						<div class="modal-body p-2">
		
							<div class="row">
								<div class="col-md-9 col-12 ps-md-2 ps-2 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색어</label>
									<input type="text" name="schKeyValue" value="${param.schKeyValue}" maxlength="10" class="form-control " autocomplete="off" title="검색어" placeholder="아이디/이름/팀명/직급 통합검색" />
								</div>
								<div class="col-md-3 col-12 ps-md-0 pb-md-2 pb-2">
									<div>
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<button type="button" name="search" class="btn btn-dark col-12">검색</button>
									</div>
								</div>
							</div>
		
							<div id="tableInfo" class="row">
		
		
							</div>
		
						</div>
<%--						<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">--%>
<%--							<button type="button" name="closeLe" class="btn btn-sm btn-light hte-button-100">선택 취소</button>--%>
<%--						</div>--%>
					</form>
				</div>
			</div>
		</div>		



	</c:when>
	<c:otherwise>
		<div class="card border border-dark border-opacity-50 shadow-none mb-1">
			<div class="card-header bg-light p-2">
				<span class="mb-0 fw-bolder fs-lg">전자입찰</span>
			</div>
			<div class="card-body p-5">
				<div class="pt-0 text-center">

					할당된 프로젝트 정보가 존재하지 않아 전자입찰 등록이 불가능합니다.

				</div>
			</div>
		</div>
	</c:otherwise>
</c:choose>


