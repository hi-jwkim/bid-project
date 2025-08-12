<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/touch-table-row-sorter/RowSorter.js"></script>
<script src="/js/cmmns/validate.js"></script>
<link rel="stylesheet" href="/css/common.css" type="text/css">
<script>

$(document).ready(function(){

	/******************************************
	**** function
	******************************************/
	var codeCheck = function(_obj){

		if($.validateTextLength("input[name=code]")){
			return false;
		}

		$("#modal-code").modal("hide");

		$.loadingUI();			

		$.ajax({
            type : "post",
            url : "/cmmn/code/check.do",
	        dataType : "json",
	        data : {
	        	mnId	:	mnId	,
	        	tblCd	:	$("#frm1").find("input[name=tblCd]").val()	,
	        	grpCd	:	$("#frm1").find("input[name=grpCd]").val()	,
	        	code 	:	$("input[name=code]").val()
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
            	if(_data.data.codeCnt > 0){
            		swalInit.fire("코드 중복","해당 코드는 사용이 불가능합니다.","error").then(function(){
	            		$("input[name=codeCheck]").val(false);
	            		focusIn($("input[name=code]"));
	            		$("#modal-code").modal("show");
            		});
            	}else{
            		swalInit.fire("코드 사용 가능","해당 코드는 사용이 가능합니다.","info").then(function(){
	            		$("input[name=codeCheck]").val(true);
	            		focusIn($("input[name=codeNm]"));
	            		$("#modal-code").modal("show");
            		});
            	}
            }
        });
		
	};
	
	
	var groupUpdSel = function(_obj){
		
		$.loadingUI();			
		$.ajax({
            type : "post",
            url : "/cmmn/code/group/sel.do",
	        dataType : "json",
	        data : {
	        	mnId	: mnId	,
	        	tblCd	: $("#frm1").find("input[name=tblCd]").val(),
	        	grpCd	: $("#frm1").find("input[name=grpCd]").val()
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
				$("#frm2").find("input[name=tblCd]").val(_data.tblCd);
				$("#frm2").find("input[name=grpCd]").val(_data.grpCd);
				$("#frm2").find("input[name=grpNm]").val(_data.grpNm);
				$("#frm2").find("textarea[name=memo]").val(_data.memo);
				$("#modal-group").modal("show");
				focusIn("#frm2 input[name=grpNm]");
            }
        });
	};


	var groupUpd = function(_obj){

		if($.validateTextLength("#frm2 input[name=grpCd]", "#modal-group")){
			return false;
		}

		if($.validateTextLength("#frm2 input[name=grpNm]", "#modal-group")){
			return false;
		}

		$("#modal-group").modal("hide");

		swalInit.fire({
			title: "입력하신 정보로 수정을 하시겠습니까?",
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
		            url : "/cmmn/code/group/upd.do",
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
		            		swalInit.fire("<spring:message code="validate.cmmn.success.upd.default.title" />","<spring:message code="validate.cmmn.success.upd.default.message" />","success").then(function(){
			            		document.location.reload();
		            		});
		            	}else{
		            		swalInit.fire("저장실패!","저장 실패했습니다","error")
		            	}
		            }
		        });
			}else{
				$("#modal-group").modal("show");
			}
		});

	};
	
	var groupDel = function(_obj){

		swalInit.fire({
			title: "그룹을 삭제 하시겠습니까?",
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
		            url : "/cmmn/code/group/del.do",
			        data : {
			        	mnId	: mnId	,
			        	grpCd	:	$("#frm1").find("input[name=grpCd]").val()			        	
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
				            	document.location = "/cmmn/code/group/lst.do?mnId="+mnId;
		            		});
		            	}else{
		            		swalInit.fire("삭제실패!","삭제 실패했습니다","error")
		            	}
		            }
		        });

			}
		});
	};

	var codeReg = function(_obj){
		var frm = "#frm3";
    	$(frm).find("input[name=code]").attr("readonly",false).removeClass("border-secondary").removeClass("bg-light").val("");
    	$(frm).find("input[name=codeNm]").val(""); 
    	$(frm).find("input[name=useYn]:eq(0)").attr("checked","checked");
    	$(frm).find("textarea[name=memo]").val("");
    	$(frm).find("button[name=btnCodeCheck]").attr("disabled",false).removeClass("bg-opacity-50").removeClass("border-secondary");;
    	$("div#modal-code .modal-header").find(".modal-title").html("코드 등록");
		$("div#modal-code").modal("show");
		focusIn("#frm3 input[name=code]");
	};
	
	var codeUpdSel = function(_obj){
		$.loadingUI();			
		$.ajax({
            type : "post",
            url : "/cmmn/code/sel.do",
	        dataType : "json",
	        data : {
	        	mnId	:	mnId	,
	        	grpCd	:	$("#frm1").find("input[name=grpCd]").val()	,
	        	code	:	$(_obj).parent().parent().find("input[name=arrCode]").val()	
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
            	var frm = "#frm3";
           		$(frm).find("select[name=useYn]").val(_data.useYn);
            	$(frm).find("input[name=code]").attr("readonly", true).addClass("bg-light").val(_data.code);
            	$(frm).find("input[name=codeNm]").val(_data.codeNm);
            	$(frm).find("textarea[name=memo]").val(_data.memo);
            	$(frm).find("button[name=btnCodeCheck]").attr("disabled",true).addClass("bg-opacity-50").addClass("border-secondary");
        		$("#modal-code .modal-header").find(".modal-title").html("코드 편집");
        		$("#modal-code").modal("show");
        		focusIn("#frm3 input[name=codeNm]");
            }
        });
	};
	
	var codeSave = function(_obj){
		
		if($.validateTextLength("#frm3 input[name=code]", "#modal-code")){
			return false;
		}

		if(!$("#frm3").find("input[name=code]").attr("readonly")){
			if(!eval($.trim($("#frm3 input[name=codeCheck]").val()))){
				$("#modal-code").modal("hide");
				swalInit.fire("코드 중복확인","코드 중복 확인해주세요","error").then(function(result){
					if(result.value){
						$("#modal-code").modal("show");
					}
					focusIn("#frm3 input[name=code]");
				});
				return false;
			}
		}
		
		if($.validateTextLength("#frm3 input[name=codeNm]", "#modal-code")){
			return false;
		}
	
		$("#modal-code").modal("hide");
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
				var url = "/cmmn/code/ins.do";
				if($("#frm3").find("input[name=code]").attr("readonly")){
					url = "/cmmn/code/upd.do";
				}
				
				$.ajax({
		            type : "post",
		            url : url,
			        dataType : "json",
			        data : $("#frm3").serialize(),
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
		            		swalInit.fire("<spring:message code="validate.cmmn.error.save.default.title" />","<spring:message code="validate.cmmn.error.save.default.message" />","error")
		            	}
		            }
		        });
			}else{
				$("#modal-code").modal("show");
			}
		});

	};
	
	var codeDel = function(_obj){
		
		swalInit.fire({
			title: "선택하신 코드를 삭제 하시겠습니까?",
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
		            url : "/cmmn/code/del.do",
			        data : {
			        	mnId	:	mnId	,
			        	tblCd	:	$("#frm1").find("input[name=tblCd]").val()	,
			        	grpCd	:	$("#frm1").find("input[name=grpCd]").val()	,
			        	code	:	$(_obj).parent().parent().find("input[name=arrCode]").val()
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
		            		swalInit.fire("삭제실패!","삭제 실패했습니다","error")
		            	}
		            }
		        });

			}
		});

	};
	
	var updOrders = function(_obj){
		
		$.loadingUI();			
		$("#table-code").find("tbody tr").each(function(index){ 
			$(this).find("input[name=arrOrders]").val(index+1);
			$(this).find("span").text(index+1);
		});			

		$.ajax({
            type : "post",
            url : "/cmmn/code/orders/upd.do",
	        data : $("#frm4").serialize(),
	        beforeSend : function(_xhr){
	    		_xhr.setRequestHeader(csrfHedaer, csrf);
	    	},
	        error : function(){
        		$.unloadingUI();
            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
            },
            success : function(_data){
            	if(_data.result == "failed"){
            		swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error")
            	}else{
            		$.unloadingUI();
            	}
            }
        });

	};

	var ordersEdit = function(_obj){
		if($("#table-code tbody tr td").hasClass("no-code")){
			swalInit.fire("순서 변경 불가","등록되어 있는 코드가 없습니다","warning");
		}else{
			if($("#table-code tbody tr").length <= 1){
				swalInit.fire("순서 변경 불가","코드가 2개 이상일 경우에만 순서 변경이 가능합니다","warning");
			}else{
				if($("#table-code").find(".orders").hasClass("display-none")){
					$(_obj).text("순서 편집 완료");
					$("#table-code").find(".orders").removeClass("display-none");
				}else{
					$(_obj).text("순서 편집");
					$("#table-code").find(".orders").addClass("display-none");
				}
			}
		}
	};

	/******************************************
	**** event
	******************************************/
	$("button[name=groupUpdSel]").on("click", function(){
		groupUpdSel($(this));
	});

	$("button[name=groupUpd]").on("click", function(){
		groupUpd($(this));
	});

	$("button[name=groupDel]").on("click", function(){
		groupDel($(this));
	});

	$("button[name=codeReg]").on("click", function(){
		codeReg($(this));
	});

	$("button[name=codeUpd]").on("click", function(){
		codeUpdSel($(this));
	});
	
	$("button[name=codeSave]").on("click", function(){
		codeSave($(this));
	});
	
	$("button[name=codeDel]").on("click", function(){
		codeDel($(this));
	});
	
	$("button[name=ordersEdit]").on("click", function(){
		ordersEdit($(this));
	});
	
	$("button[name=btnCodeCheck]").on("click", function(){
		codeCheck($(this));
	});
	
	$("input[name=code]").on("keyup", function(){
		$("input[name=codeCheck]").val(false);
	});
	
	$("input[name=code]").on("keyup", function(){
		$.toUpLoCase($(this), "upper");
	});


	/******************************************
	**** init
	******************************************/
	var init = function(){
		RowSorter("#table-code", {
		    handler: 'i.icon-move',
		    stickFirstRow : true,
		    stickLastRow  : false,
		    onDragStart: function(tbody, row, index){
		    },
		    onDrop: function(tbody, row, new_index, old_index){
		    	updOrders();
		    }
		});
	};
	
	init();

});

</script>