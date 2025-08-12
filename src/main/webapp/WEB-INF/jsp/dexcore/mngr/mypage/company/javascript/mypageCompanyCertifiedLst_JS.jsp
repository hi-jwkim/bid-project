<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>

<script>

	$(document).ready(function(){

	
		/******************************************
		**** function
		******************************************/
		var reg = function(_obj){
			$("#frm1")[0].reset();

			$("div#file-delete-list").empty();	// 삭제할 파일 초기화
			$("ul.file-upload-list").css("display","none").empty();
			$("input[name=files]").show();	// 추가
			$("ul.file-upload-list").hide().find("li").remove();	// 추가
			
			$("#modal-certified").modal("show");
		};
		
		var edit = function(_obj){
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/mypage/company/certified/sel.do",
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
	        		$("#frm1").find("input[name=certifiedNumber]").val(_data.sel1.certifiedNumber);
	        		$("#frm1").find("input[name=certifiedName]").val(_data.sel1.certifiedName);
	        		$("#frm1").find("input[name=certifiedOrgan]").val(_data.sel1.certifiedOrgan);
	        		$("#frm1").find("input[name=certifiedDate]").val(_data.sel1.certifiedDate);
	            	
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
	        		
	        		$("#modal-certified").modal("show");
	            	focusIn("#frm1 input[name=creditYear]");
	            }
	        });
		};

		var save = function(_obj){

			if(
				$.trim($("#frm1").find("input[name=certifiedNumber]").val()) == "" &&
				$.trim($("#frm1").find("input[name=certifiedOrgan]").val()) == "" &&
				$.trim($("#frm1").find("input[name=certifiedName]").val()) == "" &&
				$.trim($("#frm1").find("input[name=certifiedDate]").val()) == "" &&
				$(".file-upload-list").find("li").length == 0){
				swalInit.fire("데이터 입력 확인","최소한 입력 항목에서 한개 이상 입력해주세요","warning");
				return false;					
			}
			
			var server = "/mypage/company/certified/ins.do";
			// key 값이 있냐에 따라 ins, upd 처리
			if($("form#frm1").find("input[name=code]").val() != ""){
				server = "/mypage/company/certified/upd.do";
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
								$.validateError("#frm1", _data, "#modal-certified");
			            	}
			            }
			        });

				}else{
					$("#modal-certified").modal("show");
				}
			});

		};

		
		var del = function(_obj){
			
			swalInit.fire({
				title: "선택하신 인증및기타를 삭제 하시겠습니까?",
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
			            url : "/mypage/company/certified/del.do",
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
		
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("input[name=certifiedDate]").mask('0000-00-00');

			$("#frm1 input[name=certifiedDate]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true
			});
			
			$("#frm1 button[name=calendar]").on("click", function(){
				if($(this).hasClass("certifiedDate")){
					$("#frm1 input[name=certifiedDate]").focus();
				}
			});		

			$(".datepicker").css("z-index","10000");
		};

		init();
		
	});

</script>