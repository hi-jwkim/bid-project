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
		var reg = function(_obj){
			$("#frm1")[0].reset();
			$("#frm1").find("input[name=code]").val("");
			$("#modal-manager").modal("show");
		};

		var save = function(_obj){

			
			if($("form#frm1").find("input[name=code]").val() != ""){
				if($("#frm1").find("input[name=salesGubun]:checked").val() != "Y"){
					var total = 0;
					$("#frm2").find("input[name=code]").each(function(){
						if($(this).val() != $("form#frm1").find("input[name=code]").val()){
							if($(this).parent().parent().find("input[name=salesGubun]").val() == "Y"){
								total++;
							}					
						}
					});
					
					if(total == 0){
						swalInit.fire("수정 불가","영업담당자는 최소 1명이 있어야 합니다. 수정 불가능합니다.","warning");
						return false;
					}
				}
			}
			
			if($.validateTextLength("input[name=userName]")){
				return false;
			}

			if($.validateTextLength("input[name=duty]")){
				return false;
			}

			if($.validateTextLength("input[name=task]")){
				return false;
			}

			if($.validateTextLength("input[name=tel]")){
				return false;
			}

			if($.validateTextLength("input[name=hp]")){
				return false;
			}

			if($.validateTextLength("input[name=email]")){
				return false;
			}

			if($.cmmnRegex($("input[name=email]"), globalRegexEmail, "<spring:message code="validate.cmmn.regex.email.message" />")){
				return false;
			}
			
			var server = "/mypage/company/manager/ins.do";
			// key 값이 있냐에 따라 ins, upd 처리
			if($("form#frm1").find("input[name=code]").val() != ""){
				server = "/mypage/company/manager/upd.do";
			}

			swalInit.fire({
				title: "<spring:message code="validate.cmmn.confirm.save.default.title" />",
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
			            url : server,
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
					            	document.location.reload();
			            		});
			            	}else{
								$.validateError("#frm1", _data, "#modal-manager");
			            	}
			            }
			        });

				}else{
					$("#modal-manager").modal("show");
				}
			});

		};
		
		
		var edit = function(_obj){
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/mypage/company/manager/sel.do",
		        dataType : "json",
		        data : {
		        	mnId	:	mnId,
		        	code	:	$(_obj).parent().find("input[name=code]").val()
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
	            	$("#frm1").find("input[name=code]").val(_data.code);
	            	$("#frm1").find("input[name=userName]").val(_data.userName);
	            	$("#frm1").find("input[name=duty]").val(_data.duty);
	            	$("#frm1").find("input[name=task]").val(_data.task);
	            	$("#frm1").find("input[name=tel]").val(_data.tel);
	            	$("#frm1").find("input[name=hp]").val(_data.hp);
	            	$("#frm1").find("input[name=email]").val(_data.email);
	            	$("#frm1").find("textarea[name=note]").val(_data.note);
	            	if(_data.salesGubun == "Y"){
	            		$("#frm1").find("input[name=salesGubun]").prop("checked", true);
	            	}
	            	$("#modal-manager").modal("show");
	            }
	        });
		};

		var del = function(_obj){
			
			if($(_obj).parent().parent().find("input[name=salesGubun]").val() == "Y"){
				if($("#frm2").find("input[name=salesGubun][value='Y']").length == 1){
					swalInit.fire("삭제 불가","영업담당자는 최소 1명이 있어야 합니다. 삭제가 불가능합니다.","warning");
					return false;
				}
			}
			
			swalInit.fire({
				title: "담당자를 삭제 하시겠습니까?",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "삭제",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {

					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/mypage/company/manager/del.do",
				        data : {
				        	mnId	:	mnId,
				        	code	:	$(_obj).parent().find("input[name=code]").val()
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
			            		swalInit.fire("삭제완료","정상적으로 삭제했습니다.","success").then(function(){
					            	document.location.reload();
			            		});
			            	}else{
				            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
			            	}
			            }
			        });

				}
			});
		};
		
		/******************************************
		**** event
		******************************************/
		$("button[name=reg]").on("click", function(){
			reg($(this));
		});

		$("button[name=edit]").on("click", function(){
			edit($(this));
		});
		
		$("button[name=save]").on("click", function(){
			save($(this));
		});
		
		$("button[name=del]").on("click", function(){
			del($(this));
		});
		
	});

</script>