<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/cmmns/regex.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/jquery-cookie-master/src/jquery.cookie.js"></script>
<link rel="shortcut icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<link rel="icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var login = function(_obj){

			if($.validateTextLength("input[name=user]")){
				return false;
			}
			
			if($.validateTextLength("input[name=passwd]")){
				return false;
			}
			
			if($.trim($("input[name=staff]:checked").val()) == "Y"){
				$("input[name=userId]").val($("input[name=user]").val()+"@_@"+"Y");
			}else{
				$("input[name=userId]").val($("input[name=user]").val());
			}
			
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
                    getCsrfTokenCheck().then(function(newTokenResponse) {
                        if(newTokenResponse == "notEquals"){
                            swalInit.fire("보안 세션 만료","보안 세션이 만료되어 새로고침되었습니다. 다시 로그인 해주세요","warning").then(function(){
                                document.location.reload();
                            });
                        }else{
                            swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning").then(function(){
                                document.location.reload();
                            });
                        }
                    });
	            },
	            success : function(_data, _status, _xhr){

            		if(_data.success != undefined){
            			if(_data.success == 'success'){
                            $.removeCookie("redUrl")
            				$.cookie("user", $.trim($("input[name=user]").val()), { expires: 5 });
                            setTimeout(function(){ 
                            document.location = _data.successUrl;
                            }, 300);
            			}
            		}else{
	            		$.unloadingUI();
            			if(_data.error == 'error'){
            				$.removeCookie("user");
            				if(_data.errorMessage == "notMatchUserFailed"){
			            		swalInit.fire("로그인 실패","아이디 및 비밀번호를 정확히 입력해주세요.","warning").then(function(){
					            	document.location.reload();
			            		});
            				}else if(_data.errorMessage == "loginNumberFailed"){
			            		swalInit.fire("로그인 실패","5회 이상 로그인에 실패하여 계정이 잠겼습니다.","warning").then(function(){
					            	document.location.reload();
			            		});
            				}else{
			            		swalInit.fire("로그인 실패","아이디 및 비밀번호를 정확히 입력해주세요.","warning").then(function(){
					            	document.location.reload();
			            		});
            				}
            			}
            		}
            		
	            }
	        });

            var getCsrfTokenCheck = function (_obj) {
                return $.ajax({
                    url: '/getCsrfToken.do',
                    type: 'post',
                    data: {
                        _csrf: document.querySelector('meta[name="_csrf"]').content
                    }
                })
            }
		};


		
		
		/******************************************
		**** event
		******************************************/
		$("#login").on("click", function(){
			login($(this));	 		
		})

		$("#staff").on("click", function(){
			
			$.removeCookie("staff");
			if($("input[name=staff]").prop("checked")){
				$.cookie("staff", "Y", { expires: 5 });
			}else{
				$.cookie("staff", "N", { expires: 5 });
			}
				
			staff();
		})
		
		var staff = function(){

			if($.trim($.cookie("staff")) == "Y"){
				$("input[name=staff]").prop("checked", true);
			}else{
				$("input[name=staff]").prop("checked", false);
			}

			$("input[name=user]").val($.trim($.cookie("user")));

			if($("input[name=staff]").prop("checked")){
				$("label.loginGubun").text("아이디");
				$("input[name=user]").attr("title","아이디").attr("placeholder","아이디");
				$("input[name=user]").unmask();
			}else{
				$("label.loginGubun").text("사업자 번호");
				$("input[name=user]").attr("title","사업자 번호").attr("placeholder","사업자 번호");
				$("input[name=user]").mask('000-00-00000');
			}

		
			
			
		};

		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			staff();
		};
		
		init();
		
	});

</script>