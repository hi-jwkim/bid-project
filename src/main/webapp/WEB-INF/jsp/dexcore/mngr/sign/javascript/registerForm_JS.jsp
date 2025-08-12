<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link rel="stylesheet" href="/css/common.css" type="text/css">
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/regex.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<link rel="shortcut icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<link rel="icon" href="/images/htenc/favicon.ico" type="image/x-icon">
<script type="text/javascript">
var kk;	
	$(document).ready(function(){

        // $('#frm2').find('input[name=task]').val('영업')
		
		/******************************************
		**** function
		******************************************/
		var BizNoChk = function(b1, b2, b3){
		    // 사업자 등록번호는 000-00-00000 의 구조
		    // 123 : 국세청과 세무서별 코드
		    // 45 : 개인, 법인 구분
		    // 6789 : 과세사업자나 면세사업자 또는 법인사업자별로 등록 또는 지정일자를 일련번호로 나타낸 것
		    // 0 : 맨끝 자리 수는 전산시스템으로 오류를 검증하기 위해 부여되는 검증번호
		    // bizID는 숫자만 10자리로 해서 문자열로 넘긴다.

            // b1 === 000, num[1] === "00" / num[2] == "0XXXX" 일경우 해외업체
            if(b1 === "000" && b2 === "00" && b3.startsWith("0")) {
                $("input:checkbox[name=companyType]").prop('checked', false);
                $("input:checkbox[name=companyType]").prop('disabled', true);
                $("input:checkbox[name=companyForegin]").prop('checked', true);
                return true;
            }
            $("input:checkbox[name=companyType]").prop('disabled', false);
            $("input:checkbox[name=companyForegin]").prop('checked', false);
		    var checkID = new Array(1, 3, 7, 1, 3, 7, 1, 3, 5, 1); 
		    var tmpBizID, i, chkSum=0, c2, remander; 
		    var bizID = b1+b2+b3; 
		 
		    if ($.trim(bizID)=="") return false;
		    for (i=0; i<=7; i++) chkSum += checkID[i] * bizID.charAt(i); 
		    c2 = "0" + (checkID[8] * bizID.charAt(8)); 
		    c2 = c2.substring(c2.length - 2, c2.length); 
		    chkSum += Math.floor(c2.charAt(0)) + Math.floor(c2.charAt(1)); 
		    remander = (10 - (chkSum % 10)) % 10 ; 
		 
		    if (Math.floor(bizID.charAt(9)) == remander) 
		        return true ; // OK! 
		    else
		        return false; 
		}

		
		var userIdCheck = function(_obj){


			if($.trim($("input[name=userId]").val()).length != 12){
                // 12자리가 아닐경우
        		swalInit.fire("사업자 번호 확인","사업자 번호 형식으로 입력해주세요","warning").then(function(){
					setTimeout(function () {
						$("input[name=userId]").focus();
					}, 300);
        		});
				return false;
			} else {
				var csn = $.trim($("input[name=userId]").val());
				if(!/^[0-9]{3}-[0-9]{2}-[0-9]{5}$/.test(csn)) {
                    // 3 2 5 자릿수가 아닐경우 ( ??? )
					swalInit.fire("사업자 번호 확인", "사업자 번호 형식으로 입력해주세요", "warning");
					$("input[name=userId]").focus();
					return false;
				}				
			}

			var num = $.trim($("input[name=userId]").val()).split("-");
			
			// if(!BizNoChk(num[0],num[1],num[2])){
			// 	swalInit.fire("사업자 번호 확인", "사업자 번호가 유효하지 않습니다", "warning");
			// 	return false;
			// }
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/sign/register/id/check.do",
		        dataType : "json",
		        data : {
		        	mnId	:	mnId	,
		        	userId : $("input[name=userId]").val()
		        },
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
            		$.unloadingUI();
	            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
	            },
	            success : function(_data){
            		$.unloadingUI();
	            	if(_data.data.userCnt > 0){
	            		swalInit.fire("사업자 번호 중복","입력하신 사업자 번호는 사용이 불가능합니다.","warning").then(function(){
		            		$("input[name=idCheck]").val(false);
		            		focusIn($("input[name=userId]"));
	            		});
	            	}else{
	            		swalInit.fire("사업자 번호","입력하신 사업자 번호는 사용이 가능합니다.","info").then(function(){
		            		$("input[name=idCheck]").val(true);
		            		focusIn($("input[name=ceo]"));
	            		});
	            	}
	            }
	        });
		};

		
		var ins = function(_obj){

			if(!$("input[name=oathAgreeYn]").prop("checked")){
				swalInit.fire("윤리경영 실천 서약서", "윤리경영 실천 서약서에 동의 체크 후 진행 해주세요", "info");
				return false;
			}
			
			if(!$("input[name=policyAgreeYn]").prop("checked")){
				swalInit.fire("개인정보 처리방침", "개인정보 처리방침에 동의 체크 후 진행 해주세요", "info");
				return false;
			}
			
			if($.validateTextLength("input[name=companyKor]")){
				return false;
			}

			if($.trim($("input[name=userId]").val()).length != 12){
        		swalInit.fire("사업자 번호 확인","사업자 번호 형식으로 입력해주세요","warning").then(function(){
					setTimeout(function () {
						$("input[name=userId]").focus();
					}, 300);
        		});
				return false;
			}else{
				var csn = $.trim($("input[name=userId]").val());
				if(!/^[0-9]{3}-[0-9]{2}-[0-9]{5}$/.test(csn)) {
					swalInit.fire("사업자 번호 확인", "사업자 번호 형식으로 입력해주세요", "warning");
					$("input[name=userId]").focus();
					return false;
				}
			}

            if($.trim($("input[name=userId]").val()).startsWith("000-00-0")) {
                if(!$("input:checkbox[name=companyForegin]").is('checked') || $("input:checkbox[name=companyType]").is(":checked")) {
                    swalInit.fire("국외업체", '국외업체는 업체종류 "국외"만 선택가능합니다.', "warning")
                    $("input:checkbox[name=companyType]").prop('checked', false);
                    $("input:checkbox[name=companyType]").prop('disabled', true);
                    $("input:checkbox[name=companyForegin]").prop('checked', true);
                }
            }
			
			if(!eval($.trim($("input[name=idCheck]").val()))){
				swalInit.fire("사업자 번호 확인", "사업자 번호를 중복 체크해주세요", "warning");
				$("input[name=userId]").focus();
				return false;
			}

			if($.validateTextLength("input[name=ceo]")){
				return false;
			}
			
			if($.validateTextLength("input[name=passwd]")){
				return false;
			}

			if($.validateTextLength("input[name=passwdRe]")){
				return false;
			}

			if($.cmmnRegex($("input[name=passwd]"), globalRegexPasswd, "<spring:message code="validate.member.register.message.passwd" />")){
				return false;
			}

			if($.validateTextCompare("input[name=passwd]", "input[name=passwdRe]")){
				return false;
			}

			if(!$("input[name=companyForegin]").prop("checked")){
				if($("input[name=companyType]:checked").length == 0){
					swalInit.fire("업체 종류 및 국외 선택", "업체 종류 및 국외를 선택 해주세요","warning");
					return false;
				}
			}
			
			if($.validateTextLength("input[name=paymentBank]")){
				return false;
			}

			if($.validateTextLength("input[name=paymentDepositor]")){
				return false;
			}

			if($.validateTextLength("input[name=paymentNumber]")){
				return false;
			}

			if($("ul#fileCompany").find("li").length == 0){
				swalInit.fire("사업자 등록증 사본", "사업자 등록증 사본을 첨부해주세요","warning");
				return false;
			}
			
			if(!$('#companyForegin').is(':checked') && $("ul#fileBank").find("li").length == 0){
				swalInit.fire("통장 사본", "통장 사본을 첨부해주세요","warning");
				return false;
			}

			if($.validateTextLength("input[name=tel]")){
				return false;
			}

			if($.validateTextLength("input[name=email]")){
				return false;
			}

			if($.cmmnRegex($("input[name=email]"), globalRegexEmail, "<spring:message code="validate.cmmn.regex.email.message" />")){
				return false;
			}
			
			if(!$('#companyForegin').is(':checked') && $.validateTextLength("input[name=post]")){
				return false;
			}

			if(!$('#companyForegin').is(':checked') && ($.validateTextLength("input[name=address]"))){
				return false;
			}

            if($.validateTextLength("input[name=refName]")){
                return false;
            }

            if($.validateTextLength("input[name=refEmail]")){
                return false;
            }

			/**
			* 여기서 부터는 담당자 정보
			**/
			
			if($.validateTextLength("input[name=userName]")){
				return false;
			}

			if($.validateTextLength("input[name=managerEmail]")){
				return false;
			}

			if($.cmmnRegex($("input[name=managerEmail]"), globalRegexEmail, "<spring:message code="validate.cmmn.regex.email.message" />")){
				return false;
			}
			
			if($.validateTextLength("input[name=duty]")){
				return false;
			}

			if($.validateTextLength("input[name=task]")){
				return false;
			}

			if($.validateTextLength("input[name=managerTel]")){
				return false;
			}

			if($.validateTextLength("input[name=hp]")){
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

					$.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/sign/register/ins.do",
                        dataType : "json",
                        data : $("#frm1,#frm2").serialize(),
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
                                swalInit.fire("가입 완료","협력업체 등록이 완료되었습니다.<br/>로그인하신 후 실적 정보를 입력하여 협력업체 요청 바랍니다.","success").then(function(){
                                    document.location = "/sign/loginForm.do";
                                });
                            }else{
                                swalInit.fire("<spring:message code="validate.cmmn.error.ins.default.title" />","<spring:message code="validate.cmmn.error.ins.default.message" />","warning")
                            }
                        }
                    });
				}
			});
		};
		
		/******************************************
		**** event
		******************************************/
        // companyForegin 체크박스 이벤트 처리
        $('#companyForegin').on('change', function() {
            if ($(this).is(':checked')) {
                $('#fileUploadRow').hide();
                $('#postSearchRow').hide();
                $('#addressRow').hide();
                $('#addressModRow').attr('class', 'col-md-3 pe-md-1 pb-md-0 pb-2');
                $('#addressModLabel').text("주소");
                $('#addressModInput').attr("placeholder", "주소");
            } else {
                $('#fileUploadRow').show();
                $('#postSearchRow').show();
                $('#addressRow').show();
                $('#addressModRow').attr('class', 'col-md-4 ps-md-0 pb-md-0 pb-0');
                $('#addressModLabel').text("나머지 주소");
                $('#addressModInput').attr("placeholder", "나머지 주소");
            }
        });

        // companyType 체크박스 이벤트 처리
        $('input[name="companyType"]').on('change', function() {
            $('#fileUploadRow').show();
            $('#postSearchRow').show();
            $('#addressRow').show();
            $('#addressModRow').attr('class', 'col-md-4 ps-md-0 pb-md-0 pb-0');
            $('#addressModLabel').text("나머지 주소");
            $('#addressModInput').attr("placeholder", "나머지 주소");
        });

		$("button[name=ins]").on("click", function(){
			ins($(this));			
		});

		$("input[name=companyType]").on("click", function(){
			if($(this).prop("checked") == true){
				$("input[name=companyForegin]").prop("checked", false);
			}		
		});

		$("input[name=companyForegin]").on("click", function(){
			if($(this).prop("checked") == true){
				$("input[name=companyType]").prop("checked", false);
			}
		});

		$("input[name=userId]").on("keyup", function(){
			$("input[name=idCheck]").val(false);
		});

		$("button[name=idCheck]").on("click", function(){
			userIdCheck($(this));
		});
		
		$("#filesCompany").on("click", function(){
			if($("ul#fileCompany").find("li").length > 0){
				swalInit.fire("사업자 등록증 사본 업로드", "파일 한개만 업로드 가능합니다. 파일 삭제 후 업로드 해주세요","warning");
				return false;
			}
		});
		
		
		$("#filesBank").on("click", function(){
			if($("ul#fileBank").find("li").length > 0){
				swalInit.fire("통장 사본 업로드", "파일 한개만 업로드 가능합니다. 파일 삭제 후 업로드 해주세요","warning");
				return false;
			}
		});
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("input[name=userId]").mask('000-00-00000');
            $("input[name=cssn]").mask('000000-0000000');
		};
		
		init();

        /******************************************
         * 추천인 검색
         ******************************************/
        // 추천인 모달 열기
        $(document).on("click", "button[name=refereeIdCheck]", function () {
            $("#frmReferee")[0].reset();
            $("#frmReferee input[name=pageIndex]").val("1");
            $("#frmReferee").find("#tableInfo").empty();
            refereeSearch();
            $("#modal-referee").modal("show");
        });

        // 전역 페이징 처리
        $(document).on("click", ".pagination .ajax-link", function () {
            if ($("#modal-referee").css("display") === "block") {
                $("#frmReferee input[name=pageIndex]").val($(this).attr("data-page"));
                refereeSearch();
            }
        });

        // 검색 실행
        var refereeSearch = function () {
            const url = "/popup/referee/manager/lst.do";
            $("#frmReferee").find("#tableInfo").load(url, $("#frmReferee").serialize());
        };

        // 검색 실행 버튼 클릭
        $(document).on("click", "#frmReferee button[name=search]", function () {
            $("#frmReferee input[name=pageIndex]").val("1");
            refereeSearch();
        });

        // 검색 인풋 엔터키 입력
        $(document).on("keypress", "#frmReferee input[name=schKeyValue]", function (e) {
            if (e.keyCode == 13) {
                $("#frmReferee input[name=pageIndex]").val("1");
                refereeSearch();
            }
        });

        // 추천인 선택 이벤트 처리
        $(document).on("click", "#frmReferee #select-le", function () {
            $("#frm1").find("input[name=refUno]").val($(this).find("input[name=uno]").val());
            $("#frm1").find("input[name=refName]").val($(this).find("[name=userName]").text());
            $("#frm1").find("input[name=refEmail]").val($(this).find("input[name=email]").val());
            $("#modal-referee").modal("hide");
        });
	});
</script>
<style type="text/css">
    #register-guide {
        &:hover {
            color: black !important;
            border: 3px solid #c8c8c8 !important;
        }
    }
</style>