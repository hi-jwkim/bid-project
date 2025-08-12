<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var reg = function(_obj){
 			$("#frm1")[0].reset();
			$("#modal-group").modal("show");
			focusIn("#frm1 input[name=grpCd]");
		};

		var grpCheck = function(_obj){

 			$("#modal-group").modal("hide");

			if($.validateTextLength("#frm1 input[name=grpCd]", "#modal-group")){
				return false;
			}

    		$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/cmmn/code/group/cd/check.do",
		        dataType : "json",
		        data : {
		        	mnId	: mnId,
		        	tblCd	: $("#frm1").find("select[name=tblCd]").val(),
		        	grpCd	: $("#frm1").find("input[name=grpCd]").val()
		        },
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
	        		$.unloadingUI();
	            	swalInit.fire("오류 발생","서버 요청 도중 오류가 발생했습니다!!!","error");
	            },
	            success : function(_data){
	            	
	        		$.unloadingUI();
					if(_data.result == "success"){
					
		            	if(_data.data.codeGroupCnt > 0){
		            		swalInit.fire("그룹 중복","그룹은 사용이 불가능합니다.","warning").then(function(result){
		        				if(result.value){
		                 			$("#modal-group").modal("show");
			            			$("input[name=grpCheck]").val(false);
			            			focusIn("#frm1 input[name=grpCd]");
		        				}
		            		});
		            	}else{
		            		swalInit.fire("그룹 사용 가능","그룹은 사용이 가능합니다.","success").then(function(result){
		        				if(result.value){
		                 			$("#modal-group").modal("show");
		    	            		$("input[name=grpCheck]").val(true);
		    	            		focusIn("#frm1 input[name=grpNm]");
		        				}
		        			});
		            	}
					
					}else{

						validateError("#frm1", _data, "#modal-group");

					}
	        		
	            }
	        });
			
		};
		
		var ins = function(_obj){

			if($.validateTextLength("#frm1 input[name=grpCd]", "#modal-group")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=grpNm]", "#modal-group")){
				return false;
			}

			$("#modal-group").modal("hide");
			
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
			            url : "/cmmn/code/group/ins.do",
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
			            		swalInit.fire("<spring:message code="validate.cmmn.success.ins.default.title" />","<spring:message code="validate.cmmn.success.ins.default.message" />","success").then(function(){
				            		document.location.reload();
			            		});
			            	}else{

			            		/**
			            		* 입력값 validate 오류 발생할 경우
			            		**/
			            		var form = "#frm1";
			            		var modal = "#modal-group";
			            		var errors = ["grpCd:input","grpNm:input"];
			            		$.validateForm(form, _data, errors, modal);
			            		
			            	}
			            }
			        });
				}else{
					$("#modal-group").modal("show");
				}
			});

		};
		
		/******************************************
		**** event
		******************************************/
		$("button[name=reg]").on("click", function(){
			reg($(this));
		});

		$("button[name=ins]").on("click", function(){
			ins($(this));
		});

		$("button[name=btnGrpCheck]").on("click", function(){
			grpCheck($(this));
		});
		
		$("input[name=grpCd]").on("keyup", function(){
			$("input[name=grpCheck]").val(false);
		});
		
        $("input[name=grpCd],input[name=code]").on("keyup", function(){
			$.toUpLoCase($(this), "upper");
		});

        $("#formSearch").find("button[name=resetForm]").on('click', function () {
            $("#formSearch").find("input[name=grpCd]").val('')
            $("#formSearch").find("input[name=grpNm]").val('')
            $("#formSearch").find("input[name=code]").val('')
            $("#formSearch").find("input[name=codeNm]").val('')
            $("#formSearch").submit();
        })
		
	});

</script>