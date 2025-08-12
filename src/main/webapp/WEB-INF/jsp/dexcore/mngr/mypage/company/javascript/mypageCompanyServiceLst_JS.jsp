<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>

<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/rowspanizer/jquery.rowspanizer.js"></script>
<script src="/js/cmmns/validate.js"></script>

<%----%>
<link rel="stylesheet" href="/js/plugin/jstree-3.3.16/dist/themes/default/style.min.css" />
<script src="/js/plugin/jstree-3.3.16/dist/jstree.min.js"></script>
<%----%>

<script>
	$(document).ready(function(){
        /******************************************
		**** function
		******************************************/
		var reg = function(_obj){
			$("#frm1")[0].reset();
			$("#modal-service").modal("show");
		};

		var edit = function(_obj){

			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/mypage/company/service/sel.do",
		        dataType : "json",
		        data : {
		        	mnId	:	mnId,
		        	code	:	$(_obj).parent().find("input[name=code]").val()
		        },
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
	            error : function(){
            		$.unloadingUI();
	            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
	            },
	            success : function(_data){
	        		$.unloadingUI();
	            	$("#frm1").find("input[name=code]").val($(_obj).parent().find("input[name=code]").val());
	            	$("#frm1").find("input[name=ctgrId]").val(_data.ctgrId);
	            	$("#frm1").find("input[name=ctgrNm]").val($(_obj).parent().parent().find("input[name=ctgrNm]").val());
	            	$("#frm1").find("input[name=manpower]").val(_data.manpower);
	            	$("#frm1").find("input[name=certified]").val(_data.certified);
	            	$("#frm1").find("input[name=equipment]").val(_data.equipment);
	            	$("#frm1").find("input[name=dateOfEstablishment]").val(_data.dateOfEstablishment);
	            	$("#frm1").find("textarea[name=note]").val(_data.note);
	            	$("#modal-service").modal("show");
	            }
	        });
		};

		var save = function(_obj){
			
			if(
				$.trim($("#frm1").find("input[name=ctgrNm]").val()) == "" &&
				$.trim($("#frm1").find("input[name=manpower]").val()) == "" &&
				$.trim($("#frm1").find("input[name=certified]").val()) == "" &&
				$.trim($("#frm1").find("input[name=equipment]").val()) == "" &&
				$.trim($("#frm1").find("input[name=dateOfEstablishment]").val()) == "" &&
				$.trim($("#frm1").find("textarea[name=note]").val()) == ""){
				swalInit.fire("데이터 입력 확인","최소한 입력 항목에서 한개 이상 입력해주세요","warning");
				return false;					
			}
				
			var server = "/mypage/company/service/save.do";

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
			            url : server,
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
			            		swalInit.fire("<spring:message code="validate.cmmn.success.save.default.title" />","<spring:message code="validate.cmmn.success.save.default.message" />","success").then(function(){
					            	document.location.reload();
			            		});
			            	}else{
								$.validateError("#frm1", _data, "#modal-service");
			            	}
			            }
			        });

				}else{
					$("#modal-service").modal("show");
				}
			});
		};

		var del = function(_obj){
			
			swalInit.fire({
				title: "선택하신 분류를 삭제 하시겠습니까?",
				icon: 'warning',
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: '#3085d6',
				cancelButtonColor: '#d33',
				confirmButtonText: "삭제",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {

					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/mypage/company/service/del.do",
				        data : {
				        	mnId	:	mnId,
				        	code	:	$(_obj).parent().find("input[name=code]").val()
				        },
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
			            		swalInit.fire("삭제완료","정상적으로 삭제했습니다.","success").then(function(){
					            	document.location.reload();
			            		});
			            	}else{
				            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
			            	}
			            }
			        });

				}
			});
		};

		/******************************************
		**** event
		******************************************/
		$("button[name=reg]").on("click", function(){
			reg($(this));
		});
		
		$("button[name=edit]").on("click", function(){
			edit($(this));
		});
	
		$("button[name=save]").on("click", function(){
			save($(this));
		});

		$("button[name=del]").on("click", function(){
			del($(this));
		});

        $('#handling-hierarchy').on('select_node.jstree', function (event, data) {
            $('#handling-hierarchy').jstree("toggle_node", data.node.id);
            if(data.node.data.isleaf) {
                $("input[id=selected-item-id]").val(data.node.id)
                $("input[id=selected-item-nm]").val(data.node.text)
            } else {
                $("input[id=selected-item-id],input[id=selected-item-nm]").val("")
            }
            $("#frm3").find("button[name=itemSelect]").attr("disabled", !data.node.data.isleaf || data.node.data.depth != 4)
        })

		$("button[name=ctgrIdSearch]").on("click", function(){
            $.ajax({
                type : "get",
                url : `/mypage/company/handling/item/lst.do`,
                data : {mnId, ctgrCd: 'srv'},
                beforeSend : function(_xhr){
                    _xhr.setRequestHeader(csrfHedaer, csrf);
                },
                error : function(){
                    $.unloadingUI();
                    swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
                },
                success : function (res) {
                    const dataList = res.data

                    $('#handling-hierarchy').jstree({
                        'core': {
                            "multiple": false,
                            "data": dataList.map((root) => ({
                                "id": root.ctgrId,
                                "text": root.ctgrNm,
                                "state": {
                                    "opened": true,
                                },
                                "data": {
                                    isleaf: root.isLeaf === 1,
                                    depth: root.lvl
                                },
                                "children": root.childList?.map((child1) => ({
                                    "id": child1.ctgrId,
                                    "text": child1.ctgrNm,
                                    "data": {
                                        isleaf: child1.isLeaf === 1,
                                        depth: child1.lvl,
                                    },
                                    "children": child1.childList?.map((child2) => ({
                                        "id": child2.ctgrId,
                                        "text": child2.ctgrNm,
                                        "data": {
                                            isleaf: child2.isLeaf === 1,
                                            depth: child2.lvl
                                        },
                                        "children": child2.childList?.map((child3) => ({
                                            "id": child3.ctgrId,
                                            "text": child3.ctgrNm,
                                            "data": {
                                                isleaf: child3.isLeaf === 1,
                                                depth: child3.lvl
                                            },
                                        }))
                                    }))
                                }))

                            })),
                        },
                        'plugins': ['contextmenu', 'search'],
                        "search": {
                            "case_sensitive": false
                        }
                    })

                    // 검색 이벤트
                    $("#item-search-input").keydown(function(e) {
                        if(e.key === 'Enter') {
                            var searchString = $(this).val();
                            $('#handling-hierarchy').jstree('search', searchString);
                        }
                    })
                    $("#item-search-input").keyup(function(e) {
                        var matchedElements = $('.jstree-search')

                        if(matchedElements.length > 0) {
                            if(!!matchedElements) {
                                matchedElements[0].scrollIntoView({
                                    behavior: "smooth",
                                    block: "center",
                                    inline: "nearest"
                                });
                            }
                        }
                    })
                }
            });

			$("#modal-service").modal("hide");
			$("#modal-item").modal("show");
		});

		$("button[name=itemSelect]").on("click", function(){
            if(!($("input[id=selected-item-id]").val() === "" || $("input[id=selected-item-nm]").val() === "")) {
                $("#frm1").find("input[name=ctgrId]").val($("input[id=selected-item-id]").val())
                $("#frm1").find("input[name=ctgrNm]").val($("input[id=selected-item-nm]").val())

                $("#modal-item").modal("hide");
                $("#modal-service").modal("show");
            }
		});
		
		$("button[name=itemSelectClose]").on("click", function(){
			$("#modal-item").modal("hide");
			$("#modal-service").modal("show");
		});
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("input[name=dateOfEstablishment]").mask('0000-00-00');
			$(".table-item").find("tbody").rowspanizer({columns: [0,1,2]});
			
			$("#frm1 input[name=dateOfEstablishment]").datepicker({
				language: 'ko',
                todayButton: new Date(),
                clearButton: new Date(),
				autoClose: true
			});
			
			$("#frm1 button[name=calendar]").on("click", function(){
				if($(this).hasClass("dateOfEstablishment")){
					$("#frm1 input[name=dateOfEstablishment]").focus();
				}
			});		

			$(".datepicker").css("z-index","10000");

		};

		init();

	});

</script>