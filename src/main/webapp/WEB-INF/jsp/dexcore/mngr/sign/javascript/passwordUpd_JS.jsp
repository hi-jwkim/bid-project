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
    $(document).ready(function(){
        $("#passwordInfo").css('color', 'red');
        $("#passwordEmail").css('color', '#777');

        $("button[name=idCheck]").on("click", function(){
            userIdCheck($(this));
        });

        $("button[name=codeCheck]").on("click", function(){
            certiCodeCheck($(this));
        });

        $("button[name=ins]").on("click", function(){
            ins($(this));
        });

        // 사업자번호 체크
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
                        swalInit.fire("등록된 사업자 번호","등록된 담당자 메일로 인증번호를 전송합니다.","info").then(function(){
                            $("input[name=idCheck]").val(true);
                            $('input[name="certiCode"]').prop('disabled', false);
                            $('button[name="codeCheck"]').prop('disabled', false);
                            sendMail();
                        });
                    }else{
                        swalInit.fire("등록되지 않은 사업자 번호","입력하신 사업자 번호는 등록이 되지 않은 번호 입니다.","warning").then(function(){
                            $("input[name=idCheck]").val(false);
                        });
                    }
                }
            });
        };

        // 메일전송
        var sendMail = function(_obj) {
            $.loadingUI();
            $.ajax({
                type : "post",
                url : "/sign/password/mail.do",
                dataType : "json",
                data : {userId:$("input[name=userId]").val()},
                beforeSend : function(_xhr){
                    _xhr.setRequestHeader(csrfHedaer, csrf);
                },
                error : function(){
                    $.unloadingUI();
                    swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                },
                success : function(_data){
                    $.unloadingUI();
                    if(_data.data.result){
                        swalInit.fire("메일 전송 성공","메일로 받은 인증번호를 입력해주시기 바랍니다.","info").then(function(){
                        });
                    }else{
                        swalInit.fire("메일 전송 실패","모든 담당자 또는 일부 담당자에게 메일 전송을 실패하였습니다.","warning").then(function(){
                        });
                    }

                    var mailLst = _data.data.mailLst;
                    if (mailLst.length > 0) {
                        var container = $("#passwordEmail");
                        container.empty();

                        container.append('<div class="ms-1 fs-sm">전송된 이메일</div>');

                        $.each(mailLst, function(index, email) {
                            container.append('<div class="ms-2 fs-sm">' + email + '</div>');
                        });
                    }
                }
            });
        }

        // 인증 코드 체크
        var certiCodeCheck = function(_obj) {
            $.loadingUI();
            $.ajax({
                type : "post",
                url : "/sign/password/codeChek.do",
                dataType : "json",
                data : {
                    code:$("input[name=certiCode]").val(),
                    userId:$("input[name=userId]").val()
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
                    if(_data.data.result){
                        swalInit.fire("인증 성공","변경하실 비밀번호를 입력해주세요.","info").then(function(){
                            $("input[name=codeCheck]").val(true);
                            $('input[name="passwd"]').prop('disabled', false);
                            $('input[name="passwdRe"]').prop('disabled', false);
                        });
                    }else{
                        swalInit.fire("인증 실패","인증번호를 확인해주세요.","warning").then(function(){
                        });
                    }

                }
            });
        }

        var ins = function(_obj){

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
                        url : "/sign/password/upd.do",
                        dataType : "json",
                        data : {
                            passwd:$("input[name=passwd]").val(),
                            userId:$("input[name=userId]").val()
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
                            if(_data.data.result){
                                swalInit.fire("변경 완료","비밀번호 변경이 완료되었습니다.","success").then(function(){
                                    document.location = "/sign/loginForm.do";
                                });
                            }else{
                                swalInit.fire("<spring:message code="validate.cmmn.error.ins.default.title" />","<spring:message code="validate.cmmn.error.ins.default.message" />","warning")
                            }
                        }
                    });
                }
            });
        }

        var init = function(){
            $("input[name=userId]").mask('000-00-00000');
            $("input[name=cssn]").mask('000000-0000000');
        };
        init();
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