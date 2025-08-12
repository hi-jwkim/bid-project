<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="guestYn" value="N" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'GUEST'}">
			<c:set var="guestYn" value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<!-- Core CSS files -->
<link href="/css/fonts/inter/inter.css" rel="stylesheet" type="text/css">
<link href="/css/icons/phosphor/styles.min.css" rel="stylesheet" type="text/css">
<link href="/css/icons/icomoon/styles.min.css" rel="stylesheet" type="text/css">
<link href="/css/all.min.css" id="stylesheet" rel="stylesheet" type="text/css">
<link rel="stylesheet" href="/css/common.css" type="text/css">
<!-- / core CSS files -->

<!-- Customs CSS files -->
<link href="/css/cmmn.css" id="stylesheet" rel="stylesheet" type="text/css">
<!-- / Customs CSS files -->

<!-- Core JS files -->
<script src="/js/bootstrap.bundle.min.js"></script>
<script src="/js/jquery-3.6.1.min.js"></script>
<script src="/js/plugin/forms/bootstrap-maxlength/bootstrap-maxlength.min.js"></script>
<script src="/js/plugin/sweetalert/sweet_alert.min.js"></script>
<!-- / core JS files -->

<!-- Customs JS files -->
<script src="/js/cmmns/cmmn.js"></script>
<script src="/js/app.js"></script>
<!-- / Customs JS files -->

<%-- Favicon --%>
<link rel="shortcut icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<link rel="icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<%-- Favicon --%>


<script>

	$(document).ready(function(){
		/******************************************
		**** function
		******************************************/
		var projectSearch = function(_obj){
			$("#frmProjectSearch").find("#tableInfo").load("/popup/project/lst.do", $("#frmProjectSearch").serialize());
		};

		
		var notificationCheck = function(){

			$.ajax({
	            type : "post",
	            url : "/notification/lst.do",
		        dataType : "json",
		        data : {
		        	mnId	:	"5030ace0-c25d-49b6-a936-97e125537ec2"
		        },
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
	            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
	            },
	            success : function(_data){

	            	if(_data.result == "success"){

		            	if(_data.data.notificationCnt > 0){
			            	$("ul li.nav-item").find(".notification-count").text(_data.data.notificationCnt);
		            	}else{
		            		$("ul li.nav-item").find(".notification-count").text("");
		            	}
	            	
	            	}
	            	

	            }
	        });
			
		};

		/******************************************
		**** event
		******************************************/
		$(document).on("click", ".pagination .ajax-link", function(){
			if($("#modal-main-project").css("display") == "block"){
				$("#frmProjectSearch input[name=pageIndex]").val($(this).attr("data-page"));
				projectSearch($(this));
			}
		});
		
		$("#frmProjectSearch button[name=search]").on("click", function(){
			$("#frmProjectSearch input[name=pageIndex]").val("1");
			projectSearch($(this));
		});

		$('#my-project-filter').on('change', function (e) {
			$("#frmProjectSearch input[name=pageIndex]").val("1");
			$('input[name=myProjectFilter]').val(e.target.checked ? "my" : 'all');
			projectSearch($(this));
		})
		
		$("#frmProjectSearch input[name=schKeyValue]").on("keypress", function(e){
			if(e.keyCode == 13){
				$("#frmProjectSearch input[name=pageIndex]").val("1");
				projectSearch($(this));
			}
		});

		$("button[name=mainProjectSearch]").on("click", function(){
			$("#frmProjectSearch")[0].reset();
			$("#frmProjectSearch input[name=pageIndex]").val("1");
			$('#my-project-filter').prop('checked', false)
			projectSearch($(this));
			$("#modal-main-project").modal("show");
		});
		
		$("button[name=mainProjectClose]").on("click", function(){
			$("#modal-main-project").modal("hide");
		});


		$(document).on("click", "#frmProjectSearch #tableInfo #global-job-row", function() {
			var obj = $(this);

			$("#mainProjectFrm").find("input[name=mainProjectJno]").val($(obj).find("input[name=jno]").val());
			$("#mainProjectFrm").find("input[name=mainProjectNm]").val($(obj).find(".jobName").text());

			if(!obj.find("input[name=jno]").val()) {
				$("#mainProjectFrm").find("input[name=mainProjectCancel]").val("Y");
			}

			$.ajax({
	            type : "post",
	            url : "/main/project/setting.do",
		        dataType : "json",
		        data : $("#mainProjectFrm").serialize(),
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
	            },
	            success : function(_data){
	            	if(_data.result == "success"){
	            		document.location.reload();
	            	}
	            }
	        });
			
		});
		
		<c:if test="${guestYn ne 'Y'}">
			setTimeout(function () {
				notificationCheck();
			}, 500);
		</c:if>

		$(".notification-bell").find("a").on("click", function(){
			document.location = $(this).attr("href");
		});

		$(".main-project-cancel").on('click', function () {
			$("#mainProjectFrm").find("input[name=mainProjectJno]").val("");
			$("#mainProjectFrm").find("input[name=mainProjectNm]").val("");

			$("#mainProjectFrm").find("input[name=mainProjectCancel]").val("Y");
			$.ajax({
				type : "post",
				url : "/main/project/setting.do",
				dataType : "json",
				data : $("#mainProjectFrm").serialize(),
				beforeSend : function(_xhr){
					_xhr.setRequestHeader(csrfHedaer, csrf);
				},
				error : function(){
				},
				success : function(_data){
					if(_data.result == "success"){
						document.location.reload();
					}
				}
			});
		})

		$(function () {
			$('[data-bs-toggle="tooltip"]').tooltip()
		})
		
	});

</script>

