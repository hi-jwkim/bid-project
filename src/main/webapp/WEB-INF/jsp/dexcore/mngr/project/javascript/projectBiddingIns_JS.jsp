<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/summernote-0.8.18/summernote-lite.css" rel="stylesheet">
<script src="/js/plugin/summernote-0.8.18/summernote-lite.js"></script>
<script src="/js/plugin/summernote-0.8.18/lang/summernote-ko-KR.js"></script>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>

<script>
	$(document).ready(function(){

        $('#reveal-manager-checkbox').on('change', function (e) {
            $('#reveal-manager-label').text(e.target.checked ? '공개' : '비공개')
        })

		var ins = function(_obj){

			if($.trim($("#frm1 input[name=projectNo]").val()).length == 0){
				swalInit.fire("프로젝트 선택", "프로젝트를 선택해주세요","warning");
				return false;
			}

			if($.validateTextLength("#frm1 input[name=bidTitle]")){
				return false;
			}

			if($("#frm1").find("input[name=bidType]:checked").val() == "02"){
				if($("#frm1").find("input[name=arrCno]").length == 0){
					swalInit.fire("업체 선택", "지명 입찰 일 경우, 업체를 선택해주세요","warning");
					return false;
				}
			}
			
			if($.validateTextLength("#frm1 input[name=bidBegin]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=bidEnd]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=createNm]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=createTel]")){
				return false;
			}

			if($.validateTextLength("#frm1 input[name=createEmail]")){
				return false;
			}
			
			if($("#frm1").find("input[name=bidTbeYn]:checked").val() == "Y"){

				if($.validateTextLength("#frm1 input[name=leNm]")){
					return false;
				}

				if($.validateTextLength("#frm1 input[name=leTel]")){
					return false;
				}

				if($.validateTextLength("#frm1 input[name=leEmail]")){
					return false;
				}

				/**
				* 구매 당당자와 기술담당자가 동일한지 비교 필요
				**/
				// if($("#frm1").find("input[name=createUno]").val() == $("#frm1").find("input[name=leUno]").val()){
				// 	swalInit.fire("담당자 확인", "구매담당자와 기술담당자는 중복 등록이 불가능합니다.","warning");
				// 	return false;
				// }
			}

			if($("textarea[name=bidNote]").summernote('isEmpty')){
				swalInit.fire("내용 공백", "내용은 필수 입력입니다.","warning");
				return false;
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

					$("input[name=bidPrice]").unmask();

					$.loadingUI();
					$.ajax({
			            type : "post",
			            url : "/project/bidding/ins.do",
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
			            	if(_data.result == "success"){
			            		swalInit.fire("<spring:message code="validate.cmmn.success.ins.default.title" />","<spring:message code="validate.cmmn.success.ins.default.message" />","success").then(function(){
			            			document.location = "/project/bidding/lst.do?mnId=cb9476de-8f5a-4714-8210-7b40f803ef52";
			            		});
			            	}else{
			            		if(_data.errors.bidTbeYn != undefined){
				            		swalInit.fire("입력 값 오류",_data.errors.bidTbeYn,"warning")
			            		}else{
			            			swalInit.fire("<spring:message code="validate.cmmn.error.ins.default.title" />","<spring:message code="validate.cmmn.error.ins.default.message" />","warning")
			            		}
			            	}
			            	$("input[name=bidPrice]").mask('0,000,000,000,000', {reverse: true});
			            }
			        });

				}
			});
			
		};

		var projectSearch = function(_obj){
			$("#frm2").find("#tableInfo").load("/popup/project/lst.do", $("#frm2").serialize());
		};
		
		$(document).on("click", "#frm3 .ph-trash", function(){
			var cno = $(this).parent().find("input[name=tmpCno]").val();
			$(this).parent().remove();
			$(".list-cno").find("input[name=arrCno][value='"+cno+"']").parent().parent().remove();
			$("#frm3").find("#tableInfo").find("input[name=cno][value='"+cno+"']").prop("checked", false);
		});

		$(document).on("click", "#frm3 input[type=checkbox][name=cno]", function(){
			if($(this).prop("checked")){
				var obj = "";
				var html = "";
				obj = $(this);
				if(!$(obj).prop("disabled")){
					html += "<li class='list-group-item d-flex justify-content-between align-items-center px-2 py-2'>";
					html += "	<span class='arrCnoName'>"+$(obj).parent().parent().parent().find(".companyId").text()+" - "+$(obj).parent().parent().parent().find(".companyKor").text()+"</span>";
					html += "	<span class='pe-2'>";
					html += "		<input type='hidden' name='arrCno' value='"+$(obj).parent().find("input[name=cno]").val()+"' />";
					html += "		<span class='companyDelete' style='cursor:pointer'>삭제</span>";
					html += "	</span>";
					html += "</li>";
				}
				$("#frm1").find("ul.list-cno").append(html);
				
				var temp = $("#frm3").find(".cnoListTemp");
				
				$(temp).find(".tmpCnoName").html($(obj).parent().parent().parent().find(".companyId").text()+" - "+$(obj).parent().parent().parent().find(".companyKor").text());
				$(temp).find("input[name=tmpCno]").val($(obj).parent().find("input[name=cno]").val());
				
				$("#frm3").find(".cnoList").append($(temp).html());

				
			}else{
				$("#frm3").find(".cnoList").find("input[name=tmpCno][value='"+$(this).val()+"']").parent().remove();
				$(".list-cno").find("input[name=arrCno][value='"+$(this).val()+"']").parent().parent().remove();
			}
		});
		
		var companySearch = function(_obj){
			
			$("#frm3").find(".cnoList").empty();
			for(var j=0;j<$("#frm1 input[name=arrCno]").length;j++){
				var temp = $("#frm3").find(".cnoListTemp");
				
				$(temp).find(".tmpCnoName").html($($("#frm1 input[name=arrCno]")[j]).parent().parent().find(".arrCnoName").text());
				$(temp).find("input[name=tmpCno]").val($($("#frm1 input[name=arrCno]")[j]).val());
				
				$("#frm3").find(".cnoList").append($(temp).html());
			}
			
			$("#frm3").find("#tableInfo").load("/popup/company/lst.do", $("#frm3").serialize(), function(){
				setTimeout(function () {
					var obj = $("#frm3").find("#tableInfo tr").find("input[name=cno]")
					if($(obj).length > 0){
						for(var i=0;i<$(obj).length;i++){
							var check = false;
							for(var j=0;j<$("#frm1 input[name=arrCno]").length;j++){
								if($(obj[i]).val() == $($("#frm1 input[name=arrCno]")[j]).val()){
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
		
		var managerSearch = function(_obj){
			$("#frm4").find("#tableInfo").load("/popup/auth/manager/lst.do", $("#frm4").serialize());
		};
		
		var leSearch = function(_obj){
			$("#frm5").find("#tableInfo").load("/popup/auth/le/lst.do", $("#frm5").serialize());
		};
		
		$(document).on("click", ".pagination .ajax-link", function(){
			if($("#modal-project").css("display") == "block"){
				$("#frm2 input[name=pageIndex]").val($(this).attr("data-page"));
				projectSearch($(this));
			}else if($("#modal-company").css("display") == "block"){
				$("#frm3 input[name=pageIndex]").val($(this).attr("data-page"));
				companySearch($(this));
			}else if($("#modal-manager").css("display") == "block"){
				$("#frm4 input[name=pageIndex]").val($(this).attr("data-page"));
				managerSearch($(this));
			}else if($("#modal-le").css("display") == "block"){
				$("#frm5 input[name=pageIndex]").val($(this).attr("data-page"));
				leSearch($(this));
			}
		});
		
		$(document).on("click", "#frm1 .companyDelete", function(){
			$(this).parent().parent().remove();
		});
		
		$("#frm2 button[name=search]").on("click", function(){
			$("#frm2 input[name=pageIndex]").val("1");
			projectSearch($(this));
		});

		$("#frm2 input[name=schKeyValue]").on("keypress", function(e){
			if(e.keyCode == 13){
				$("#frm2 input[name=pageIndex]").val("1");
				projectSearch($(this));
			}
		});

		
		/**
		* 협력업체
		**/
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

		
		/**
		* 구매담당자
		**/
		
		$("#frm4 button[name=search]").on("click", function(){
			$("#frm4 input[name=pageIndex]").val("1");
			managerSearch($(this));
		});

		$("#frm4 input[name=schKeyValue]").on("keypress", function(e){
			if(e.keyCode == 13){
				$("#frm4 input[name=pageIndex]").val("1");
				managerSearch($(this));
			}
		});

        $(document).on("click", "#frm4 #select-creator", function () {
            $("#frm1").find("input[name=createUno]").val($(this).find("input[name=uno]").val());
            $("#frm1").find("input[name=createNm]").val($(this).find("[name=userName]").text());
            $("#frm1").find("input[name=createEmail]").val($(this).find("input[name=email]").val());
            $("#frm1").find("input[name=createTel]").val($(this).find("input[name=tel]").val());
            $("#modal-manager").modal("hide");
        })

		
		/**
		* 기술담당자
		**/
		$("#frm5 button[name=search]").on("click", function(){
			$("#frm5 input[name=pageIndex]").val("1");
			leSearch($(this));
		});

		$("#frm5 input[name=schKeyValue]").on("keypress", function(e){
			if(e.keyCode == 13){
				$("#frm5 input[name=pageIndex]").val("1");
				leSearch($(this));
			}
		});

        $(document).on("click", "#frm5 #select-le", function() {
            $("#frm1").find("input[name=leUno]").val($(this).find("input[name=uno]").val());
            $("#frm1").find("input[name=leNm]").val($(this).find("[name=userName]").text());
            $("#frm1").find("input[name=leEmail]").val($(this).find("input[name=email]").val());
            $("#frm1").find("input[name=leTel]").val($(this).find("input[name=tel]").val());
            $("#modal-le").modal("hide");
        })
		
		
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

		
		
		
		$("button[name=managerSearch]").on("click", function(){
			$("#frm4")[0].reset();
			$("#frm4 input[name=pageIndex]").val("1");
			$("#frm4").find("#tableInfo").empty();
			managerSearch($(this));
			$("#modal-manager").modal("show");
		});

		$("button[name=leSearch]").on("click", function(){
			$("#frm5")[0].reset();
			$("#frm5 input[name=pageIndex]").val("1");
			$("#frm5").find("#tableInfo").empty();
			leSearch($(this));
			$("#modal-le").modal("show");
		});

		$("button[name=close]").on("click", function(){
			$("#modal-project,#modal-company,#modal-manager,#modal-le").modal("hide");
		});

		$("button[name=cancel]").on("click", function(){
			if($("#modal-project").css("display") == "block"){
				$("#frm1").find("input[name=projectNo]").val("");
				$("#frm1").find("input[name=projectNm]").val("");
				$("#modal-project").modal("hide");
			}else if($("#modal-company").css("display") == "block"){
				$("#modal-company").modal("hide");
			}
		});

		
		$("input[name=bidType]").on("click", function(){
			if($("input[name=bidType]:checked").val() == "02"){
				$("#frm1").find("ul.list-cno").empty();
				$("#frm1").find("div.companyInfo").show();
			}else{
				$("#frm1").find("div.companyInfo").hide();
			}
		});
		
		
		$("button[name=ins]").on("click", function(){
			ins($(this));			
		});

		$("#frm1").find("input[name=bidTbeYn]").on("click", function(){
			if($(this).prop("checked")){
				$("#frm1").find("#le").show();
			}else{
				$("#frm1").find("#le").hide();
				$("#frm1").find("input[name=leUno],input[name=leNm],input[name=leEmail],input[name=leTel]").val("");
                $("#frm1").find("input[name=showCnoManager]").prop('checked', false);
			}
		});
		
		$("button[name=closeManager]").on("click", function(){
			$("#frm1").find("input[name=createUno]").val("");
			$("#frm1").find("input[name=createNm]").val("");
			$("#frm1").find("input[name=createEmail]").val("");
			$("#frm1").find("input[name=createTel]").val("");
			$("#modal-manager").modal("hide");
		});
		
		$("button[name=closeLe]").on("click", function(){
			$("#frm1").find("input[name=leUno]").val("");
			$("#frm1").find("input[name=leNm]").val("");
			$("#frm1").find("input[name=leEmail]").val("");
			$("#frm1").find("input[name=leTel]").val("");
			$("#modal-le").modal("hide");
		});
		
		
		$(document).on("click", "#frm2 #tableInfo #global-job-row", function(){
			
			var obj = $(this);

            $("#frm1").find("input[name=projectNo]").val($(obj).find("input[name=jno]").val());
            $("#frm1").find("input[name=projectNm]").val($(obj).find(".jobName").text());
            $("#modal-project").modal("hide");

		});		
		
		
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

		$("input[name=bidBegin],input[name=bidEnd],input[name=jobSd],input[name=jobEd]").on("change", function(event) {
			var obj = $(this);
			if(dateCheck(obj)){
				$(obj).val("");
				return false;
			}
			
			if(isDateBeforeToday($(obj).val())){
				$(obj).val("");
				return false;
			};
		
			if(isEndDateBeforeToday($("input[name=bidBegin]").val(), $(obj).val())){
				$(obj).val("");
				return false;
			};
			
		});	

		var dateCompare = function(){
			if($.trim($("input[name=bidBegin]").val()) != ""){
				var start = new Date($.trim($("input[name=bidBegin]").val()));
				var end = new Date($.trim($("input[name=bidEnd]").val()));
				if(start.getTime() > end.getTime()){
					$("input[name=bidEnd]").val("");
				}
			}
			if($.trim($("input[name=jobSd]").val()) != ""){
				var start = new Date($.trim($("input[name=jobSd]").val()));
				var end = new Date($.trim($("input[name=jobEd]").val()));
				if(start.getTime() > end.getTime()){
					$("input[name=jobEd]").val("");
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

		$("input[name=bidBegin]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var finalDay = $.trim($("input[name=bidEnd]").val());
			$("input[name=bidEnd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=bidBegin]").val()) == "" ? new Date() : new Date($.trim($("input[name=bidBegin]").val()))
			});
			$("input[name=bidEnd]").val(finalDay);

			if($.trim($("input[name=bidBegin]").val()) != "" && $.trim($("input[name=bidEnd]").val()) != ""){
				dateCompare();
			} 

		});

		$("input[name=bidEnd]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var firstDay = $.trim($("input[name=bidBegin]").val());
			$("input[name=bidBegin]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : new Date(),
				maxDate : $.trim($("input[name=bidEnd]").val()) == "" ? null : new Date($.trim($("input[name=bidEnd]").val()))
			});		
			$("input[name=bidBegin]").val(firstDay);

			if($.trim($("input[name=bidBegin]").val()) != "" && $.trim($("input[name=bidEnd]").val()) != ""){
				dateCompare();
			} 

		});

		
		$("input[name=jobSd]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var finalDay = $.trim($("input[name=jobEd]").val());
			$("input[name=jobEd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=jobSd]").val()) == "" ? null : new Date($.trim($("input[name=jobSd]").val()))
			});
			$("input[name=jobEd]").val(finalDay);

			if($.trim($("input[name=jobSd]").val()) != "" && $.trim($("input[name=jobEd]").val()) != ""){
				dateCompare();
			} 

		});

		$("input[name=jobEd]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var firstDay = $.trim($("input[name=jobSd]").val());
			$("input[name=jobSd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				maxDate : $.trim($("input[name=jobEd]").val()) == "" ? null : new Date($.trim($("input[name=jobEd]").val()))
			});		
			$("input[name=jobSd]").val(firstDay);

			if($.trim($("input[name=jobSd]").val()) != "" && $.trim($("input[name=jobEd]").val()) != ""){
				dateCompare();
			} 

		});
				
		
		var init = function(){

			$("textarea[name=bidNote]").summernote({
				lang: 'ko-KR',
				tabsize: 2,
				height: 300,
				toolbar: [
			          ['style', ['style']],
			          ['font', ['bold', 'underline', 'clear']],
			          ['color', ['color']],
			          ['para', ['ul', 'ol', 'paragraph']],
			          ['table', ['table']],
			          ['insert', ['link', 'picture', 'video']],
			          ['view', ['codeview', 'help']]
				]				
			});

			$(".note-editor").addClass("mb-0").addClass("shadow-none");
			$(".note-toolbar").addClass("px-2").addClass("pb-1");

			$("input[name=bidBegin],input[name=bidEnd],input[name=jobSd],input[name=jobEd]").mask('0000-00-00');
			$("input[name=bidPrice]").mask('0,000,000,000,000', {reverse: true});

			$("input[name=bidBegin]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : new Date(),
				maxDate : $.trim($("input[name=bidEnd]").val()) == "" ? null : new Date($.trim($("input[name=bidEnd]").val())),
				onSelect : function(){
					var finalDay = $.trim($("input[name=bidEnd]").val());
					$("input[name=bidEnd]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : $.trim($("input[name=bidBegin]").val()) == "" ? null : new Date($.trim($("input[name=bidBegin]").val()))
					});
					$("input[name=bidEnd]").val(finalDay);
				}
			});		

			$("input[name=bidEnd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=bidBegin]").val()) == "" ? null : new Date($.trim($("input[name=bidBegin]").val())),
				onSelect : function(){
					var firstDay = $.trim($("input[name=bidBegin]").val());
					$("input[name=bidBegin]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : new Date(),
						maxDate : $.trim($("input[name=bidEnd]").val()) == "" ? null : new Date($.trim($("input[name=bidEnd]").val()))
					});		
					$("input[name=bidBegin]").val(firstDay);
				}
			});

			$("button[name=calendar]").on("click", function(){
				if($(this).hasClass("bidBegin")){
					$("input[name=bidBegin]").focus();
				}else if($(this).hasClass("bidEnd")){
					$("input[name=bidEnd]").focus();
				}else if($(this).hasClass("jobSd")){
					$("#frm2 input[name=jobSd]").focus();
				}else if($(this).hasClass("jobEd")){
					$("#frm2 input[name=jobEd]").focus();
				}
			});		

			$("#frm2 input[name=jobSd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				maxDate : $.trim($("#frm2 input[name=jobEd]").val()) == "" ? null : new Date($.trim($("#frm2 input[name=jobEd]").val())),
				onSelect : function(){
					var finalDay = $.trim($("#frm2 input[name=jobEd]").val());
					$("#frm2 input[name=jobEd]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : $.trim($("#frm2 input[name=jobSd]").val()) == "" ? null : new Date($.trim($("#frm2 input[name=jobSd]").val()))
					});
					$("#frm2 input[name=jobEd]").val(finalDay);
				}
			});		

			$("#frm2 input[name=jobEd]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("#frm2 input[name=jobSd]").val()) == "" ? null : new Date($.trim($("#frm2 input[name=jobSd]").val())),
				onSelect : function(){
					var firstDay = $.trim($("#frm2 input[name=jobSd]").val());
					$("#frm2 input[name=jobSd]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						maxDate : $.trim($("#frm2 input[name=jobEd]").val()) == "" ? null : new Date($.trim($("#frm2 input[name=jobEd]").val()))
					});		
					$("#frm2 input[name=jobSd]").val(firstDay);
				}
			});

			$(".datepicker").css("z-index","10000");

		};

		init();
		
	});

</script>