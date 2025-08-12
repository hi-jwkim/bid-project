<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/regex.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>

	$(document).ready(function(){
		/******************************************
		**** function
		******************************************/
		var upd = function(_obj){

			if($.validateTextLength("input[name=passwd]")){
				return false;
			}

			if($.validateTextLength("input[name=passwdRe]")){
				return false;
			}

			if($.cmmnRegex($("input[name=passwd]"), globalRegexPasswd, "<spring:message code="validate.member.register.message.passwd" />")){
				return false;
			}

			if($.validateTextCompare("input[name=passwd]", "input[name=passwdRe]")){
				return false;
			}

			swalInit.fire({
				title: "<spring:message code="validate.member.confirm.title.passwd" />",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "저장",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {
					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/mypage/company/passwd/upd.do",
				        dataType : "json",
				        data : $("#frm1").serialize(),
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
			            		swalInit.fire("<spring:message code="validate.cmmn.success.save.default.title" />","<spring:message code="validate.cmmn.success.save.default.message" />","success").then(function(){
			            			document.location = "/mypage/company/info.do?mnId="+mnId
			            		});
			            	}else{
			            		swalInit.fire("<spring:message code="validate.cmmn.error.save.default.title" />","<spring:message code="validate.cmmn.error.save.default.message" />","error");
			            	}
			            }
			        });

				}
			});
		};

		/******************************************
		**** event
		******************************************/
		$("button[name=upd]").on("click", function(){
			upd($(this));
		});

	});
</script>