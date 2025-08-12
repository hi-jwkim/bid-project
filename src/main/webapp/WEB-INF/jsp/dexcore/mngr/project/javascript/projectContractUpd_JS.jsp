<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>

<script>
	
	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var projectSearch = function(_obj){
			$("#frm2").find("#tableInfo").load("/popup/project/lst.do", $("#frm2").serialize());
		};

		var managerSearch = function(_cno){
			$("#frm1").find("select[name=cnoManager]").attr("disabled", false);
			$("#frm1").find("select[name=cnoManager] option").remove();
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/project/cno/manager/lst.do",
		        dataType : "json",
		        data : $("#frm1").serialize(),
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
            		$.unloadingUI();
	            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
	            },
	            success : function(_data){
            		$.unloadingUI();
            		$("#frm1").find("select[name=cnoManager]").append("<option value=''>선택</option>");
					for(var i=0;i<_data.length;i++){
						$("#frm1").find("select[name=cnoManager]").append("<option value='"+_data[i].code+"'>"+_data[i].userName+"</option>");
					}
	            }
	        });
		};
		
		var companySearch = function(_obj){
			$("#frm3").find("#tableInfo").load("/popup/company/lst.do", $("#frm3").serialize(), function(){
				setTimeout(function () {
					var obj = $("#frm3").find("#tableInfo tr").find("input[name=cno]")
					if($(obj).length > 0){
						for(var i=0;i<$(obj).length;i++){
							var check = false;
							for(var j=0;j<$("#frm1 input[name=cno]").length;j++){
								if($(obj[i]).val() == $($("#frm1 input[name=cno]")[j]).val()){
									check = true;
								}
							}
							if(check){
								$(obj[i]).prop("checked",true);
							}
						}
					}
				}, 300);
			});
		};

		/******************************************
		**** event
		******************************************/
		$("#frm3 button[name=search]").on("click", function(){
			$("#frm3 input[name=pageIndex]").val("1");
			companySearch($(this));
		});

		$("#frm3 input[name=schKeyValue]").on("keypress", function(e){
			if(e.keyCode == 13){
				$("#frm3 input[name=pageIndex]").val("1");
				companySearch($(this));
			}
		});

		$(document).on("click", "#frm3 input[name=cno]", function(){
			var obj = $(this);
			$("#frm3").find("input[name=cno]").prop("checked", false);
			if($(obj).prop("checked")){
				$(obj).prop("checked", false);
			}else{
				$(obj).prop("checked", true);
			}
		});
		
		$("#frm3").find("button[name=selected]").on("click", function(){
			var total = $("#frm3").find("input[name=cno]:checked").length;
			if(total > 0){
				var obj = "";
				var html = "";
				for(var i=0;i<total;i++){
					obj = $("#frm3").find("input[name=cno]:checked")[i];
					if(!$(obj).prop("disabled")){
						$("#frm1").find("input[name=cno]").val($(obj).val());
						$("#frm1").find("input[name=userKey]").val($(obj).parent().find("input[name=userKey]").val());
						$("#frm1").find("input[name=companyNm]").val($(obj).parent().parent().parent().find(".companyKor").text());
						managerSearch($(obj).val());
					}
				}
			}
			$("#modal-company").modal("hide");
		});

		$(document).on("click", "#frm2 #tableInfo .selected", function(){
			var obj = $(this);
			$("#frm1").find("input[name=projectNo]").val($(obj).parent().find("input[name=jno]").val());
			$("#frm1").find("input[name=projectNm]").val($(obj).parent().parent().find(".jobName").text());
			$("#modal-project").modal("hide");
		
		});		
		
		$(document).on("click", ".pagination .ajax-link", function(){
			if($("#modal-project").css("display") == "block"){
				$("#frm2 input[name=pageIndex]").val($(this).attr("data-page"));
				projectSearch($(this));
			}else if($("#modal-company").css("display") == "block"){
				$("#frm3 input[name=pageIndex]").val($(this).attr("data-page"));
				companySearch($(this));
			}
		});
		
		$("#frm2 button[name=search]").on("click", function(){
			$("#frm2 input[name=pageIndex]").val("1");
			projectSearch($(this));
		});

        $("#frm2 input[name=schKeyValue]").on("keypress", function(e){
            if(e.keyCode === 13){
                $("#frm2 input[name=pageIndex]").val("1");
                projectSearch($(this));
            }
        });
		
		$("button[name=projectSearch]").on("click", function(){
			$("#frm2")[0].reset();
			$("#frm2 input[name=pageIndex]").val("1");
			projectSearch($(this));
			$("#modal-project").modal("show");
		});

		$("button[name=companySearch]").on("click", function(){
			$("#frm3")[0].reset();
			$("#frm3 input[name=pageIndex]").val("1");
			companySearch($(this));
			$("#modal-company").modal("show");
		});
		
		var ins = function(_obj){

            /**
             * 저장 메서드
             */
            function insertConfirm() {
                swalInit.fire({
                    title: "전자계약 내용을 수정하시겠습니까?",
                    icon: 'warning',
                    showCancelButton: true,
                    allowOutsideClick: false,
                    confirmButtonColor: '#3085d6',
                    cancelButtonColor: '#d33',
                    confirmButtonText: "저장",
                    cancelButtonText: "취소"
                }).then(function(result){
                    if (result.value) {

                        $("input[name=downPayment]").unmask();

                        $.loadingUI();
                        $.ajax({
                            type : "post",
                            url : "/project/contract/upd.do",
                            dataType : "json",
                            data : $("#frm1").serialize(),
                            beforeSend : function(_xhr){
                                _xhr.setRequestHeader(csrfHedaer, csrf);
                            },
                            error : function(){
                                $.unloadingUI();
                                $("input[name=downPayment]").mask('000,000,000,000,000', {reverse: true});
                                swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                            },
                            success : function(_data){
                                $.unloadingUI();
                                if(_data.result == "success"){
                                    swalInit.fire("<spring:message code="validate.cmmn.success.upd.default.title" />","<spring:message code="validate.cmmn.success.upd.default.message" />","success").then(function(){
                                        // document.location = "/project/contract/sel.do?mnId="+mnId+"&projectNo="+$("#frm1 input[name=projectNo]").val()+"&contractNo="+$("#frm1 input[name=contractNo]").val();
                                        document.location = "/project/contract/sel.do?" + window.location.href.split("?")?.[1]
                                    });
                                }else{
                                    swalInit.fire("<spring:message code="validate.cmmn.error.ins.default.title" />","<spring:message code="validate.cmmn.error.ins.default.message" />","warning")
                                }
                                $("input[name=downPayment]").mask('000,000,000,000,000', {reverse: true});
                            }
                        });

                    }
                });
            }
			if($.trim($("#frm1 input[name=projectNo]").val()).length == 0){
				swalInit.fire("프로젝트 선택", "프로젝트를 선택해주세요","warning");
				return false;
			}

			if($.validateTextLength("#frm1 input[name=title]")){
				return false;
			}

			if($("#frm1 select[name=revenueStamp]").val()==""){
				swalInit.fire("전자수입인지 여부", "전자수입인지 여부를 선택해주세요","warning");
				return false;
			}

			if($.trim($("#frm1 input[name=cno]").val()).length == 0){
				swalInit.fire("업체 선택", "업체를 선택해주세요","warning");
				return false;
			} 
			
			if($.trim($("#frm1 select[name=cnoManager]").val()).length == 0){
				swalInit.fire("계약담당자 선택", "업체 계약담당자를 선택해주세요","warning");
				return false;
			} 

			<c:if test="${projectContractSel.contractOrder eq 0}">
				if($.validateTextLength("#frm1 input[name=pono]")){
					return false;
				}
			</c:if>

			if($.validateTextLength("#frm1 input[name=contractDay]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=contractFinalDay]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=downPayment]")){
				return false;
			}

            // 수입인지여부가 Y이고 기재금액(계약금 + VAT)이 1000만원 이하일경우
            if($("#frm1 select[name=revenueStamp]").val() === "Y" && parseInt($("#frm1 input[name=downPayment]").val().replaceAll(",","")) * 1.1 <= 10000000) {
                swalInit.fire({
                    title: "전자수입인지 불가능",
                    html: "기재금액이 1,000만원 이하인 계약은<br/> 전자수입인지 구매가 불가능합니다.",
                    icon: "warning",
                    showCancelButton: true,
                    allowOutsideClick: false,
                    confirmButtonColor: '#3085d6',
                    cancelButtonColor: '#d33',
                    confirmButtonText: "전자수입인지 구매 안함",
                    cancelButtonText: "닫기"
                }).then((res) => {
                    if(res.isConfirmed) {
                        // 수입인지 여부 N으로 변경
                        $("#frm1 select[name=revenueStamp]").val("N")
                        insertConfirm()
                    }
                })

                return false;
            }

			if($("input[name=files]").css("display") == "block"){
				if($("ul#fileContract").find("li").length == 0){
					swalInit.fire("첨부 파일", "첨부 파일을 첨부해주세요","warning");
					return false;
				}
			}

            // 최종 저장
            insertConfirm();

		};
		
		$("button[name=ins]").on("click", function(){
			ins($(this));
		});
		
		
		var dateCompare = function(){
			if($.trim($("input[name=contractDay]").val()) != ""){
				var start = new Date($.trim($("input[name=contractDay]").val()));
				var end = new Date($.trim($("input[name=contractFinalDay]").val()));
				if(start.getTime() > end.getTime()){
					$("input[name=contractFinalDay]").val("");
				}
			}
		};

		var dateCheck = function(_obj){
		    // 날짜 형식을 확인합니다.
		    var obj = $(_obj);
			var date = obj.val();
			var check = false;
			if($.trim(obj.val()) != 0){
				if (!date.match(/^\d{4}-\d{2}-\d{2}$/)) {
					check = true;
				} else {
					// 날짜 형식이 올바른 경우 년월일 형식을 확인합니다.
					var year = date.substring(0, 4);
					var month = date.substring(5, 7);
					var day = date.substring(8);
					if (month > 12) {
						// 월이 12월을 초과하는 경우 0000-00-00으로 설정합니다.
						check = true;
					} else if (day > 31) {
						// 일이 31일을 초과하는 경우 0000-00-00으로 설정합니다.
						check = true;
					}
					if(day <= 31){
						const lastDay = new Date(year, month, 0).getDate();
						if(day > lastDay){
							check = true;
						}
					}
				}
			}
			return check;
		};

		$("input[name=contractDay]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var finalDay = $.trim($("input[name=contractFinalDay]").val());
			$("input[name=contractFinalDay]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=contractDay]").val()) == "" ? new Date() : new Date($.trim($("input[name=contractDay]").val()))
			});
			$("input[name=contractFinalDay]").val(finalDay);

			if($.trim($("input[name=contractDay]").val()) != "" && $.trim($("input[name=contractFinalDay]").val()) != ""){
				dateCompare();
			} 

		});

		$("input[name=contractFinalDay]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var firstDay = $.trim($("input[name=contractDay]").val());
			$("input[name=contractDay]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : new Date(),
				maxDate : $.trim($("input[name=contractFinalDay]").val()) == "" ? null : new Date($.trim($("input[name=contractFinalDay]").val()))
			});		
			$("input[name=contractDay]").val(firstDay);

			if($.trim($("input[name=contractDay]").val()) != "" && $.trim($("input[name=contractFinalDay]").val()) != ""){
				dateCompare();
			} 

		});
		
		/******************************************
		**** init
		******************************************/

		var init = function(){
			$("input[name=contractDay]").mask('0000-00-00');
			$("input[name=downPayment]").mask('000,000,000,000,000', {reverse: true});

			$("input[name=contractDay]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : new Date(),
				maxDate : $.trim($("input[name=contractFinalDay]").val()) == "" ? null : new Date($.trim($("input[name=contractFinalDay]").val())),
				onSelect : function(){
					var finalDay = $.trim($("input[name=contractFinalDay]").val());
					$("input[name=contractFinalDay]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : $.trim($("input[name=contractDay]").val()) == "" ? null : new Date($.trim($("input[name=contractDay]").val()))
					});
					$("input[name=contractFinalDay]").val(finalDay);
				}
			});		

			$("input[name=contractFinalDay]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=contractDay]").val()) == "" ? null : new Date($.trim($("input[name=contractDay]").val())),
				onSelect : function(){
					var firstDay = $.trim($("input[name=contractDay]").val());
					$("input[name=contractDay]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : new Date(),
						maxDate : $.trim($("input[name=contractFinalDay]").val()) == "" ? null : new Date($.trim($("input[name=contractFinalDay]").val()))
					});		
					$("input[name=contractDay]").val(firstDay);
				}
			});

			$("button[name=calendar]").on("click", function(){
				if($(this).hasClass("contractDay")){
					$("input[name=contractDay]").focus();
				}else{
					$("input[name=contractFinalDay]").focus();
				}
			});		
		};

		init();
		
	});

</script>