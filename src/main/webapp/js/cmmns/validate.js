/******************************************
**** event
******************************************/


// Defaults
var swalInit = swal.mixin({
	buttonsStyling: false,
	confirmButtonClass: 'btn btn-primary',
	cancelButtonClass: 'btn btn-light'
});

$(document).ready(function(){

	/******************************************
	**** function
	******************************************/
	$.cmmnRegex = function(_obj, _regex, _msg, _modal){
		if(!_regex.test(_obj.val())) {

			if(_modal!=undefined){
				$(_modal).modal("hide");
			}

			swalInit.fire("입력 형식 오류!", _msg, "warning").then(function(result){
				if(result.value){
					if(_modal!=undefined){
						$(_modal).modal("show");
					}
					focusIn(_obj);
				}
			});
			
			return true;
		}else{
			return false;
		}
	};

	$.validateTextLength = function(_obj, _modal){
		
		var min = 0;
		if($(_obj).attr("min") != undefined){
			min = parseInt($(_obj).attr("min"));
		}

		if($.trim($(_obj).val()).length == 0){
			
			if(_modal!=undefined){
				$(_modal).modal("hide");
			}
			
			swalInit.fire("입력 내용 확인", $(_obj).attr("title") +" 항목은 필수값 입니다.","warning").then(function(result){
				if(result.value){
					if(_modal!=undefined){
						$(_modal).modal("show");
					}
					focusIn(_obj);
				}
			});
			
			return true;

		}else if(min != 0 && $.trim($(_obj).val()).length < min){
			
			if(_modal!=undefined){
				$(_modal).modal("hide");
			}
			swalInit.fire("입력 내용 확인", $(_obj).attr("title")+"는(은) 최소 "+min+"자리입니다.","warning").then(function(result){
				if(result.value){
					if(_modal!=undefined){
						$(_modal).modal("show");
					}
					focusIn(_obj);
				}
			});
			
			return true;
		}else{
			return false;
		}
	};

	$.validateSelect = function(_obj){
		if($.trim($(_obj).val()).length == 0){
			$(_obj).focus();
			swalInit.fire("오류!", $(_obj).parent().find("label").text()+"을 선택해주세요","warning");
			return true;
		}else{
			return false;
		}
	};

	$.validateDate = function(_obj){
		var date_pattern = /^(19|20)\d{2}-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[0-1])$/; 
		if(!date_pattern.test($(_obj).val())){
			$(_obj).focus();
			swalInit.fire("오류!", $(_obj).attr("title")+" 날짜 형식이 맞지 않습니다.","warning");
			return true;
		}
	};

	$.validateDatetime = function(_obj){
		var datetime_pattern = /^(19|20)\d{2}-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[0-1]) (0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])$/; 
		if(!datetime_pattern.test($(_obj).val())){
			$(_obj).focus();
			swalInit.fire("오류!", $(_obj).attr("title")+" 날짜 시간 형식이 맞지 않습니다.","warning");
			return true;
		}
	};

	// 날짜 비교, 종료일이 시작일 보다 작을때 false를 정상 기간일 경우 true를 리턴한다.
	$.validateDateCompare = function(_dateStartObj, _dateEndObj, _delim){

	    //년 월일로 분리 한다.
	    var dateStart	= new Array(3);
	    var dateEnd		= new Array(3);

	    if(_delim != ""){
	    	dateStart = $(_dateStartObj).val().split(_delim);
	    	dateEnd = $(_dateEndObj).val().split(_delim);
	        if(dateStart.length != 3 && dateEnd.length != 3){
	            return true;
	        }
	    }
	    
	    //Date 객체를 생성한다.
	    var sDate = new Date(dateStart[0], dateStart[1], dateStart[2]);
	    var eDate = new Date(dateEnd[0], dateEnd[1], dateEnd[2]);

	    if(sDate > eDate){
	    	$(_dateStartObj).focus();
	    	swalInit.fire("오류!","시작 일자가 종료 일자보다 큽니다!","warning");
	        return true;
	    }else{
	    	return false;
	    }
	};


	// 시간 비교
	$.validateTimeCompare = function(_hourStartObj, _minuteStartObj, _hourEndObj, _minuteEndObj, _title){
				
		var hourStart	= parseInt($(_hourStartObj).val()); 
		var hourEnd		= parseInt($(_hourEndObj).val());
		var minuteStart = parseInt($(_minuteStartObj).val());
		var minuteEnd	= parseInt($(_minuteEndObj).val());
		
		if(hourStart > hourEnd){
			$(_hourStartObj).focus();
			swalInit.fire("오류!", _title+" 시작 시간(시)이 종료 시간보다 큽니다!","warning");
			return true;	
		}else if(hourStart == hourEnd){
			if(minuteStart > minuteEnd){
				$(_minuteStartObj).focus();
				swalInit.fire("오류!", _title+" 시작 시간(분)이 종료 시간보다 큽니다!","warning");
				return true;
			}
		}
	};

	$.numberCheck = function(_obj, _title) {
		if($.trim($(_obj).val()).length==0){
			$(_obj).focus();
			swalInit.fire("입력 내용 확인", _title + "항목은 필수값 입니다.","warning");
			return true;
		}else{
			if(isNaN($(_obj).val())) {
				$(_obj).focus();
				swalInit.fire("오류!", _title + "항목은 숫자로 입력해주세요!","warning");
				return true;
			}
		}
	};


	$.validateTextCompare = function(_obj1, _obj2, _modal){
		if($.trim($(_obj1).val()) != $.trim($(_obj2).val())){
			$(_obj2).focus();
			if(_modal!=undefined){
				$(_modal).modal("hide");
			}
			swalInit.fire("오류!", "\""+$(_obj1).attr("title")+"\" 와 \""+$(_obj2).attr("title")+"\" 입력 값이 서로 다릅니다!","warning").then(function(result){
				if(result.value){
					if(_modal!=undefined){
						$(_modal).modal("show");
					}
				}
			});
			return true;
		}
	};

	
	$.validateForm = function(_form, _result, _tag, _modal){

		var errChk = false;
		
		$.initForm(_form);	// form tag 초기화

		for(var i=0;i<_tag.length;i++){
			if(_result.errors[_tag[i].split(":")[0]] != undefined){
    			$(_form).find(_tag[i].split(":")[1].concat("[name=").concat(_tag[i].split(":")[0]).concat("]")).addClass("is-invalid");
    			$(_form).find(_tag[i].split(":")[1].concat("[name=").concat(_tag[i].split(":")[0]).concat("]")).parent().find("span.errors").show().text(_result.errors[_tag[i].split(":")[0]]);
    			errChk = true;
			}
		}
		
		if(errChk){
			if(_modal == undefined){
				swalInit.fire("오류 발생","서버 요청 도중 오류가 발생했습니다!!!","error");
			}else{
    			swalInit.fire("오류 발생","서버 요청 도중 오류가 발생했습니다!!!","error").then(function(){
        			$(_modal).modal("show");
    			});
			}
		}

	};

	$.initForm = function(_form){
		$(_form).find(".is-invalid").removeClass("is-invalid");
   		$(_form).find("span.errors").hide();
	};


	$.validateError = function(_form, _data, _modal){

		var title	= "오류 발생";
		var message = "서버 요청 도중 오류가 발생했습니다!!!";
		var errType	= "error";
		if(_data.Value == "UnAuthorized User"){
			title	= "권한오류";
			message = "메뉴의 사용 권한이 없습니다";
			errType	= "warning";
		}else{
		}

		if(_modal == undefined){
			swalInit.fire(title,message,errType);
		}else{
			swalInit.fire(title,message,errType).then(function(){
    			$(_modal).modal("show");
			});
		}
	};


	/******************************************
	**** event
	******************************************/
    $(".maxlength-badge-position").maxlength({
        alwaysShow: true,
        placement: 'top',
		threshold: 10,
		warningClass: "badge bg-indigo",
		limitReachedClass: "badge bg-danger"
    });


});
