<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/regex.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>

<script type="text/javascript">
	
	$(document).ready(function(){
        // 국외업체일경우 disable 처리
        if($('input[name=userId]').val().startsWith("000-00-0")) {
            $('input:checkbox[name=companyType]').prop('disabled', true)
        }
		/******************************************
		**** function
		******************************************/
		var upd = function(_obj){

			if($.validateTextLength("input[name=companyKor]")){
				return false;
			}

			if($.validateTextLength("input[name=ceo]")){
				return false;
			}
			
			if(!$("input[name=companyForegin]").prop("checked")){
				if($("input[name=companyType]:checked").length == 0){
					swalInit.fire("업체 종류 및 국외 선택", "업체 종류 및 국외를 선택 해주세요","warning");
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

			if(!$('#companyForegin').is(':checked') && $.validateTextLength("input[name=address]")){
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
			            url : "/mypage/company/upd.do",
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
			            		swalInit.fire("<spring:message code="validate.cmmn.success.upd.default.title" />","<spring:message code="validate.cmmn.success.upd.default.message" />","success").then(function(){
					            	document.location = "/mypage/company/info.do?mnId="+mnId;
			            		});
			            	}else{
			            		swalInit.fire("<spring:message code="validate.cmmn.error.upd.default.title" />","<spring:message code="validate.cmmn.error.upd.default.message" />","warning")
			            	}
			            }
			        });
		
				}
			});
		};

		/******************************************
		**** event
		******************************************/
        if($('#companyForegin').is(':checked')){
            $('#fileUploadRow').hide();
            $('#postSearchRow').hide();
            $('#addressRow').hide();
            $('#addressModRow').attr('class', 'col-md-3 pe-md-1 pb-md-0 pb-2');
            $('#addressModLabel').text("주소");
            $('#addressModInput').attr("placeholder", "주소");
        }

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

		$("button[name=upd]").on("click", function(){
			upd($(this));			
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
		
	});
	
</script>