<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"				prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 		prefix="fn" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles"				prefix="tiles"%>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<%@ taglib uri="/WEB-INF/tlds/MenuTaglib.tld"					prefix="menu" %>
<sec:authentication var="user" property="principal" />

<c:set var="guestYn" value="N" />
<c:set var="userYn" value="N" />
<c:set var="adminYn" value="N" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'GUEST'}">
			<c:set var="guestYn" value="Y" />
		</c:if>
		<c:if test="${item eq 'USER'}">
			<c:set var="userYn" value="Y" />
		</c:if>
		<c:if test="${item eq 'ADMIN' or item eq 'SUPERADMIN'}">
			<c:set var="adminYn" value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<!DOCTYPE html>
<html lang="ko">
	<head>
		<meta charset="utf-8">
		<meta http-equiv="X-UA-Compatible" content="IE=Edge">
		<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
		<meta id="_csrf" name="_csrf" content="${_csrf.token}" />
		<meta id="_csrf_header" name="_csrf_header" content="${_csrf.headerName}" />
		<title>전자입찰시스템 - ㈜하이테크엔지니어링</title>
		<tiles:insertAttribute name="header" />
		<script type="text/javascript">
			var mnId = "${param.mnId}";		
			var csrf = $("meta[name='_csrf']").attr("content");
			var csrfHedaer = $("meta[name='_csrf_header']").attr("content");
		</script>
		<tiles:insertAttribute name="javascript" />
		<style>
			body {
				max-width: 2240px;
			}
		</style>
	</head>
	<body>
	
		<!-- Page content -->
		<div class="page-content">
	
			<!-- Main sidebar -->
			<div class="sidebar sidebar-dark sidebar-main sidebar-expand-lg">
	
				<!-- Sidebar header -->
				<div class="sidebar-section bg-black bg-opacity-10 border-bottom border-bottom-white border-opacity-10">
					<div class="sidebar-logo d-flex justify-content-center align-items-center">
						<a class="d-inline-flex align-items-center py-1" href="/">
							<img src="/images/htenc/htenc_logo_white.png" alt="logo" style="width:10rem;" title="전자입찰시스템"  />
						</a>
						<div class="sidebar-resize-hide ms-auto">
							<button type="button" class="btn btn-flat-white btn-icon rounded-pill border-transparent sidebar-mobile-main-toggle d-lg-none">
								<i class="ph-x"></i>
							</button>
						</div>
					</div>
				</div>
				<!-- /sidebar header -->
	
	
				<!-- Sidebar content -->
				<div class="sidebar-content">
	
	
	
					<!-- Main navigation -->
					<div class="sidebar-section">
						<ul class="nav nav-sidebar" data-nav-type="accordion">

							<!-- Main -->
							<li class="nav-item-header">
								<div class="text-uppercase fs-sm lh-sm opacity-50 sidebar-resize-hide">Menu</div>
								<i class="ph-dots-three sidebar-resize-show"></i>
							</li>


							<c:if test="${not empty menuCmmnLst}">
								<c:forEach items="${menuCmmnLst}" var="item" varStatus="status">
									<c:if test="${item.lvl eq 1}">
										<c:choose>
											<c:when test="${item.separatorYn eq 'Y'}">
												<li class="nav-item-divider"></li>
											</c:when>
											<c:otherwise>

												<c:choose>
													<c:when test="${item.isLeaf eq 0}">


														<c:set var="itemActive" value="" />
														<c:forEach items="${menuCmmnDepthLst}" var="itemList" varStatus="status2">
															<c:if test="${itemList.menuId eq item.menuId}">
																<c:set var="itemActive" value="nav-item-open" />
															</c:if>
														</c:forEach>

														<li class="nav-item nav-item-submenu ${itemActive}">
															${menu:menuSub(menuCmmnLst, menuCmmnDepthLst, item, param.mnId)}
														</li>

													</c:when>
													<c:otherwise>

														<li class="nav-item">

															<c:set var="itemIcon" value="" />
															<c:if test="${not empty item.icon}">
																<c:set var="itemIcon"><i class="${item.icon}"></i></c:set>
															</c:if>
															<c:choose>
																<c:when test="${empty item.url}">
																	<a href="#" class="nav-link">${itemIcon}<span>${item.menuNm}</span></a>
																</c:when>
																<c:otherwise>
																	<a href="${item.url}?mnId=${item.menuId}<c:if test="${not empty item.param}">&amp;${item.param}</c:if>" class="nav-link <c:if test="${item.menuId eq param.mnId}">active</c:if>">${itemIcon}<span>${item.menuNm}</span></a>
																</c:otherwise>
															</c:choose>

														</li>

													</c:otherwise>
												</c:choose>

											</c:otherwise>
										</c:choose>
									</c:if>
								</c:forEach>
							</c:if>
						</ul>
					</div>

					<div class="col-12" style="position: absolute; bottom: 2rem;">
						<i class="icon-info22 fs-base ms-2 mb-1">
							<span class="ms-1 fs-base">구매 절차 문의</span>
						</i>
						<ul>
							<li>이창우 / 061-690-1515 / <br /> <a href="mailto:cwlee@htenc.co.kr">cwlee@htenc.co.kr</a></li>
							<li>김홍윤 / 061-690-1018 / <br /> <a href="mailto:hykim2@htenc.co.kr">hykim2@htenc.co.kr</a></li>
						</ul>

						<div class="d-flex justify-content-center">
							<a class="mt-2 btn btn-light fs-6 fw-bold col-9"
							   href="/bid/pdf/view.do?mnId=d100464f-8ac6-4b17-b6cf-adc0da6bfbd9"
							   onclick="window.open(this.href, '_blank', 'width=750, height=950'); return false;">
								<i class="icon-book me-1"></i>
								전자입찰시스템 매뉴얼
							</a>
						</div>
					</div>
					<!-- /main navigation -->
	
				</div>
				<!-- /sidebar content -->
	
	
			</div>
			<!-- /main sidebar -->
	
	
			<!-- Main content -->
			<div class="content-wrapper">
	
				<!-- Main navbar -->
				<div class="navbar navbar-expand-lg navbar-static border-bottom px-0">
					<div class="container-fluid px-0">
						<!--	모바일 메뉴 버튼		-->
						<div class="d-flex d-lg-none me-2">
							<button type="button" class="navbar-toggler sidebar-mobile-main-toggle rounded-pill">
								<i class="ph-list"></i>
							</button>
						</div>
						<!--	뭔가 여기에 있어야 할 듯	-->
						&nbsp;
						<ul class="nav flex-row">
							<c:if test="${guestYn ne 'Y' && userYn ne 'Y'}">
								<li class="nav-item notification-bell ms-lg-2">
									<%-- data-bs-target="#notifications"--%>
									<a href="/notification/lst.do?mnId=5030ace0-c25d-49b6-a936-97e125537ec2" class="navbar-nav-link navbar-nav-link-icon rounded-pill" data-bs-toggle="offcanvas">
										<i class="ph-bell"></i>
										<span class="badge notification-count bg-yellow text-black position-absolute top-0 end-0 translate-middle-top zindex-1 rounded-pill mt-1 me-1"></span>
									</a>
								</li>
							</c:if>
							<li class="nav-item nav-item-dropdown-lg dropdown">
								<a href="#" class="navbar-nav-link navbar-nav-link-icon rounded-pill" data-bs-toggle="dropdown" aria-expanded="false">
									<strong>${user.getUserInfoVO().usernm}</strong><i class="ph-squares-four ms-1"></i>
								</a>
								<div class="dropdown-menu dropdown-menu-end" data-bs-popper="static">
									<a href="/sign/logout.do" class="dropdown-item"><i class="ph-sign-out me-2"></i> 로그아웃</a>
								</div>
							</li>
						</ul>
	
					</div>
				</div>
				<!-- /main navbar -->
	
				<div class="navbar navbar-expand-lg border-bottom bg-light py-md-1">
					<div class="container-fluid px-0 d-flex justify-content-between align-items-center" style="flex-wrap: nowrap">
	
						<div class="breadcrumb col-md-6">
							<a href="/" class="breadcrumb-item"><i class="ph-house me-2"></i> Home</a>
							<c:if test="${fn:length(menuCmmnDepthLst) ne 0}">
								<c:if test="${not empty menuCmmnDepthLst}">
									<c:forEach items="${menuCmmnDepthLst}" var="item" varStatus="status">
										<c:choose>
											<c:when test="${fn:length(menuCmmnDepthLst) eq status.count}"><span class="breadcrumb-item active"><span class="font-weight-bold text-danger">${item.menuNm}</span></span></c:when>
											<c:otherwise><span class="breadcrumb-item">${item.menuNm}</span></c:otherwise>
										</c:choose>
									</c:forEach>
								</c:if>
							</c:if>
						</div>
						<div class="col-md-6">


<%--						<div class="container ms-0 d-md-block d-none">--%>
							<div class="container ms-0">
								<c:if test="${guestYn ne 'Y'}">
									<%
										String mainProjectJno = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectJno")));
										String mainProjectNm = StringUtils.defaultString(String.valueOf(session.getAttribute("mainProjectNm")));
									%>
									<c:set var="mainProjectJno" value="${mainProjectJno}" />
									<c:set var="mainProjectNm" value="${mainProjectNm}" />
									<c:if test="${empty mainProjectJno }">
										<c:set var="mainProjectJno"></c:set>
									</c:if>
									<c:if test="${empty mainProjectNm }">
										<c:set var="mainProjectNm"></c:set>
									</c:if>

									<form name="mainProjectFrm" id="mainProjectFrm">
										<div class="row">
											<div class="col-md-12 col-12 pe-0 ms-0">
												<div class="input-group">
													<input type="hidden" name="mnId" value="${param.mnId}" />
													<input type="hidden" name="mainProjectCancel" />
													<input type="hidden" name="mainProjectJno" value="${mainProjectJno}" />
													<input type="text" name="mainProjectNm" value="${mainProjectNm}" class="form-control bg-light" placeholder="전체 프로젝트" readonly="readonly" style="border-bottom-left-radius: 4px; border-top-left-radius: 4px;"/>
													<c:if test="${not empty mainProjectJno}">
														<button type="button" class="d-md-block d-none input-group-text bg-dark text-white me-1 position-absolute main-project-cancel" style="border-bottom-right-radius: 4px; border-top-right-radius: 4px; right: 113px;">
															<span>X</span>
														</button>
														<button type="button" class="d-md-none d-block input-group-text bg-dark text-white me-1 position-absolute main-project-cancel" style="border-bottom-right-radius: 4px; border-top-right-radius: 4px; right: 37px;">
															<span>X</span>
														</button>
													</c:if>
													<button type="button" name="mainProjectSearch" class="input-group-text bg-dark text-white" >
														<span class="d-md-block d-none">프로젝트 찾기</span>
														<i class="icon-search4 fs-sm d-md-none d-block"></i>
													</button>
												</div>
											</div>
										</div>
									</form>
								</c:if>
							</div>
						
						</div>
					</div>
				</div>
	
	
				<!-- Inner content -->
				<div class="content-inner bg-white">
	
					<!-- Page header -->
					<div class="mx-2 mt-2 mb-2">
						<h6 class="mb-0"><tiles:insertAttribute name="title" /></h6>
					</div>
					<!-- /page header -->
	
					<!-- Content area -->
					<div class="content px-2 pt-0 pb-5">
						<tiles:insertAttribute name="body" />
					</div>
					<!-- /content area -->
	
					<!-- Footer -->
					<div class="navbar navbar-sm navbar-footer border-top bg-light py-1">
						<div class="container-fluid">
							<span><small>Copyright 2024 Hi-Tech Engineering Co., Ltd All Rights Reserved</small></span>
							<span><small>전자입찰시스템 사용문의 : 061-690-1530 / <a href="mailto:jwkim2412@htenc.co.kr">jwkim2412@htenc.co.kr</a></small></span>
						</div>
					</div>
					<!-- /footer -->
	
				</div>
				<!-- /inner content -->
	
			</div>
			<!-- /main content -->
	
		</div>
		<!-- /page content -->
	
	
		<!-- Notifications -->
		<div class="offcanvas offcanvas-end" tabindex="-1" id="notifications">
			<div class="offcanvas-header py-0">
				<h5 class="offcanvas-title py-3">알림</h5>
				<button type="button" class="btn btn-light btn-icon border-transparent rounded-pill" data-bs-dismiss="offcanvas">
					<i class="ph-x"></i>
				</button>
			</div>
	
			<div class="offcanvas-body p-0">
				<div class="bg-light fw-medium d-flex justify-content-between align-items-center py-2 px-3">
					<div>읽지 않은 알림</div>
					<i class="icon-unlink fw-bolder fs-sm">
						<span class="ps-1 fs-base">
							<a href="/notification/lst.do?mnId=5030ace0-c25d-49b6-a936-97e125537ec2" class="text-dark">바로가기</a>
						</span>
					</i>					
				</div>
				<div class="p-3 notifications">

				</div>
			</div>
		</div>
		<!-- /notifications -->

		<div id="modal-main-project" class="modal fade" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1">
			<div class="modal-dialog modal-full" style="max-width: 1400px;">
				<div class="modal-content">
		
					<form id="frmProjectSearch" name="frmProjectSearch">
						<input type="hidden" name="mnId" value="${param.mnId}" />
						<input type="hidden" name="type" value="main" />
		
						<div class="modal-header bg-body d-flex justify-content-between align-items-center px-2 py-2">
							<span class="mb-0 fw-bolder fs-lg">프로젝트</span>
							<button type="button" class="btn-close pe-2" data-bs-dismiss="modal"></button>
						</div>
						<div class="modal-body p-2">
							<div class="row">
								<div class="col-md-2 col-4 ps-md-2 ps-2 pe-md-1 pe-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색</label>
									<select name="schKeyWord" class="form-select">
										<option value="jobName" <c:if test="${param.schKeyWord eq 'jobName'}">selected</c:if>>프로젝트 명</option>
										<option value="jobNo" <c:if test="${param.schKeyWord eq 'jobNo'}">selected</c:if>>프로젝트 번호</option>
										<option value="orderCompName" <c:if test="${param.schKeyWord eq 'orderCompName'}">selected</c:if>>발주처</option>
										<option value="jobPmName" <c:if test="${param.schKeyWord eq 'jobPmName'}">selected</c:if>>PM</option>
									</select>
								</div>
								<div class="col-md-6 col-8 ps-md-0 ps-0 pe-md-1 pb-md-2 pb-2">
									<label class="form-label fw-bold mb-0">검색어</label>
									<input type="text" name="schKeyValue" value="${param.schKeyValue}" min="2" maxlength="10" class="form-control" autocomplete="off" title="검색어" placeholder="검색어" />
								</div>
								<div class="col-md-1 col-12 ps-md-0 pb-md-2 pb-2">
									<div>
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<button type="button" name="search" class="btn btn-dark col-12">검색</button>
									</div>
								</div>
								<c:if test="${adminYn eq 'Y'}">
									<div class="col-md-2 col-12 ps-md-0 pb-md-2 pb-2">
										<label class="d-none d-md-block mt-0">&nbsp;</label>
										<div class="pt-md-2">
											<input id="my-project-filter" name="myProjectFilter" type="checkbox"/>
											<label for="my-project-filter" class="ms-1">참여한 프로젝트만 보기</label>
										</div>
									</div>
								</c:if>
							</div>
		
							<div id="tableInfo" class="row" />
						</div>
						<div class="modal-footer bg-white d-flex justify-content-center align-items-center p-1">
							<button type="button" name="mainProjectClose" class="btn btn-dark hte-button-100">닫기</button>
						</div>
					</form>
				</div>
			</div>
		</div>	
	</body>
</html>