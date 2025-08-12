<%@ page contentType="text/html; charset=utf-8" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/cmmns/validate.js"></script>

<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		
		/******************************************
		**** event
		******************************************/
		
		$("#formSearch").find("button[name=reset]").on("click", function(){
			$("#formSearch").find("input[name=searchStartDate]").val("");
			$("#formSearch").find("input[name=searchEndDate]").val("");
			$("#formSearch").find("select[name=searchBidState]").val("");
			$("#formSearch").find("select[name=schKeyWord]").val("title");
			$("#formSearch").find("input[name=schKeyValue]").val("");

            $("#formSearch").submit();
		});

		$("#formSearch").on("submit", function(){
			
			if(dateCheck($("input[name=searchStartDate]"))){
				swalInit.fire("날짜 형식","입력하신 날짜를 정확히 입력해주세요","warning").then(function(){
					$("input[name=searchStartDate]").val("");
				});
				return false;
			}
			
			if(dateCheck($("input[name=searchEndDate]"))){
				swalInit.fire("날짜 형식","입력하신 날짜를 정확히 입력해주세요","warning").then(function(){
					$("input[name=searchEndDate]").val("");
				});
				return false;
			}
			
			if(isEndDateBeforeToday($("input[name=searchStartDate]").val(), $("input[name=searchEndDate]").val())){
				swalInit.fire("검색 날짜","검색 종료일자가 시작일자 보다 작습니다.","warning").then(function(){
					$("input[name=searchEndDate]").val("");
				});
			}else{
				$("#formSearch")[0].submit();
			}
		});
				
		
		var isEndDateBeforeToday = function(inputStartDate, inputEndDate) {
		    var enteredStartDate = new Date(inputStartDate);
		    var enteredEndDate = new Date(inputEndDate);
		    return enteredStartDate > enteredEndDate;
		};
		
		var dateCompare = function(){
			if($.trim($("input[name=searchStartDate]").val()) != ""){
				var start = new Date($.trim($("input[name=searchStartDate]").val()));
				var end = new Date($.trim($("input[name=searchEndDate]").val()));
				if(start.getTime() > end.getTime()){
					$("input[name=searchEndDate]").val("");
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

		$("input[name=searchStartDate]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var finalDay = $.trim($("input[name=searchEndDate]").val());
			$("input[name=searchEndDate]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=searchStartDate]").val()) == "" ? null : new Date($.trim($("input[name=searchStartDate]").val()))
			});
			$("input[name=searchEndDate]").val(finalDay);

			if($.trim($("input[name=searchStartDate]").val()) != "" && $.trim($("input[name=searchEndDate]").val()) != ""){
				dateCompare();
			} 

		});

		$("input[name=searchEndDate]").on("blur", function(){

			if(dateCheck($(this))){
				$(this).val("");
			}

			var firstDay = $.trim($("input[name=searchStartDate]").val());
			$("input[name=searchStartDate]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : new Date(),
				maxDate : $.trim($("input[name=searchEndDate]").val()) == "" ? null : new Date($.trim($("input[name=searchEndDate]").val()))
			});		
			$("input[name=searchStartDate]").val(firstDay);

			if($.trim($("input[name=searchStartDate]").val()) != "" && $.trim($("input[name=searchEndDate]").val()) != ""){
				dateCompare();
			} 

		});		
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("input[name=searchStartDate],input[name=searchEndDate]").mask("0000-00-00");

			$("input[name=searchStartDate]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				maxDate : $.trim($("input[name=searchEndDate]").val()) == "" ? null : new Date($.trim($("input[name=searchEndDate]").val())),
				onSelect : function(){
					var finalDay = $.trim($("input[name=searchEndDate]").val());
					$("input[name=searchEndDate]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : $.trim($("input[name=searchStartDate]").val()) == "" ? null : new Date($.trim($("input[name=searchStartDate]").val()))
					});
					$("input[name=searchEndDate]").val(finalDay);
				}
			});		

			$("input[name=searchEndDate]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true,
				minDate : $.trim($("input[name=searchStartDate]").val()) == "" ? null : new Date($.trim($("input[name=searchStartDate]").val())),
				onSelect : function(){
					var firstDay = $.trim($("input[name=searchStartDate]").val());
					$("input[name=searchStartDate]").datepicker({
						language: 'ko',
                        todayButton: new Date(),
                        clearButton: new Date(),
						autoClose: true,
						minDate : new Date(),
						maxDate : $.trim($("input[name=searchEndDate]").val()) == "" ? null : new Date($.trim($("input[name=searchEndDate]").val()))
					});		
					$("input[name=searchStartDate]").val(firstDay);
				}
			});

			$("button[name=calendar]").on("click", function(){
				if($(this).hasClass("searchStartDate")){
					$("input[name=searchStartDate]").focus();
				}else{
					$("input[name=searchEndDate]").focus();
				}
			});
		
		};

		init();
		
	});

</script>