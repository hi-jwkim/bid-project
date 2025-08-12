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
        var tbeSaveRequest = function(_obj){
            if($("input[name=files]").length != $(".file-upload-list").find("li.list-group-item").length){
                alert("모든 업체 내역에 TBE 평가서를 등록하셔야 합니다.");
                return false;
            }

            swalInit.fire({
                title: "평가 및 결과서를 제출하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    var totalData = $("#frm3").serialize();

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/estimate/result/ins.do",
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
                                swalInit.fire("결과서 제출 완료","정상적으로 결과서 제출을 완료했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });

        };

        var resultRequest = function(_obj){

            if($(_obj).parent().parent().parent().find("ul li").length == 0){
                swalInit.fire("결과서", "결과서를 첨부해주세요","warning");
                return false;
            }

            swalInit.fire({
                title: "결과서를 제출하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    var totalData = $("#frm3").find("input[name=mnId],input[name=projectNo],input[name=bidNo],input[name=bidOrder],input[name=estimateOrder]").serialize() +"&"+ $("#frm3").find("div[data-cno="+$(_obj).parent().find("input[name=cno]").val()+"]").find(":input").serialize();

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/estimate/result/ins.do",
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
                                swalInit.fire("결과서 제출 완료","정상적으로 결과서 제출을 완료했습니다.","success").then(function(){
                                    document.location.reload();
                                });
                            }
                        }
                    });

                }
            });
        };


        var inappropriateYn = function(_obj){

            var title = "부적합";
            if(!$(_obj).prop("checked")){
                title = "부적합 상태를 취소";
            }


            swalInit.fire({
                title: title + " 요청 하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                allowOutsideClick: false,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "저장",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {

                    var totalData = $("#frm3").find("input[name=mnId],input[name=projectNo],input[name=bidNo],input[name=bidOrder]").serialize() +"&"+ $(_obj).parent().find("input[name=cno],input[name=inappropriateYn]").serialize();

                    $.loadingUI();
                    $.ajax({
                        type : "post",
                        url : "/project/bidding/inappropriate/upd.do",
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
                                if($(_obj).val()=="Y"){
                                    swalInit.fire("부적합 변경","부적합을 취소 처리했습니다.","success").then(function(){
                                        document.location.reload();
                                    });
                                }else{
                                    swalInit.fire("부적합 변경","부적합 상태로 처리했습니다.","success").then(function(){
                                        document.location.reload();
                                    });
                                }
                            }
                        }
                    });

                }else{
                    $(_obj).prop("checked", !$(_obj).prop("checked"));
                }
            });

        };

        var fileUploadTrash = function(_obj){

            var obj = _obj;
            swalInit.fire({
                title: "파일을 삭제하시겠습니까?",
                icon: 'warning',
                showCancelButton: true,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: "삭제",
                cancelButtonText: "취소"
            }).then(function(result){
                if (result.value) {
                    if($(obj).parent().find("input[name=arrFileSn]").val() != undefined){
                        $("div.file-delete-list").append("<input type=\"hidden\" name=\"arrDelFileSn\" value=\""+$(obj).parent().find("input[name=arrFileSn]").val()+"\" />");
                    }
                    $(obj).parent().parent().parent().find("input[name=files]").css("display","");
                    $(obj).parent().remove();
                    if($("ul.file-upload-list").find("li").length == 0){
                        $("ul.file-upload-list").css("display","none").hide();
                    }
                }
            });
        };

        /******************************************
        **** event
        ******************************************/
        $("input[name=inappropriateYn]").on("click", function(){
            if($(this).prop("checked")){
                $(this).parent().find("input[name=arrInappropriateYn]").val("Y");
            }else{
                $(this).parent().find("input[name=arrInappropriateYn]").val("N");
            }
        });

        $(document).on("click", ".file-upload-list .file-trash", function(){
            fileUploadTrash($(this));
        });

        $("button[name=tbeSaveRequest]").on("click", function(){
            tbeSaveRequest($(this));
        });


        /******************************************
        **** init
        ******************************************/


    });

</script>


 
