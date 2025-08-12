<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>
	$(document).ready(function(){
		/******************************************
		**** function
		******************************************/
		var companyManagerCheck = function(){
        	if($("input[name=companyManagerCheck]").val() == "N"){
				swalInit.fire("영업담당자","영업담당자 1명은 필수입니다.","warning");
        	}
		};

		
		/******************************************
		**** event
		******************************************/
		$("button[name=approvalCancelRequest]").on("click", function(){
            const refUno = Number('${userSel.refUno}' || 0);
            const approval = '${userSel.approval}' || '';
            let title;
            if (refUno > 0) {
                if(approval === '06'){
                    title = "승인 요청 취소하시겠습니까?\n현재 추천인 승인 요청 상태입니다.";
                }else{
                    title = "승인 요청 취소하시겠습니까?\n현재 최종 승인 요청 상태입니다.";
                }
            } else {
                title = "승인 요청 취소하시겠습니까?";
            }
			swalInit.fire({
				title: title,
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "전송",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {

					$.loadingUI();
					$.ajax({
			            type : "post",
			            url : "/mypage/company/approval/cancel/upd.do",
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
			            		swalInit.fire("승인 취소 요청","승인 취소 요청하였습니다.","success").then(function(){
									document.location.reload();
			            		});
			            	}else{
			            		swalInit.fire("승인 요청 실패","상태값 확인 후 다시 취소 요청하세요","warning").then(function(){
									document.location.reload();
			            		});
			            	}
			            }
			        });

				}
			});

		});
		
		$("button[name=approvalRequest]").on("click", function(){
			if($("input[name=companyManagerCheck]").val() == "Y"){
                const approval = '${userSel.approval}' || '';
                let title;
                if(approval === '05' || approval === '07'){
                    title = "승인 요청 하시겠습니까?\n추천인이 승인 후 담당자가 최종승인을 하게 됩니다.";
                }else{
                    title = "승인 요청 하시겠습니까?";
                }
                swalInit.fire({
					// title: "승인 요청 하시겠습니까?",
                    title: title,
					icon: 'warning',
					showCancelButton: true,
					allowOutsideClick: false,
					confirmButtonColor: '#3085d6',
					cancelButtonColor: '#d33',
					confirmButtonText: "전송",
					cancelButtonText: "취소"
				}).then(function(result){
					if (result.value) {

						$.loadingUI();
						$.ajax({
				            type : "post",
				            url : "/mypage/company/approval/upd.do",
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
				            		swalInit.fire("승인 요청","승인 요청하였습니다.","success").then(function(){
										document.location.reload();
				            		});
				            	}else{
									$.validateError("#frm1", _data);
				            	}
				            }
				        });

					}
				});
				
			}else{
				swalInit.fire("영업담당자","영업담당자 1명은 필수입니다. 영업담당자 지정 후 요청하세요","warning");
			}
		});

        // 윤리경영 실천 서약서 동의 처리
        $("button[name=ethical-save]").on("click", function () {
            const userKey = $("#frmEthical input[name=userKey]").val();
            const mnId = $("#frmEthical input[name=mnId]").val();

            if (!userKey) {
                swalInit.fire("오류", "사용자 정보가 유효하지 않습니다.", "error");
                return;
            }

            swalInit.fire({
                title: "윤리경영 실천 서약서에 동의하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                confirmButtonText: "동의",
                cancelButtonText: "취소"
            }).then(function(result) {
                if (result.value) {
                    $.loadingUI();

                    $.ajax({
                        type: "post",
                        url: "/mypage/company/ethical/oath/agree.do",
                        dataType: "json",
                        data: { userKey: userKey, mnId: mnId },
                        beforeSend: function(xhr) {
                            xhr.setRequestHeader(csrfHedaer, csrf);
                        },
                        success: function(res) {
                            $.unloadingUI();
                            if (res.result === "success") {
                                swalInit.fire("동의 완료", "윤리경영 실천 서약서에 동의하였습니다.", "success").then(function() {
                                    location.reload();
                                });
                            } else {
                                swalInit.fire("처리 실패", "서약서 동의 처리 중 오류가 발생했습니다.", "error");
                            }
                        },
                        error: function() {
                            $.unloadingUI();
                            swalInit.fire("에러", "서버 오류가 발생했습니다.", "error");
                        }
                    });
                }
            });
        });

        // 개인정보 방침 동의 처리
        $("button[name=privacy-save]").on("click", function () {
            const userKey = $("#frmPrivacy input[name=userKey]").val();
            const mnId = $("#frmPrivacy input[name=mnId]").val();

            if (!userKey) {
                swalInit.fire("오류", "사용자 정보가 유효하지 않습니다.", "error");
                return;
            }

            swalInit.fire({
                title: "개인정보 취급 및 처리방침에 동의하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                confirmButtonText: "동의",
                cancelButtonText: "취소"
            }).then(function(result) {
                if (result.value) {
                    $.loadingUI();

                    $.ajax({
                        type: "post",
                        url: "/mypage/company/privacy/policy/agree.do",
                        dataType: "json",
                        data: { userKey: userKey, mnId: mnId },
                        beforeSend: function(xhr) {
                            xhr.setRequestHeader(csrfHedaer, csrf);
                        },
                        success: function(res) {
                            $.unloadingUI();
                            if (res.result === "success") {
                                swalInit.fire("동의 완료", "개인정보 취급 및 처리방침에 동의하였습니다.", "success").then(function() {
                                    location.reload();
                                });
                            } else {
                                swalInit.fire("처리 실패", "개인정보 취급 및 처리방침 동의 처리 중 오류가 발생했습니다.", "error");
                            }
                        },
                        error: function() {
                            $.unloadingUI();
                            swalInit.fire("에러", "서버 오류가 발생했습니다.", "error");
                        }
                    });
                }
            });
        });
		
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
            // 윤리경영 동의 여부, 개인정보 방침 동의 여부 확인
            const ethicalAgreeYn = "${sessionScope.userEthicalAgree != null ? sessionScope.userEthicalAgree : 'false'}";
            const privacyAgreeYn = "${sessionScope.userPrivacyAgree != null ? sessionScope.userPrivacyAgree : 'false'}";

            // 윤리경영 미동의 시 모달 우선 표시
            if (!ethicalAgreeYn || ethicalAgreeYn === "false" || ethicalAgreeYn === "N") {
                $('#modal-ethical-agree').modal('show');

            // 개인정보 방침 미동의 시 모달 표시
            } else if (!privacyAgreeYn || privacyAgreeYn === "false" || privacyAgreeYn === "N") {
                $('#modal-privacy-agree').modal('show');
            }

			companyManagerCheck();
		};

		init();

	});

</script>