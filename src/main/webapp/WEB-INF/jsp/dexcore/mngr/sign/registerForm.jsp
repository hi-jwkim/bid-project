<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="content container px-0">
	<a class="mt-2 btn fs-6 fw-bold col-8"
	   href="/sign/register/help.do"
	   onclick="window.open(this.href, '_blank', 'width=750, height=950');
									return false;">
		<div id='register-guide'style="position: fixed; z-index: 1; top: 7%; left: 18%; width: 120px; height: 120px; background-color: #eef7ff; border-radius: 50%; display: flex; flex-direction: column; justify-content: center; align-items: center; border: 3px solid #ececec; cursor: pointer; color: grey" title="협력업체 등록 가이드">
			<i class="icon-book" style="font-size: 60px"></i>
			<span class="text-center fs-sm fw-bold">협력업체 등록<br /> 가이드</span>
		</div>
	</a>

	<!-- Basic card -->
	<div class="card mb-0">
		<div class="card-body">

			<div class="text-center my-3">
				<div class="d-inline-flex align-items-center justify-content-center mb-3 mt-2">
					<img src="/images/htenc/htenc_logo_blue.png" width="80%" height="80%"/>
				</div>
				<h5 class="mb-0">전자입찰시스템 협력업체 등록</h5>
			</div>
		</div>
	</div>

	<div class="card mb-2 mt-2">
		<div class="card-body">

			<div class="row">
				<div class="col-md pt-2">

					<div class="row">
						<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
							<c:out value="${ethicalOath}" escapeXml="false" />

							<div class="row">
								<div class="d-inline-flex align-items-center justify-content-center pt-3">
									<div class="py-2 px-5 bg-secondary rounded">
										<div class="row">
											<div class="col-md">
												<label class="form-check text-white" for="oathAgreeYn">
													<input type="checkbox" name="oathAgreeYn" id="oathAgreeYn" class="form-check-input form-check-input-white " />
													<span class="form-check-label">동의</span>
												</label>
											</div>
										</div>
									</div>
								</div>
							</div>

						</div>

						<div class="col-md-6 col-12 ps-md-1 pb-md-2 pt-md-0 pt-5 pb-2">
							<c:out value="${privacyPolicy}" escapeXml="false" />

							<div class="row">
								<div class="d-inline-flex align-items-center justify-content-center pt-3">
									<div class="py-2 px-5 bg-secondary rounded">
										<div class="row">
											<div class="col-md">
												<label class="form-check text-white" for="policyAgreeYn">
													<input type="checkbox" name="policyAgreeYn" id="policyAgreeYn" class="form-check-input form-check-input-white " />
													<span class="form-check-label">동의</span>
												</label>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>


				</div>

			</div>

		</div>
	</div>
	
	<div class="card mb-2">

		<div class="card-body pt-3 pb-2 px-md-3 px-2 pe-md-2 pe-0">
			<div class="row mx-0">

				<div class="col-md-12 col-12 ps-md-0 ps-0 pb-md-2 pb-2">

					<form id="frm1" name="frm1" onsubmit="return false;">
			 			<input type="hidden" name="mnId" value="${param.mnId}" />
						<input type="hidden" name="idCheck" value="false" />

						<div class="row">
							<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
								<label class="form-label mb-0">회사명(국문)</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="companyKor" min="2" maxlength="50" class="form-control maxlength-badge-position" autocomplete="off" title="회사명(국문)" placeholder="회사명(국문)" />
							</div>
							<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
								<label class="form-label mb-0">회사명(영문)</label>
								<input type="text" name="companyEng" min="2" maxlength="100" class="form-control maxlength-badge-position" autocomplete="off" title="회사명(영문)" placeholder="회사명(영문)" />
							</div>
						</div>				
			
						<div class="row">
							<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
								<label class="form-label mb-0">사업자 번호</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group">
									<input type="text" name="userId" min="12" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="사업자번호" placeholder="사업자번호" />
									<button type="button" name="idCheck" class="input-group-text bg-dark text-white border-secondary">중복 확인</button>
								</div>
							</div>
			
							<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
								<label class="form-label mb-0">법인등록번호 / 주민등록번호</label>
								<input type="text" name="cssn" maxlength="20" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="법인 번호 / 개인 사업자 번호" placeholder="법인-법인등록번호, 개인-주민등록번호" />
							</div>
						</div>

						<div class="row">
							<div class="col-md-6 col-12 pe-md-1 pe-2 pb-md-2 pb-2">
								<label class="form-label mb-0">대표자명</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="ceo" min="2" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="대표자명" placeholder="대표자명" />
							</div>
							<div class="col-md-6 col-12 ps-md-0 ps-2 pb-md-2 pb-2">
								<label class="form-label mb-0">업체 종류(국내/외)</label><strong class="text-danger ps-1">*</strong>
								<div class="pt-2 ms-1">
									${code:codeCheckboxTagStyle1('USER',codeLst,'companyType','form-check-input form-check-input-dark','','COMPANY_TYPE','','')}
									<div class="form-check form-check-inline">
										<input type="checkbox" name="companyForegin" value="Y" id="companyForegin" class="form-check-input form-check-input-dark" /> 
										<label class="form-check-label" for="companyForegin">국외</label>
									</div>
								</div>
							</div>
						</div>				
		
						<div class="row">
							<div class="col-12 file-upload ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
								<div class="d-flex justify-content-between">
									<div>
										<label class="form-label mb-0">사업자 등록증 사본</label><strong class="text-danger ps-1">*</strong>
									</div>
									<small class="text-muted">
										<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
									</small>
								</div>
								<input type="hidden" name="frmName" value="frm1" />
								<input type="hidden" name="gubun" value="00" disabled="disabled" />
								<input type="hidden" name="uploadType" value="01" disabled="disabled" />
								<input type="hidden" name="inflowType" value="01" disabled="disabled" />
								<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
								<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
								<input type="file" name="files" id="filesCompany" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
			
								<div class="progress mt-1 mb-3" style="display:none; height: 1.375rem;">
									<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
								</div>
			
								<ul id="fileCompany" class="file-upload-list list-group list-group-bordered display-none mt-0" style="line-height: 28px"></ul>
							</div>
						</div>

						<div class="row">
							<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
								<div class="sidebar-logo d-flex justify-content-between align-items-between">
									<label class="form-label mb-0">비밀번호<strong class="text-danger ps-1">*</strong></label>
									<div class="text-muted">
<%-- 										<spring:message code="validate.member.register.message.passwd" /> --%>
									</div>
								</div>
								<input type="password" name="passwd" min="8" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="비밀번호" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요." />
							</div>
							<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
								<div class="sidebar-logo d-flex justify-content-between align-items-between">
									<label class="form-label mb-0">비밀번호 확인<strong class="text-danger ps-1">*</strong></label>
									<div class="text-muted">
<%-- 										<spring:message code="validate.member.register.message.passwd" /> --%>
									</div>
								</div>
								<input type="password" name="passwdRe" min="8" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="비밀번호 확인" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요." />
							</div>
						</div>				
			
						<div class="row">
							<div class="col-md-3 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
								<label class="form-label mb-0">결제 은행</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="paymentBank" min="2" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="결제은행" placeholder="결제은행" />
							</div>
							<div class="col-md-3 col-6 ps-md-0 ps-0 pe-md-1 pe-2 pb-md-2 pb-2">
								<label class="form-label mb-0">예금자</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="paymentDepositor" min="2" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="예금자" placeholder="예금자" />
							</div>
							<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
								<label class="form-label mb-0">계좌번호</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="paymentNumber" min="2" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="계좌번호" placeholder="계좌번호" />
							</div>
						</div>
			
						<div class="row">
							<div class="col-12 file-upload ps-2 ps-md-2 pe-2 pb-md-2 pb-2">
								<div class="d-flex justify-content-between">
									<div>
										<label class="form-label mb-0">통장사본</label><strong  id="fileUploadRow" class="text-danger ps-1">*</strong>
									</div>
									<small class="text-muted">
										<strong>${file:readableByteCount(propFileUploadSize)}</strong> 미만의 파일만 업로드가능합니다.
									</small>
								</div>
								<input type="hidden" name="frmName" value="frm1" />
								<input type="hidden" name="gubun" value="01" disabled="disabled" />
								<input type="hidden" name="uploadType" value="01" disabled="disabled" />
								<input type="hidden" name="inflowType" value="01" disabled="disabled" />
								<input type="hidden" name="fileExt" value="${propFileUploadExts}" disabled="disabled" />
								<input type="hidden" name="fileSize" value="${propFileUploadSize}" disabled="disabled" />
								<input type="file" name="files" id="filesBank" class="form-control fileUpload" accept="${propFileUploadExts}" <c:if test="${not empty fileLst}">style="display:none"</c:if> />
			
								<div class="progress mt-1 mb-3" style="display:none; height: 1.375rem;">
									<div class="progress-bar bg-dark text-white" style="width: 0%"></div>
								</div>
			
								<ul id="fileBank" class="file-upload-list list-group list-group-bordered display-none mt-0" style="line-height: 28px"></ul>
							</div>
						</div>
			
			
						<div class="row">
							<div class="col-md-6 col-6 pe-md-1 pe-1 pb-md-2 pb-2">
								<label class="form-label mb-0">대표번호</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="tel" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="대표번호" placeholder="대표번호" />
							</div>
			
							<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2">
								<label class="form-label mb-0">이메일</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="email" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="이메일" placeholder="이메일" />
							</div>
						</div>
			
						<div class="row">
							<div id="postSearchRow" class="col-md-3 pe-md-1 pb-md-0 pb-2">
								<label class="form-label mb-0">우편번호</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group">
					            	<input type="text" name="post" min="5" maxlength="6" class="form-control bg-light text-dark" readonly="readonly" autocomplete="off" title="우편번호" placeholder="우편번호" />
									<button type="button" name="postSearch" class="input-group-text bg-dark text-white border-secondary">우편번호 조회</button>
								</div>
							</div>
							<div id="addressRow" class="col-md-5 ps-md-0 pe-md-1 pb-md-0 pb-2">
								<label class="form-label mb-0">주소</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="address" maxlength="70" class="form-control bg-light" readonly="readonly" autocomplete="off" title="주소" placeholder="주소" />
							</div>
							<div id="addressModRow" class="col-md-4 ps-md-0 pb-md-0 pb-0">
								<label id="addressModLabel" class="form-label mb-0">나머지 주소</label>
								<input type="text" id="addressModInput" name="addressMod" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="나머지주소" placeholder="나머지 주소" />
							</div>
						</div>

						<div class="row">
							<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2 mt-2">
								<label class="form-label mb-0">추천인</label><strong class="text-danger ps-1">*</strong>
								<div class="input-group">
									<input type="hidden" name="refUno" />
									<input type="text" name="refName" maxlength="50" class="form-control  bg-light" autocomplete="off" title="추천인 이름" readonly="readonly" placeholder="추천인 이름" />
									<button type="button" name="refereeIdCheck" class="input-group-text bg-dark text-white border-secondary">추천인 검색</button>
								</div>
							</div>

							<div class="col-md-6 col-6 ps-md-0 ps-0 pb-md-2 pb-2 mt-2">
								<label class="form-label mb-0">추천인 이메일</label><strong class="text-danger ps-1">*</strong>
								<input type="text" name="refEmail" maxlength="70" class="form-control maxlength-badge-position" autocomplete="off" title="이메일" placeholder="이메일" />
							</div>
						</div>


					</form>

				</div>
			</div>				

		</div>
	</div>
	<div class="card mb-2">
		<div class="card-header px-md-3 px-2 py-2">
			<div class="sidebar-logo d-flex justify-content-between align-items-between">
				<div>영업담당자 정보</div>
			</div>
		</div>
		<div class="card-body pt-2 pb-3 px-md-3 px-2 pe-md-3 pe-2">

			<form id="frm2" name="frm2" onsubmit="return false;">

				<div class="row">
					<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
						<label class="form-label mb-0">이름</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="userName" maxlength="10" class="form-control maxlength-badge-position border-slate-300 text-dark" autocomplete="off" title="담당자 이름" min="2" placeholder="담당자 이름">
					</div>
					<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
						<label class="form-label mb-0">이메일</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="managerEmail" maxlength="50" class="form-control maxlength-badge-position" autocomplete="off" title="담당자 이메일" placeholder="담당자 이메일">
					</div>
				</div>				
	
	
				<div class="row">
					<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
						<label class="form-label mb-0">직함</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="duty" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="담당자 직함" placeholder="담당자 직함">
					</div>
					<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
						<label class="form-label mb-0">담당</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="task" maxlength="30" class="form-control maxlength-badge-position" autocomplete="off" title="담당" placeholder="영업">
					</div>
				</div>				
	
				<div class="row">
					<div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
						<label class="form-label mb-0">직통전화</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="managerTel" maxlength="20" class="form-control maxlength-badge-position" autocomplete="off" title="담당자 직통전화" placeholder="담당자 직통전화">
					</div>
					<div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
						<label class="form-label mb-0">휴대전화</label><strong class="text-danger ps-1">*</strong>
						<input type="text" name="hp" maxlength="13" class="form-control maxlength-badge-position" autocomplete="off" title="담당자 휴대전화" placeholder="담당자 휴대전화">
					</div>
				</div>				
	
				<div class="row">
					<div class="col-12 ps-2 ps-md-2 pe-2">
						<label class="form-label mb-0">비고</label>
						<textarea name="note" rows="3" maxlength="100" class="form-control maxlength-badge-position" autocomplete="off" title="담당자 비고" placeholder="담당자 비고"></textarea>
					</div>
				</div>

			</form>
			
		</div>

	</div>


	<!-- /basic card -->

	<div class="row my-3 d-flex justify-content-center">
		<div class="col-md-4 col-8 d-flex justify-content-around">
			<button type="button" name="ins" class="btn btn-dark hte-button-100">등록</button>
			<a href="/sign/loginForm.do" class="btn btn-light hte-button-100">취소</a>
		</div>
	</div>

</div>

<!-- 추천인 검색 모달 -->
<div id="modal-referee" class="modal fade" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<form id="frmReferee" name="frmReferee" onsubmit="return false;">
				<input type="hidden" name="mnId" value="${param.mnId}" />
				<input type="hidden" name="schKeyWord" value="userIdName" />

				<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
					<span class="mb-0 fw-bolder fs-lg">추천인 검색</span>
					<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
				</div>

				<div class="modal-body p-2">
					<div class="row">
						<div class="col-md-9 col-12 ps-md-2 ps-2 pe-md-1 pb-md-2 pb-2">
							<label class="form-label fw-bold mb-0">검색어</label>
							<input type="text" name="schKeyValue" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="아이디/이름/팀명/직급 통합검색" />
						</div>
						<div class="col-md-3 col-12 ps-md-0 pb-md-2 pb-2">
							<label class="d-none d-md-block mt-0">&nbsp;</label>
							<button type="button" name="search" class="btn btn-dark col-12">검색</button>
						</div>
					</div>
					<div id="tableInfo" class="row"></div>
				</div>
			</form>
		</div>
	</div>
</div>