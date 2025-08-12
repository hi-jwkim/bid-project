<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>

<script>

	$(document).ready(function(){

	
		/******************************************
		**** function
		******************************************/
		var reg = function(_obj){
			$("#frm1")[0].reset();
			$("input[name=files]").show();	// 추가
			$("ul.file-upload-list").hide().find("li").remove();	// 추가
			$("#modal-credit-rating").modal("show");
		};

		var edit = function(_obj){
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/mypage/company/credit/rating/sel.do",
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
	        		$("#frm1").find("input[name=code]").val(_data.sel1.code);
	        		$("#frm1").find("select[name=creditYear]").val("");
	            	$("#frm1").find("input[name=sales]").val(_data.sel1.sales);
	            	$("#frm1").find("input[name=creditRank]").val(_data.sel1.creditRank);
	            	$("#frm1").find("input[name=moneyRank]").val(_data.sel1.moneyRank);
	            	$("#frm1").find("textarea[name=note]").val(_data.sel1.note);
	            
					if(_data.sel1.creditYear != undefined){
						$("#frm1").find("select[name=creditYear] option[data-original!='Y']").css("display","none");
						$("#frm1").find("select[name=creditYear] option").each(function(){
							if($(this).val() == _data.sel1.creditYear){
								if($(this).css("display") == "none"){
									$(this).css("display","block").prop("selected",true);
								}
							}
						});
	            	}
	            	
	        		if(_data.fileLst.length > 0){
	        			$("input[name=files]").hide();	// 추가
	        			$("ul.file-upload-list").css("display","").empty();
		    			for(var i=0;i<_data.fileLst.length;i++){
				    		var html = "";
				    		html += "<li class=\"list-group-item d-flex justify-content-between align-items-center px-2 py-2\">";
				    		html += "<input type=\"hidden\" name=\"arrTempFileSn\" value=\""+_data.fileLst[i].fileSn+"\">";
				    		html += "<input type=\"hidden\" name=\"arrFileSn\" value=\""+_data.fileLst[i].fileSn+"\">";
				    		html += "<input type=\"hidden\" name=\"arrTitle\" value=\" \">";
				    		html += "<input type=\"hidden\" name=\"arrNote\" value=\" \">";
							html += "<span>"+_data.fileLst[i].lfile+"</span>";
				    		html += "	<a class=\"trash\" style=\"cursor:pointer\">";
							html += "		<i class=\"icon-bin trash text-danger\"></i>";
							html += "	</a>";
				    		html += "</li>";
				    		$("ul.file-upload-list").append(html);
		    			}	
	        		}else{
	        			$("input[name=files]").show();	// 추가
	        			$("ul.file-upload-list").css("display","none");
	        		}
	            	
	            	$("#modal-credit-rating").modal("show");
	            }
	        });
		};

		var save = function(_obj){

			if(
				$.trim($("#frm1").find("select[name=creditYear]").val()) == "" &&
				$.trim($("#frm1").find("input[name=sales]").val()) == "" &&
				$.trim($("#frm1").find("input[name=creditRank]").val()) == "" &&
				$.trim($("#frm1").find("input[name=moneyRank]").val()) == "" &&
				$(".file-upload-list").find("li").length == 0 &&
				$.trim($("#frm1").find("textarea[name=note]").val()) == ""){
				swalInit.fire("데이터 입력 확인","최소한 입력 항목에서 한개 이상 입력해주세요","warning");
				return false;					
			}

			var server = "/mypage/company/credit/rating/ins.do";
			// key 값이 있냐에 따라 ins, upd 처리
			if($("form#frm1").find("input[name=code]").val() != ""){
				server = "/mypage/company/credit/rating/upd.do";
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
			            		if(_data.errors.creditYear == "creditYearDup"){
					            	swalInit.fire("년도 중복","해당 년도는 이미 등록되어 중복 등록이 불가능합니다.","error");
			            		}else{
					            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
			            		}
			            	}
			            }
			        });

				}else{
					$("#modal-credit-rating").modal("show");
				}
			});

		};

		
		var del = function(_obj){
			
			swalInit.fire({
				title: "선택하신 신용평가를 삭제 하시겠습니까?",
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
			            url : "/mypage/company/credit/rating/del.do",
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
		
		$("input[name=files]").on("click", function(){
			if($("ul.file-upload-list").find("li").length > 0){
    			$("#modal-credit-rating").modal("hide");
        		swalInit.fire("사본 파일 업로드","파일 한개만 업로드 가능합니다. 기존 파일은 삭제 후 업로드 해주세요","warning").then(function(){
        			$("#modal-credit-rating").modal("show");
        		});
				return false;
			}
		});

		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("input[name=creditYear]").mask('0000');
			$('input[name=sales]').mask('0,000,000,000,000', {reverse: true});
		};
		
		init();
		
	});

</script>