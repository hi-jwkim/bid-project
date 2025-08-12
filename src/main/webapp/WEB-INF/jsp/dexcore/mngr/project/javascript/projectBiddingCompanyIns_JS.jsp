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

    $(document).ready(function() {

        /******************************************
        **** function
        ******************************************/

        var estimateRequest = function(_obj){

            if($.validateTextLength("input[name=bidMoney]")){
                return false;
            }

            if($("ul#files1").find("li").length == 0){
                swalInit.fire("견적서", "견적서를 첨부해주세요","warning");
                return false;
            }

            if($("input[name=bidTbeYn]:checked").val() == "Y"){
                if($.trim($("#frm3").find("input[name=estimateOrder]").val()) == ""){
                    if($("ul#files2").find("li").length == 0){
                        swalInit.fire("견적서", "금액이 없는 견적서(unprice)를 첨부해주세요","warning");
                        return false;
                    }
                }
            }

            var title = "";

            <c:choose>
                <c:when test="${projectBidSel.bidState eq 'FE'}">title = "최종견적";</c:when>
                <c:when test="${projectBidSel.bidState eq 'RE'}">title = "재견적";</c:when>
                <c:otherwise>title = "견적";</c:otherwise>
            </c:choose>

            swalInit.fire({
                title: title + " 금액 : "+ $("#frm3 input[name=bidMoney]").val(),
                html: title+"서를 제출하시겠습니까?<br/>"+title+"서 제출 후에는 수정이 불가능합니다!",
                icon: "warning",
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    $("input[name=bidMoney]").unmask();

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/estimate/ins.do",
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
                                swalInit.fire("견적서 제출 완료","정상적으로 견적서 제출을 완료했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                            $("input[name=bidMoney]").mask('0,000,000,000,000', {reverse: true});
                        }
                    });

                }
            });

        };

        /******************************************
        **** event
        ******************************************/
        $("button[name=estimateRequest]").on("click", function(){
            estimateRequest($(this));
        });

        $("button[name=close]").on("click", function(){
            $("#modal-estimate").modal("hide");
        });

        // 견적서 제출 시 영업담당자 선택 이벤트
        $("#cno-manager-list").on("change", function(e) {
            $(document).find('#frm3').find("input[name=cnoManagerCode]").val(e.target.value)
        })

        // 낙찰된 업체일경우 축하 모달
        if($(document).find('input[name=successBidCheck]').val() === 'Y') {
            $('#congratulation-modal').modal('show')
        }

        /******************************************
        **** init
        ******************************************/
        var init = function(){
            $("input[name=bidMoney]").mask('0,000,000,000,000', {reverse: true});
        };

        init();


    });

</script>


 
