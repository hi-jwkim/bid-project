<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<link href="/css/snackbar.css" id="stylesheet" rel="stylesheet" type="text/css">

<script>

    $(document).ready(function(){


        /******************************************
        **** function
        ******************************************/
        var feFormRequest = function(_obj){

            <%--
                최종견적 폼과 일반 견적 폼의 form은 다르다.
            --%>
            var form = "#frm3";
            <c:if test="${not empty projectBidSel.estimateOrder}">
                form = "#frm2";
            </c:if>

            if($(form).find("input[name=arrCno]").length == 0){
                swalInit.fire("최종견적 요청", "입찰에 참여한 업체가 존재하지 않습니다.","warning");
                return false;
            };

            if($(form).find("input[name=arrCno]:checked").length == 0){
                swalInit.fire("최종견적 요청", "최종견적을 요청할 업체를 선택해주세요","warning");
                return false;
            }

            $("#frm7")[0].reset();
            $("#modal-final-estimate").modal("show");
        };

        var reFormRequest = function(_obj){
            if($("#frm3").find("button[name=eliminateRequest]").length > 0){
                swalInit.fire("재견적 요청","견적 제외를 하지 않은 내역이 있습니다.","warning");
                return false;
            }

            $("#frm4")[0].reset();
            $("#modal-estimate").modal("show");
        };

        var reRequest = function(){

            if($.validateTextLength("#frm4 input[name=bidEnd]")){
                return false;
            }

            swalInit.fire({
                title: "재견적 요청하시겠습니까?",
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
                        url : "/project/bidding/reestimate/ins.do",
                        dataType : "json",
                        data : $("#frm4").serialize(),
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
                                swalInit.fire("재견적 요청 완료","정상적으로 재견적 요청을했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });

        };

        var leRequest = function(_obj){

            <%--
                업체 견적서 결과서 모두 제출 확인, 제출이 없을 경우 종료 불가
            --%>
            if($("#frm3").find("input[name=cno]").length != $(".le-result").find(".result-list").length){
                swalInit.fire("TBE 종료","견적서를 제출한 모든 업체가 평가 완료되어야 종료가 가능합니다.","warning");
                return false;
            }

            if($("#frm3").find("input[name=estimateException]").length > 0){
                swalInit.fire("TBE 종료","부적합 업체 중에 견적 제외되지 않은 업체가 있습니다.","warning");
                return false;
            }

            if($("#frm3").find("input[name=inappropriateException]").length > 0){
                swalInit.fire("TBE 종료","부적합하지 않은 업체 중에 견적 제외된 업체가 있습니다.","warning");
                return false;
            }

            swalInit.fire({
                title: "TBE 종료 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "종료",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {
                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/le/end/upd.do",
                        dataType : "json",
                        data : $("#frm3").serialize(),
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
                                swalInit.fire("평가 처리","TBE 종료 처리했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }else{
                                swalInit.fire("평가 처리","오류가 발생했습니다.","warning")
                            }
                        }
                    });
                }
            });

        };

        var etRequest = function(_obj){

            <c:if test="${projectBidSel.bidIsWithinRange eq 'Y'}">
                <%--//	입찰 기간 중이며, 지명 입찰 일 경우 업체가 다 참여해야 견적 종료가 가능하다.//--%>
                <c:if test="${projectBidSel.bidType eq '02'}">

                    // 탈락 이외 업체 목록 카운트
                    var cno = "";
                    var participationCnoCount = 0;
                    var nominateCnoCount = $("#frm6").find("input[name=nominateCno]").length;
                    $("#frm6").find("input[name=nominateCno]").each(function(){
                        cno = $(this).val();
                        $("#frm3").find("input[name=submitCno]").each(function(){
                            if(cno == $(this).val()){
                                participationCnoCount++;
                            }
                        });
                    });

                    if(participationCnoCount != nominateCnoCount){
                        swalInit.fire("견적 종료","지명된 업체 전부가 견적서를 제출해야 견적 종료가 가능합니다.","warning");
                        return false;
                    }

                </c:if>
            </c:if>
            <%--//

                지명 업체 일 경우, 견적 참여를 하지 않았기 때문에 탈락 처리를 해야 함

            //--%>
            swalInit.fire({
                title: "견적 종료하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "종료",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/estimate/termination/upd.do",
                        dataType : "json",
                        data : $("#frm4").serialize(),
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
                                swalInit.fire("견적 종료","견적 종료 처리되었습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }else{
                                swalInit.fire("견적 종료","오류가 발생했습니다.","warning")
                            }
                        }
                    });

                }
            });

        };

        // 최종견적 종료
        var ftRequest = function(_obj){


            <c:if test="${projectBidSel.bidIsWithinRange eq 'Y'}">
                <%--//	입찰 기간 중이며, 지명 입찰 일 경우 업체가 다 참여해야 견적 종료가 가능하다.//--%>
                <c:if test="${projectBidSel.bidType eq '02'}">

                    // 탈락 이외 업체 목록 카운트
                    var cno = "";
                    var participationCnoCount = 0;
                    var nominateCnoCount = $("#frm6").find("input[name=nominateCno]").length;
                    $("#frm6").find("input[name=nominateCno]").each(function(){
                        cno = $(this).val();
                        $("#frm2").find("input[name=submitCno]").each(function(){
                            if(cno == $(this).val()){
                                participationCnoCount++;
                            }
                        });
                    });

                    if(participationCnoCount != nominateCnoCount){
                        swalInit.fire("견적 종료","지명된 업체 전부가 견적서를 제출해야 견적 종료가 가능합니다.","warning");
                        return false;
                    }

                </c:if>
            </c:if>


            swalInit.fire({
                title: "최종견적을 종료하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "종료",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/final/estimate/termination/upd.do",
                        dataType : "json",
                        data : $("#frm7").serialize(),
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
                                swalInit.fire("최종견적 종료","최종견적이 종료되었습니다..","success").then(function(){
                                    document.location.reload();
                                });
                            }else{
                                swalInit.fire("최종견적 종료","오류가 발생했습니다.","warning")
                            }
                        }
                    });

                }
            });
        };


        var lbRequest = function(_obj){

            swalInit.fire({
                title: "TBE를 시작 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "시작",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/le/start/upd.do",
                        dataType : "json",
                        data : $("#frm3").serialize(),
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
                                swalInit.fire("TBE 요청","TBE 시작 요청했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }else{
                                swalInit.fire("TBE 요청","오류가 발생했습니다.","warning")
                            }
                        }
                    });

                }
            });

        };

        var submitReqBatchReSend = function(_obj) {
            const projectNo = ${param.projectNo};
            const bidNo = ${param.bidNo};

            swalInit.fire({
                title: "미참여 업체를 대상으로 참여 요청 메일 재발송 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "메일발송",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI()
                    $.ajax({
                        type: 'post',
                        url: '/cmmn/send/mail/batch/BID0203.do',
                        dataType: 'json',
                        data: {
                            mnId,
                            projectNo,
                            bidNo
                        },
                        beforeSend : function(_xhr){
                            _xhr.setRequestHeader(csrfHedaer, csrf);
                        },
                        error : function(){
                            $.unloadingUI();
                            swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                        },
                        success : function(_data) {
                            $.unloadingUI();
                            if(_data.result == "success") {
                                if(_data.data?.length > 0) {
                                    swalInit.fire("메일발송 일부 완료","전송실패 : <br />" + _data.data.join(", <br />") ,"success")
                                } else {
                                    swalInit.fire("메일발송 완료","메일발송이 완료되었습니다.","success")
                                }
                            } else {
                                swalInit.fire("메일발송 오류","오류가 발생하였습니다. 시스템 관리자에게 문의하세요.","warning")
                            }
                        }
                    })
                }
            });
        }

        var submitReqReSend = function(_obj) {
            const projectNo = ${param.projectNo};
            const bidNo = ${param.bidNo};
            const companyKor = _obj.find('input[name=companyKor]').val();
            const cno = _obj.parent().find('input[name=nominateCno]').val();

            swalInit.fire({
                title: companyKor + "에 참여 요청 메일을 재발송 합니다.",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "메일 발송",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI()
                    $.ajax({
                        type: 'post',
                        url: '/cmmn/send/mail/BID0203.do',
                        async: true,
                        dataType: 'json',
                        data: {
                            mnId,
                            projectNo,
                            bidNo,
                            cno,
                        },
                        beforeSend : function(_xhr){
                            _xhr.setRequestHeader(csrfHedaer, csrf);
                        },
                        error : function(){
                            $.unloadingUI();
                            swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                        },
                        success : function(_data) {
                            $.unloadingUI();
                            if(_data.result == "success") {
                                if(!!_data?.data) {
                                    swalInit.fire("전송 실패", _data.data, "warning")
                                } else {
                                    swalInit.fire("메일발송 완료","메일발송이 완료되었습니다.","success")
                                }
                            } else {
                                swalInit.fire("메일발송 오류","오류가 발생하였습니다. 시스템 관리자에게 문의하세요.","warning")
                            }
                        }
                    })
                }
            });
        }

        var companySearch = function(_obj){

            $("#frm5").find("#tableInfo").load("/popup/company/lst.do", $("#frm5").serialize(), function(){
                setTimeout(function () {
                    var obj = $("#frm5").find("#tableInfo tr").find("input[name=cno]")
                    if($(obj).length > 0){
                        for(var i=0;i<$(obj).length;i++){
                            var check = false;
                            for(var j=0;j<$("#frm1 input[name=arrCno]").length;j++){
                                if($(obj[i]).val() == $($("#frm1 input[name=arrCno]")[j]).val()){
                                    check = true;
                                }
                            }
                            if(check){
                                $(obj[i]).prop("disabled", true).prop("checked",true);
                            }


                            var check2= false;
                            for(var j=0;j<$("#frm5").find(".cnoList").find("input[name=tmpCno]").length;j++){
                                if($(obj[i]).val() == $($("#frm5").find(".cnoList").find("input[name=tmpCno]")[j]).val()){
                                    check2 = true;
                                }
                            }
                            if(check2){
                                $(obj[i]).prop("checked",true);
                            }
                        }
                    }
                }, 300);
            });
        };

        var feRequest = function(_obj){


            var form = "#frm3";
            <c:if test="${not empty projectBidSel.estimateOrder}">
                form = "#frm2";
            </c:if>

            if($(form).find("input[name=arrCno]:checked").length == 0){
                swalInit.fire("최종견적 요청", "최종견적을 요청할 업체를 선택해주세요","warning");
                return false;
            }

            if($.validateTextLength("#frm7 input[name=bidEnd]")){
                return false;
            }

            swalInit.fire({
                title: "최종견적을 요청하시겠습니까?",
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
                        url : "/project/bidding/final/estimate/ins.do",
                        dataType : "json",
                        data : $(form).find("input[name=mnId],input[name=projectNo],input[name=bidNo],input[name=bidOrder],input[name=estimateOrder],input[name=arrCno]").serialize()+"&"+$("#frm7").find("input[name=bidEnd]").serialize(),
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
                                swalInit.fire("최종견적","최종견적 요청을했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });
        };

        var eliminateRequest = function(_obj){

            swalInit.fire({
                title: "견적 제외를 시키겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    if($(_obj).hasClass("temp")){
                        $("#frm3").find("input[name=temp]").val("Y");
                    }
                    var totalData = $("#frm3").find("input[name=mnId],input[name=projectNo],input[name=bidNo],input[name=bidOrder],input[name=estimateOrder],input[name=temp]").serialize() +"&"+ $(_obj).parent().find("input[name=cno]").serialize();

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/eliminate/upd.do",
                        dataType : "json",
                        data : totalData,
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
                                swalInit.fire("견적 제외","견적 제외 처리했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });

        };

        var eliminateCancelRequest = function(_obj){

            swalInit.fire({
                title: "견적 제외를 취소하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {
                    if($(_obj).hasClass("temp")){
                        $("#frm3").find("input[name=temp]").val("Y");
                    }
                    var totalData = $("#frm3").find("input[name=mnId],input[name=projectNo],input[name=bidNo],input[name=bidOrder],input[name=estimateOrder],input[name=temp]").serialize() +"&"+ $(_obj).parent().find("input[name=cno]").serialize();
                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/eliminate/cancel/upd.do",
                        dataType : "json",
                        data : totalData,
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
                                swalInit.fire("견적 제외 취소","견적 제외 취소 처리했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });

        };

        var rtRequest = function(_obj){

            swalInit.fire({
                title: "유찰 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "유찰",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/reserved/ticket/upd.do",
                        dataType : "json",
                        data : $("#frm4").serialize(),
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
                                swalInit.fire("유찰 처리","해당 입찰을 유찰처리 하였습니다.","success").then(function(){
                                    document.location = "/project/bidding/lst.do?mnId=349e3b90-4c33-4688-92b4-c83305d02431";
                                });
                            }else{
                                swalInit.fire("유찰 처리","오류가 발생했습니다.","warning")
                            }
                        }
                    });

                }
            });

        };


        var scRequest = function(_obj){

            var form = "#frm3";
            <c:if test="${not empty projectBidSel.estimateOrder}">
                form = "#frm2";
            </c:if>

            if($(form).find("input[name=arrCno]").length == 0){
                swalInit.fire("낙찰 요청", "입찰에 참여한 업체가 존재하지 않아 낙찰 처리할 수 없습니다.","warning");
                return false;
            };

            if($(form).find("input[name=arrCno]:checked").length != 1){
                swalInit.fire("낙찰 처리","낙찰업체는 한 곳만 선정할 수 있습니다.","warning")
                return false;
            }

            if($.trim($("input[name=money]").val()) != ""){
                var bidMoney = $(form).find("input[name=arrCno]:checked").parent().find("input[name=bidMoney]").val();
                var money = $("input[name=money]").val();
                if(parseInt(bidMoney) > parseInt(money)){
                    swalInit.fire("실행 금액","최종 금액이 실행 금액 보다 높아 낙찰이 불가능 합니다.","warning")
                    return false;
                }
            }

            swalInit.fire({
                title: "낙찰업체를 선정 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "낙찰",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/successful/upd.do",
                        dataType : "json",
                        data : $(form).serialize(),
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
                                swalInit.fire("낙찰 처리",$(form).find('input[name=companyKor]').val() + "업체를 낙찰업체로 선정하였습니다.","success").then(function(){
                                    document.location = "/project/bidding/lst.do?mnId=349e3b90-4c33-4688-92b4-c83305d02431";
                                });
                            }else{
                                swalInit.fire("낙찰 처리","오류가 발생했습니다.","warning")
                            }
                        }
                    });

                }
            });
        };


        /******************************************
        **** event
        ******************************************/
        $("button[name=lbRequest]").on("click", function(){
            lbRequest($(this));	// TBE 시작
        });
        $("button[name=leRequest]").on("click", function(){
            leRequest($(this));	// TBE 종료
        });

        $("button[name=scRequest]").on("click", function(){
            scRequest($(this));	// 낙찰
        });

        $("button[name=rtRequest]").on("click", function(){
            rtRequest($(this));	// 유찰
        });

        $("button[name=reFormRequest]").on("click", function(){
            reFormRequest($(this));
        });

        // 견적 요청
        $("button[name=eliminateRequest]").on("click", function(){
            eliminateRequest($(this));
        });

        $("button[name=eliminateCancelRequest]").on("click", function(){
            eliminateCancelRequest($(this));
        });

        $("button[name=reRequest]").on("click", function(){
            reRequest($(this));	// 재견적
        });

        $("button[name=feFormRequest]").on("click", function(){
            feFormRequest($(this));
        });

        $("button[name=feRequest]").on("click", function(){
            feRequest($(this));
        });

        $("button[name=ftRequest]").on("click", function(){
            ftRequest($(this));
        });

        $("button[name=etRequest]").on("click", function(){
            etRequest($(this));
        });

        $("button[name=submitReqBatchReSend]").on("click", function() {
            submitReqBatchReSend($(this))
        })

        $("button[name=submitReqReSend]").on("click", function() {
            submitReqReSend($(this))
        })

        $(document).on("click", ".pagination .ajax-link", function(){
            if($("#modal-company").css("display") == "block"){
                $("#frm5 input[name=pageIndex]").val($(this).attr("data-page"));
                companySearch($(this));
            }
        });

        $("#frm5 button[name=search]").on("click", function(){
            $("#frm5 input[name=pageIndex]").val("1");
            companySearch($(this));
        });

        $("#frm5 input[name=schKeyValue]").on("keypress", function(e){
            if(e.keyCode == 13){
                $("#frm5 input[name=pageIndex]").val("1");
                companySearch($(this));
            }
        });

        $("button[name=addCompanySearch]").on("click", function(){
            $("#frm5")[0].reset();
            $("#frm5").find(".cnoList").empty();
            $("#frm5 input[name=pageIndex]").val("1");
            companySearch($(this));
            $("#modal-company").modal("show");
        });


        $(document).on("click", "#frm5 .ph-trash", function(){
            var cno = $(this).parent().find("input[name=tmpCno]").val();
            $(this).parent().remove();
            $("#frm5").find("#tableInfo").find("input[name=cno][value='"+cno+"']").prop("checked", false);
        });


        $(document).on("click", "#frm5 input[type=checkbox][name=cno]", function(){
            if($(this).prop("checked")){
                var obj = "";
                var html = "";
                obj = $(this);

                var temp = $("#frm5").find(".cnoListTemp");

                $(temp).find(".tmpCnoName").html($(obj).parent().parent().parent().find(".companyId").text()+" - "+$(obj).parent().parent().parent().find(".companyKor").text());
                $(temp).find("input[name=tmpCno]").val($(obj).parent().find("input[name=cno]").val());

                $("#frm5").find(".cnoList").append($(temp).html());


            }else{
                $("#frm5").find(".cnoList").find("input[name=tmpCno][value='"+$(this).val()+"']").parent().remove();
                $(".list-cno").find("input[name=arrCno][value='"+$(this).val()+"']").parent().parent().remove();
            }
        });



        $("#frm5").find("button[name=selected]").on("click", function(){

            if($("#frm5").find(".cnoList").find("input[name=tmpCno]").length == 0){
                swalInit.fire("지명 업체","추가할 업체를 선택해주세요.","warning");
                return false;
            }

            swalInit.fire({
                title: "업체를 추가하시겠습니까?",
                icon: 'warning',
                text: "추가 이후 삭제는 불가능합니다.",
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "추가",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $("#frm5").find("input[name=arrCno]").remove();
                    $("#frm5").find(".cnoList").find("input[name=tmpCno]").each(function(){
                        $("#frm5").append("<input type='hidden' name='arrCno' value='"+$(this).val()+"' />");
                    });

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/compnay/ins.do",
                        dataType : "json",
                        data : $("#frm5").serialize(),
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
                                swalInit.fire("지명 업체","선택하신 업체를 추가하였습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }else{
                                swalInit.fire("<spring:message code="validate.cmmn.error.upd.default.title" />","<spring:message code="validate.cmmn.error.upd.default.message" />","warning")
                            }
                        }
                    });

                }
            });

        });

        $("button[name=cancel]").on("click", function(){
            $("#modal-company").modal("hide");
        });

        $("button[name=giveupReason]").on("click", function(){


            $.loadingUI();
            $.ajax({
                type : "post",
                url : "/project/bidding/cno/giveup/sel.do",
                dataType : "json",
                data : $("#frm5").serialize()+'&cno='+$(this).parent().find("input[name=giveupCno]").val(),
                beforeSend : function(_xhr){
                    _xhr.setRequestHeader(csrfHedaer, csrf);
                },
                error : function(){
                    $.unloadingUI();
                    swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","warning");
                },
                success : function(_data){
                    $.unloadingUI();
                    $("#modal-giveup-reason").find(".reason").text("").text(_data.giveupReason);
                    $("#modal-giveup-reason").modal("show");
                }
            });
        });


        /******************************************
        **** init
        ******************************************/
        var init = function(){
            $("input[name=bidEnd]").mask('0000-00-00');

            $("#frm4 input[name=bidEnd], #frm7 input[name=bidEnd]").datepicker({
                language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
                autoClose: true,
                minDate : new Date()
            });

            $("#frm4 button[name=calendar]").on("click", function(){
                if($(this).hasClass("bidEnd")){
                    $("#frm4 input[name=bidEnd]").focus();
                }
            });

            $("#frm7 button[name=calendar]").on("click", function(){
                if($(this).hasClass("bidEnd")){
                    $("#frm7 input[name=bidEnd]").focus();
                }
            });

            $(".datepicker").css("z-index","10000");

        };

        init();


    });

</script>