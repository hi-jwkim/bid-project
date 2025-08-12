<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="/js/cmmns/regex.js"></script>
<script>

	$(document).ready(function(){
		setTimeout(function(){

			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/sign/login.do",
		        dataType : "json",
		        data : $("#frm").serialize(),
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
		        error : function(_err){
            		$.unloadingUI();
	            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
	            },
	            success : function(_data){
            		
            		if(_data.success!=undefined){
            			if(_data.success == 'success'){
            				setTimeout(function(){ 
                				document.location = _data.successUrl;
            				}, 300);
            			}
            		}else{
	            		$.unloadingUI();
            			if(_data.error == 'error'){
            				if(_data.errorMessage == "notMatchSsoFailed"){
			            		swalInit.fire("로그인 실패","SSO 연결 실패 - 매치되는 정보가 없습니다.","warning").then(function(){
					            	document.location = "/sign/loginForm.do";
			            		});
            				}else{
			            		swalInit.fire("로그인 실패","SSO 연결 실패","warning").then(function(){
			            			document.location = "/sign/loginForm.do";
			            		});
            				}
            			}
            		}
            		
	            }
	        });
			
		}, 500);
	});

</script>