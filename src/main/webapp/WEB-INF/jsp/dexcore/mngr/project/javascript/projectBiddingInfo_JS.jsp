<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<link href="/css/snackbar.css" id="stylesheet" rel="stylesheet" type="text/css">

<script>

    // 영업담당자 복사버튼 클릭 메서드
    const onClickCopyButton = function (iTag) {

        const snackbar = $(document).find('#snackbar-bottom');
        const managerNameDuty = iTag.parent().parent().find('span[name=manager-name-duty]').text().trim();

        const ariaLabel = iTag.attr('aria-label');

        let text = ariaLabel;

        switch (iTag.attr('name')) {
            case 'email':
                text = managerNameDuty + "<" + ariaLabel + ">";
                snackbar.html("영업담당자 이메일이 클립보드에 복사되었습니다. <br /> <a href='mailto:" + text + "'>영업담당자에게 메일전송</a>");
                break;
            case 'phone':
            case 'tel':
                snackbar.html("영업담당자 연락처가 클립보드에 복사되었습니다.");
                break;
            default:
                text = ariaLabel.replaceAll("<br />", " / ")
                snackbar.html("영업담당자 정보가 클립보드에 복사되었습니다.");
        }

        window.navigator.clipboard.writeText(text)
        snackbar.addClass('show');

        setTimeout(function () { snackbar.removeClass('show'); }, 5000)
    }

    $(document).ready(function () {

		<c:if test="${projectBidSel.bidState eq 'SB'}">
		
			var isDateBeforeToday = function(inputDate) {
			    // 입력된 날짜를 Date 객체로 변환
			    var enteredDate = new Date(inputDate);
			    // 현재 날짜를 가져옴
			    var today = new Date();
			    today.setHours(0, 0, 0, 0); // 시간을 00:00:00으로 설정하여 날짜만 비교
			    // 입력된 날짜와 현재 날짜를 비교
			    return enteredDate < today;
			};
	
			var isEndDateBeforeToday = function(inputStartDate, inputEndDate) {
			    var enteredStartDate = new Date(inputStartDate);
			    var enteredEndDate = new Date(inputEndDate);
			
			    return enteredStartDate > enteredEndDate;
			};
	
			$("input[name=contractDay],input[name=contractFinalDay]").on("change", function(event) {
				var obj = $(this);
				if(dateCheck(obj)){
					$(obj).val("");
					return false;
				}
				
				if(isDateBeforeToday($(obj).val())){
					$(obj).val("");
					return false;
				};
			
				if(isEndDateBeforeToday($("input[name=contractDay]").val(), $(obj).val())){
					$(obj).val("");
					return false;
				};
				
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
		
		</c:if>

		$("button[name=contractIns]").on("click", function(){

            /**
             * 저장 메서드
             */
			function insertConfirm() {
                swalInit.fire({
                    title: "전자계약을 등록하시겠습니까?",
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
                            url : "/project/contract/ins.do",
                            dataType : "json",
                            data : $("#frm2").serialize(),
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
                                    swalInit.fire("<spring:message code="validate.cmmn.success.ins.default.title" />","<spring:message code="validate.cmmn.success.ins.default.message" />","success").then(function(){
                                        document.location = "/project/contract/lst.do?mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5";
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

			if($.trim($("#frm2 input[name=projectNo]").val()).length == 0){
				swalInit.fire("프로젝트 선택", "프로젝트를 선택해주세요","warning");
				return false;
			}

			if($.validateTextLength("#frm2 input[name=title]")){
				return false;
			}

			if($("#frm2 select[name=revenueStamp]").val()==""){
				swalInit.fire("전자수입인지 여부", "전자수입인지 여부를 선택해주세요","warning");
				return false;
			}

			if($.trim($("#frm2 input[name=cno]").val()).length == 0){
				swalInit.fire("업체 선택", "업체를 선택해주세요","warning");
				return false;
			} 
			
			if($.trim($("#frm2 select[name=cnoManager]").val()).length == 0){
				swalInit.fire("계약담당자 선택", "업체 계약담당자를 선택해주세요","warning");
				return false;
			} 

			if($.validateTextLength("#frm2 input[name=pono]")){
				return false;
			}

			if($.validateTextLength("#frm2 input[name=contractDay]")){
				return false;
			}

			if($.validateTextLength("#frm2 input[name=contractFinalDay]")){
				return false;
			}

			if($.validateTextLength("#frm2 input[name=downPayment]")){
				return false;
			}

            // 수입인지여부가 Y이고 기재금액(계약금 + VAT)이 1000만원 이하일경우
            if($("#frm2 select[name=revenueStamp]").val() === "Y" && parseInt($("#frm2 input[name=downPayment]").val().replaceAll(",","")) * 1.1 <= 10000000) {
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
                        $("#frm2 select[name=revenueStamp]").val("N")
                        insertConfirm()
                    }
                })

                return false;
            }

			if($("ul#fileContract").find("li").length == 0){
				swalInit.fire("첨부 파일", "첨부 파일을 첨부해주세요","warning");
				return false;
			}

			// 최종 저장
            insertConfirm();
			
		});
		
		$("button[name=contractCreate]").on("click", function(){
			$("#frm2")[0].reset();
			$("#modal-contract").modal("show");
		});

        let isRun = false;
		$("button[name=estimateSubmit]").on("click", function(){
			$("#frm3")[0].reset();
			$("#file1").show();
			$("#files1").hide().empty();
			$("#modal-estimate").modal("show");
            if(!isRun) {
                $.ajax({
                    type : "post",
                    url : "/project/cno/manager/lst.do",
                    dataType : "json",
                    data : {
                        mnId:mnId,
                    },
                    beforeSend : function(_xhr){
                        _xhr.setRequestHeader(csrfHedaer, csrf);
                    },
                    error : function(){
                        $.unloadingUI();
                        swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                    },
                    success : function(_data){
                        const selectBox = document.getElementById('cno-manager-list');
                        $(document).find('input[name=cnoManagerCode]').val(_data[0].code)

                        _data.forEach((d) => {
                            var opt = document.createElement('option');
                            opt.value = d.code;
                            opt.innerHTML = d.userName + " " +d.duty;
                            selectBox.appendChild(opt)
                        })
                        $.unloadingUI();
                    }
                });
                isRun = true;
            }
		});

		$("button[name=estimateGiveupSubmit]").on("click", function(){
			$("#modal-giveup").modal("show");
		});

		
		$("button[name=giveupIns]").on("click", function(){

			if($.validateTextLength("#frmGiveup textarea[name=giveupReason]")){
				return false;
			}

			swalInit.fire({
				title: "견적 포기하시겠습니까?",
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
			            url : "/project/bidding/cno/giveup/upd.do",
				        dataType : "json",
				        data : $("#frmGiveup").serialize(),
				        beforeSend : function(_xhr){
				    		_xhr.setRequestHeader(csrfHedaer, csrf);
				    	},
			            error : function(){
		            		$.unloadingUI();
			            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
			            },
			            success : function(_data){
		            		$.unloadingUI();
			            	if(_data.result == "success"){
			            		$("#modal-giveup").modal("hide");
			            		swalInit.fire("<spring:message code="validate.cmmn.success.ins.default.title" />","<spring:message code="validate.cmmn.success.ins.default.message" />","success").then(function(){
			            			document.location.reload();
			            		});
			            	}else{
			            		swalInit.fire("<spring:message code="validate.cmmn.error.ins.default.title" />","<spring:message code="validate.cmmn.error.ins.default.message" />","warning")
			            	}
			            }
			        });
				}
			});
			
			
		});

		/******************************************
		**** init
		******************************************/
		var init = function(){
			<c:if test="${projectBidSel.bidState eq 'SB'}">
				
				$("input[name=contractDay], input[name=contractFinalDay]").mask('0000-00-00');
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
					}else if($(this).hasClass("contractFinalDay")){
						$("input[name=contractFinalDay]").focus();
					}
				});		
	        	
				$(".datepicker").css("z-index","10000");

			</c:if>
			
			if($.trim($("input[name=estimateSubmissionCheck]").val())=="N" && $.trim($("input[name=giveupCheck]").val()) == "N"){
				$("button[name=estimateSubmit]").show();
				<c:if test="${projectBidSel.bidType eq '02' && projectBidSel.bidOrder eq 0}">				
					$("button[name=estimateGiveupSubmit]").show();
				</c:if>					
			}
		};
		
		init();
		
	});

</script>