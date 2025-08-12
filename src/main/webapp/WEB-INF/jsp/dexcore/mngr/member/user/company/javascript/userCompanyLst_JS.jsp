<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var loginInit = function(_obj){
			
			swalInit.fire({
				title: "로그인 횟수를 초기화하시겠습니까?",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "초기화",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {

					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/member/user/login/number/init.do",
				        dataType : "json",
				        data : {
				        	mnId	:	mnId	,
				        	userKey	: $(_obj).parent().find("input[name=userKey]").val()
				        },
				        beforeSend : function(_xhr){
				    		_xhr.setRequestHeader(csrfHedaer, csrf);
				    	},
			            error : function(){
		            		$.unloadingUI();
			            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
			            },
			            success : function(_data){
		            		$.unloadingUI();
			            	if(_data.result == "success"){
			            		swalInit.fire("<spring:message code="validate.cmmn.success.init.default.title" />","<spring:message code="validate.cmmn.success.init.default.message" />","success").then(function(){
					            	document.location.reload();
			            		});
			            	}else{
			            		swalInit.fire("<spring:message code="validate.cmmn.error.init.default.title" />","<spring:message code="validate.cmmn.error.init.default.message" />","error")
			            	}
			            }
			        });
					
				}
			});
		
		};

		/******************************************
		**** event
		******************************************/
		$(".loginInit").on("click", function(){
			loginInit($(this));
		});

        $("#formSearch").find("button[name=resetForm]").on('click', function () {
            // $("#formSearch").find("input[name=userId]").val('')
            $("#formSearch").find("input[name=managerInfo]").val('')
            $("#formSearch").find("input[name=companyKor]").val('')
            $("#formSearch").submit();
        })
		
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			// $("input[name=userId]").mask('000-00-00000');
		};
		
		init();

	});
</script>