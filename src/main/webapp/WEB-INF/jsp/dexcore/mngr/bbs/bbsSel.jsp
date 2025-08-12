<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" 				prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions"			prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"					prefix="code" %>
<%@ taglib uri="/WEB-INF/tlds/UserInfoTaglib.tld"				prefix="user" %>
<%@ taglib uri="/WEB-INF/tlds/XssTaglib.tld"					prefix="xss" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />
<c:set var="managerYn" value="N" />

<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'SUPERADMIN' || item eq 'ADMIN' || item eq 'ROOT'}">
			<c:set var="managerYn" value="Y" />
		</c:if>
	</c:forEach>
	<c:if test="${managerYn eq 'Y'}">
		<c:choose>
			<c:when test="${param.mnId eq 'f07c7b19-9058-49a1-969d-782ee6771ed0'}">
				<c:set var="managerYn" value="Y" />
			</c:when>
			<c:otherwise>
				<c:set var="managerYn" value="N" />
			</c:otherwise>
		</c:choose>
	</c:if>
</c:if>


<div class="card border border-dark border-opacity-50 shadow-none mb-1">
	<div class="card-header bg-light p-2 d-flex justify-content-between align-items-center">
		<span class="mb-0 fw-bold fs-base">공지사항 상세</span>
		<div>
			<c:if test="${managerYn eq 'Y'}">
				<a href="/bbs/upd.do?tbl=${param.tbl}&amp;code=${param.code}&amp;mnId=${param.mnId}
					<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
					<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
					<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
				   class="btn btn-dark py-1">편집</a>
				<button type="button" name="btnBbsDel" class="btn btn-outline-dark bg-danger text-white py-1">삭제</button>
			</c:if>
		</div>
	</div>
	<div class="card-header p-2">

		<form id="frm1" name="frm1" onsubmit="return false;">
			<input type="hidden" name="mnId" value="${param.mnId}" />
			<input type="hidden" name="tbl" value="${bbsSel.tbl}" />
			<input type="hidden" name="code" value="${bbsSel.code}" />
		</form>

		<fieldset disabled="disabled">

			<fmt:parseDate var="regDate" value="${bbsSel.regdate}" pattern="yyyy-MM-dd HH"/>
			<fmt:parseDate var="updDate" value="${bbsSel.upddate}" pattern="yyyy-MM-dd HH"/>
			<c:set var="isSameHour" value="${regDate eq updDate}"/>

			<div class="row">
				<div class="col-md-8 col-12 pb-2">
					<label class="form-label mb-0">제목</label>
					<input type="text" value="${bbsSel.title}" class="form-control" />
				</div>
				<div class="col-md-4 col-12 ps-md-0 ps-2">
					<label class="form-label mb-0">작성일자</label>
					<input type="text" value="<fmt:formatDate value="${bbsSel.regdate}" pattern="yyyy-MM-dd HH:mm" /><c:if test="${!isSameHour}">  ( <fmt:formatDate value="${bbsSel.upddate}" pattern="yyyy-MM-dd HH:mm" />에 수정 )</c:if>" class="form-control text-dark" />
				</div>
			</div>

			<div class="row">
				<div class="col-12 pb-0">
					<label class="form-label mb-0">내용</label>
					<div class="card mb-0" style="min-height: 200px;">
						<div class="card-body px-2 py-2">
							${xss:unescape(bbsSel.detail)}
						</div>
					</div>	
				</div>
			</div>
			
			<c:if test="${bbsTblSel.pdsYn eq 'Y'}">

				<div class="row">
					<div class="col-12 ps-2 ps-md-2 pe-2 pt-2">
						<label class="form-label mb-0">첨부파일</label>
						<ul class="list-group list-group-bordered">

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
											<li class="list-group-item d-flex justify-content-between align-items-center px-2 py-2">
												<span>
													<i class="icon-attachment me-1"></i>${item.lfile}
												</span>
												<span>
													<i class="icon-download4 fs-base pt-1 me-md-0 mx-1"></i>
													<input type="hidden" name="linkId" value="${item.linkId}" />
													<input type="hidden" name="fileSn" value="${item.fileSn}" />
													<a class="download text-secondary mx-0" style="cursor:pointer">다운로드</a>
												</span>
											</li>
										</c:if>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<li class="list-group-item d-flex justify-content-between align-items-center py-2 px-2">
										<span>등록되어 있는 첨부파일이 없습니다</span>
									</li>
								</c:otherwise>
							</c:choose>
						</ul>
					</div>
				</div>
			</c:if>
			
		</fieldset>
	</div>

</div>

<div class="row my-1 d-flex justify-content-center">
	<div class="col-12 d-flex justify-content-start">
		<a href="/bbs/lst.do?tbl=${param.tbl}&amp;mnId=${param.mnId}
			<c:if test="${not empty param.schKeyWord}">&amp;schKeyWord=${param.schKeyWord}</c:if>
			<c:if test="${not empty param.schKeyValue}">&amp;schKeyValue=${param.schKeyValue}</c:if>
			<c:if test="${not empty param.pageIndex}">&amp;pageIndex=${param.pageIndex}</c:if>"
		   class="btn btn-dark">
			공지사항 목록
		</a>
	</div>
</div>
