<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"			prefix="code" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<%@ taglib uri="/WEB-INF/tlds/FileTaglib.tld"			prefix="file" %>


<div class="content container px-0">
    <!-- Basic card -->
    <div class="card mb-0">
        <div class="card-body">

            <div class="text-center my-3">
                <div class="d-inline-flex align-items-center justify-content-center mb-3 mt-2">
                    <img src="/images/htenc/htenc_logo_blue.png" width="80%" height="80%"/>
                </div>
                <h5 class="mb-0">전자입찰시스템 협력업체 비밀번호 찾기</h5>
            </div>
        </div>
    </div>

    <div class="card mb-2 mt-2">

        <div class="card-body pt-3 pb-2 px-md-3 px-2 pe-md-2 pe-0">
            <div class="row mx-0">

                <div class="col-md-12 col-12 ps-md-0 ps-0 pb-md-2 pb-2">

                    <form id="frm1" name="frm1" onsubmit="return false;">
                        <input type="hidden" name="idCheck" value="false" />
                        <input type="hidden" name="codeCheck" value="false" />

                        <div class="row">
                            <div class="col-md-6 col-12 pe-md-1 pb-md-2 pb-2">
                                <label class="form-label mb-0">사업자 번호</label><strong class="text-danger ps-1">*</strong>
                                <div class="input-group">
                                    <input type="text" name="userId" min="12" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="사업자번호" placeholder="사업자번호" />
                                    <button type="button" name="idCheck" class="input-group-text bg-dark text-white border-secondary">확인</button>
                                </div>
                                <i class="fs-base ms-2 mb-2">
                                    <span class="ms-1 fs-sm" id="passwordInfo">사업자 번호 입력 후 확인을 누르시면 등록된 모든 담당자 이메일로 인증코드가 발송됩니다.</span>
                                </i>
                            </div>
                            <div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
                                <label class="form-label mb-0">인증번호</label><strong class="text-danger ps-1">*</strong>
                                <div class="input-group">
                                    <input type="text" name="certiCode" min="12" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="인증번호" placeholder="인증번호" disabled />
                                    <button type="button" name="codeCheck" class="input-group-text bg-dark text-white border-secondary" disabled >확인</button>
                                </div>
                                <div id="passwordEmail">
                                </div>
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
                                <input type="password" name="passwd" min="8" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="비밀번호" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요."  disabled />
                            </div>
                            <div class="col-md-6 col-12 ps-md-0 pb-md-2 pb-2">
                                <div class="sidebar-logo d-flex justify-content-between align-items-between">
                                    <label class="form-label mb-0">비밀번호 확인<strong class="text-danger ps-1">*</strong></label>
                                    <div class="text-muted">
                                        <%-- 										<spring:message code="validate.member.register.message.passwd" /> --%>
                                    </div>
                                </div>
                                <input type="password" name="passwdRe" min="8" maxlength="12" class="form-control maxlength-badge-position" autocomplete="off" title="비밀번호 확인" placeholder="영문,숫자,특수문자를 조합하여 8~12자로 구성하세요."  disabled />
                            </div>
                        </div>
                    </form>

                </div>
            </div>

        </div>
    </div>
    <!-- /basic card -->

    <div class="row my-3 d-flex justify-content-center">
        <div class="col-md-4 col-8 d-flex justify-content-around">
            <button type="button" name="ins" class="btn btn-dark hte-button-100">변경</button>
            <a href="/sign/loginForm.do" class="btn btn-light hte-button-100">취소</a>
        </div>
    </div>

</div>