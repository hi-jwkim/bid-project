<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>

<script>
	$(document).ready(function(){

		
		/******************************************
		**** event
		******************************************/
		// $("button[name=approvalComplete]").on("click", function(){
        const complete = function(){
			swalInit.fire({
				title: "승인 하시겠습니까?",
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
			            url : "/member/user/company/approval/upd.do",
				        dataType : "json",
				        data : $("#frm2").serialize(),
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
			            		swalInit.fire("승인","협력업체를 승인하였습니다.","success").then(function(){
									document.location = "/member/user/company/application/lst.do?mnId="+mnId;
			            		});
			            	}else{
								$.validateError("#frm1", _data);
			            	}
			            }
			        });

				}
			});
					
		};

		$("button[name=save]").on("click", function(){

			swalInit.fire({
				title: "반려 하시겠습니까?",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "저장",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {
					// $("#frm1").find("input[name=approval]").val("04");
                    if($("#frm1").find("input[name=approval]").val() === "02"){
                        // 추천인 반려
                        $("#frm1").find("input[name=approval]").val("07");
                    }else{
                        const refUno = Number('${userSel.refUno}' || 0);
                        if(refUno > 0){
                            // 최종 반려
                            $("#frm1").find("input[name=approval]").val("08");
                        }else{
                            // 일반 반려
                            $("#frm1").find("input[name=approval]").val("04");
                        }
                    }
					$.loadingUI();
					$.ajax({
			            type : "post",
			            url : "/member/user/company/approval/upd.do",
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
			            		swalInit.fire("반려 처리","승인 요청을 반려하였습니다.","success").then(function(){
									document.location = "/member/user/company/application/lst.do?mnId="+mnId;
			            		});
			            	}else{
								$.validateError("#frm1", _data);
			            	}
			            }
			        });

				}
			});

		});

        $("button[name=approvalComplete]").on("click", function(){
            console.log($("#frm2").find("input[name=approval]").val());
            if($("#frm2").find("input[name=approval]").val() === "03") {
                complete();
            }else if($("#frm2").find("input[name=approval]").val() === "02") {
                $("#modal-refer").modal("show");
            }
        });

        $("button[name=referSave]").on("click", function(){
            complete();
        });
		
		$("button[name=approvalReject]").on("click", function(){
			$("#modal-reject").modal("show");
		});

        $("button[name=approvalHistory]").on("click", function(){
            $("#modal-deny-history").modal("show");
        });

		
	});

</script>