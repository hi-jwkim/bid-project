<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles"		prefix="tiles"%>
<!doctype html>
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
	</head>
	<body>
		

		<!-- Page content -->
		<div class="page-content">
	
			<!-- Main content -->
			<div class="content-wrapper">
	
				<!-- Inner content -->
				<div class="content-inner">
	
					<!-- Content area -->
					<div class="content d-flex justify-content-center align-items-center px-2">
	
						<tiles:insertAttribute name="body" />
	
					</div>
					<!-- /content area -->
	
				</div>
				<!-- /inner content -->
	
			</div>
			<!-- /main content -->
	
		</div>
		<!-- /page content -->
		

	</body>
</html>