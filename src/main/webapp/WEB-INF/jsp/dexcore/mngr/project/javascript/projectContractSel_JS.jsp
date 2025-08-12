<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>
<%@ taglib uri="http://www.springframework.org/security/tags"	prefix="sec" %>
<sec:authentication var="user" property="principal" />

<c:set var="companyYn"	value="N" />
<c:if test="${not empty user.getUserInfoVO().arrUserRole}">
	<c:forEach items="${user.getUserInfoVO().arrUserRole}" var="item" varStatus="status">
		<c:if test="${item eq 'COMPANY'}">
			<c:set var="companyYn"	value="Y" />
		</c:if>
	</c:forEach>
</c:if>

<script src="/js/cmmns/validate.js"></script>
<script src="/js/nxts/nxts.min.js"></script>
<script src="/js/nxts/nxtspki_config.js"></script>
<script src="/js/nxts/nxtspki.js"></script>
<!-- <script src="../js/demo.js"></script> -->

<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var resMidCode = 0;
		var resMidErrorMsg = "";

		var gen_signatureClear_callback = function(res) {
			// 오류 처리의 끝
			if (res.code == 0) {
            	swalInit.fire("", "인증서 암호가 틀립니다. 다시 확인하시기 바랍니다.", "error");
				//alert("!!error code = " + resMidCode + ", message = " + resMidErrorMsg);
			} else {
				// 메모리 정리 실패시 오류 표현 여부 확인 필요
				swalInit.fire("전자서명 오류","전자서명 오류가 발생했습니다. 구매담당자에게 문의주시기 바랍니다.","warning");
				//alert("!!error code = " + res.code + ", message = " + res.errorMessage);
			}
		}

		function callGenSignatureClear() {
			var options = {};

			nxTSPKI.genSignatureClear(options, gen_signatureClear_callback);
		}	

		var callGenSignatureRunAndClear = function(cert) {

			///var form = new FormData(document.getElementById("frm1"));

			$.ajax({
				//url : "FileUpload.jsp", //컨트롤러 URL 
				type : "post",
				url : "/project/contract/file/upload.do", //컨트롤러 URL 
				//data : form,
				dataType : "json",
				data : $("#frm1").serialize(),
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
				//processData : false,
				//contentType : false,
				error : function(data) {
					alert("ERROR_MSG : " + data.ERROR_MSG);
				},
				success : function(data) {
					var options = {};
					var dataType = 104; // Base64Encoding 된 Hash 값임을 지정
					$("#hashVal").val(data.hashVal);
					$("#contentHashStr").val(data.contentHashStr);
					$("#authAttrStr").val(data.authAttrStr);
					$("#seq").val(data.seq);

					// 인증서를 보내고 받은 받은 Base64Encoding 된 Hash 값을 받는다.
					// dataType, data 설정 필수
					nxTSPKI.genSignatureRunAndClear(dataType, data.hashVal, options, gen_signatureRunAndClear_callback);
				}
			});
		}

		var gen_signatureStart_callback = function(res) {
			if(res.code == 0) {
				$("#signCert").val(res.data.certInfo.cert);
				callGenSignatureRunAndClear(res.data.certInfo.cert);
			} else {
				// 인증서 선택시 오류 발생할 경우, 메모리 정리를 위해 필수로 호출 필요.
				resMidCode = res.code;
				resMidErrorMsg = res.errorMessage;
				callGenSignatureClear();
			}
		}

		var genSignatureTest = function() {
//			$("#signCertInfo").empty();
			$("#signatureStr").val("");
			$("#signCert").val("");

			//openweb 전용 신원확인 포함 기능
			var options = {};
			var ssn = $("#ssn").val();
			if (ssn != "")
				options.ssn = ssn;

			nxTSPKI.genSignatureStart(options, gen_signatureStart_callback);
		}

		var gen_signatureRunAndClear_callback = function(res) {

			if (res.code == 0) {
				$("#signatureStr").val(res.data.signature);
				$.ajax({
					//url : "FileUpload.jsp", //컨트롤러 URL 
					type : "post",
					url : "/project/contract/digital/sign.do", //컨트롤러 URL 
					//data : form,
					dataType : "json",
					data : $("#sendData").serialize(),
			        beforeSend : function(_xhr){
			    		_xhr.setRequestHeader(csrfHedaer, csrf);
			    	},
					//processData : false,
					//contentType : false,
					error : function(data) {
						alert("ERROR_MSG : " + data.ERROR_MSG);
					},
					success : function(_data) {
						if(_data.result == "error"){
							if(_data.message =="DigitalSignedException"){
								swalInit.fire("전자서명 오류","전자서명이 완료된 파일입니다. 구매담당자에게 문의주시기 바랍니다.","warning");
							}else{
								swalInit.fire("전자서명 오류","전자서명 오류","warning");
							}
						}else{
		            		swalInit.fire("전자서명","전자서명이 정상적으로 처리되었습니다.","success").then(function(){
		            			if($("#frm1").find("select[name=revenueStamp]").val() == "Y"){
		            				document.location.reload();
		            			}else{
		            				document.location = "/project/contract/lst.do?mnId=df78789b-c34c-48a8-b0f1-dc7f90f28b77";
		            			}
		            		});
						}

					}
				});				
				
			} else {
				$.ajax({
					type: 'post',
					url: "/project/contract/digital/error.do",
					dataType : 'json',
					data: {
						mnId,
						code : res.code,
						msg : JSON.stringify(res.errorMessage),
						userId : $('#frm1').find("input[name=userId]").val(),
						projectNo: $('#frm1').find("input[name=projectNo]").val(),
						contractNo: $('#frm1').find("input[name=contractNo]").val()
					},
					beforeSend : function (_xhr) {
						_xhr.setRequestHeader(csrfHedaer, csrf);
					},
				})

				swalInit.fire("전자서명 오류", "전자서명 오류가 발생하였습니다. 구매담당자에게 문의주시기 바랍니다. ( 오류코드 - " + res.code + " )" ,"warning");
			}
		}
		
		
		var revenueStampPurchase = function(_obj){
		    var popup = window.open('${targetUrl}', '팝업', 'width=700px,height=800px,scrollbars=yes');
		    if(!popup) {
				alert('팝업 차단을 해제해주세요');
			}else {
				popup.focus();
			}
		};
		
		var revenueStampPurchaseCheck = function(_obj){
			var popup = window.open("/project/contract/revenuestamp/purchase/check.do?mnId="+mnId+"&projectNo=${param.projectNo}&contractNo=${param.contractNo}&issueContractNo=${contractNo}&issueContractAmount=${contractAmount}&issueContractTitle=${contractTitle}&issueContractDate=${contractDate}", '팝업', 'width=700px,height=800px,scrollbars=yes');
		    if(!popup) {
				alert('팝업 차단을 해제해주세요');
			}else {
				popup.focus();
			}

		};

		// 계약 취소
		var contractCancel = function (_obj) {

			let returnString = $("#frm2").find("input[name=contractState]").val() == "C" ? "취소" : "복원";


			swalInit.fire({
				title: "해당 계약을 " + returnString + "하시겠습니까?",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "예",
				cancelButtonText: "아니오"
			}).then(function(result){
				if (result.value) {
					$.ajax({
						type : "post",
						url : "/project/contract/cancel/upd.do",
						dataType : "json",
						data : $("#frm2").serialize(),
						beforeSend : function(_xhr){
							_xhr.setRequestHeader(csrfHedaer, csrf);
						},
						error : function(){
							swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
						},
						success : function(_data){
							if(_data.result == "success"){
								swalInit.fire("계약 " + returnString,"정상적으로 계약을" + returnString + "하였습니다.","success").then(function(){
									document.location.reload();
								});
							}
						}
					})
				}
			});
		}
		
		/******************************************
		**** event
		******************************************/
		$("button[name=digitalSign]").on("click", function(){
			genSignatureTest();
		});
		
		$("button[name=revenueStampPurchase]").on("click", function(){
			revenueStampPurchase();
		});
		
		$("button[name=revenueStampPurchaseCheck]").on("click", function(){
			revenueStampPurchaseCheck();
		});

		$("button[name=contractCancel]").on("click", function () {
			contractCancel();
		})
		
		/******************************************
		**** init
		******************************************/

		<c:if test="${companyYn eq 'Y'}">
			var init = function(){
				nxTSPKI.onInit(function() {
					//nxTSPKI.init 함수 완료 후 실행해야 하는 함수나 기능 작성 위치
					//alert("Init 완료");
				});
				nxTSPKI.init(true);
			};
			init();
		</c:if>
		
	});

</script>