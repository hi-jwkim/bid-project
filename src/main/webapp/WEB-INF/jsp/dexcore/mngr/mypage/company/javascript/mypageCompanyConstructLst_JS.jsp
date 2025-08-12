<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="/js/plugin/rowspanizer/jquery.rowspanizer.js"></script>

<link rel="stylesheet" href="/js/plugin/jstree-3.3.16/dist/themes/default/style.min.css" />
<script src="/js/plugin/jstree-3.3.16/dist/jstree.min.js"></script>

<script>
	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var reg = function(_obj){
			$("#frm1")[0].reset();
			$("input[name=files]").show();	// 추가
			$("ul.file-upload-list").hide().find("li").remove();	// 추가
			$("#modal-construct").modal("show");
		};

		var edit = function(_obj){
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/mypage/company/construct/sel.do",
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
	            	$("#frm1").find("input[name=ctgrId]").val(_data.sel1.ctgrId);
	            	$("#frm1").find("input[name=ctgrNm]").val($(_obj).parent().parent().find("input[name=ctgrNm]").val());
	            	$("#frm1").find("input[name=certified]").val(_data.sel1.certified);
	            	$("#frm1").find("input[name=majorClient]").val(_data.sel1.majorClient);
	            	$("#frm1").find("textarea[name=constructResult]").val(_data.sel1.constructResult);

	        		if(_data.fileLst.length > 0){
	        			$("input[name=files]").hide();	// 추가
	        			$("ul.file-upload-list").css("display","").empty();
		    			for(var i=0;i<_data.fileLst.length;i++){
				    		var html = "";
				    		html += "<li class=\"list-group-item d-flex justify-content-between align-items-center px-2 py-2\">";
				    		html += "<input type=\"hidden\" name=\"arrTempFileSn\" value=\""+_data.fileLst[i].fileSn+"\">";
				    		html += "<input type=\"hidden\" name=\"arrFileSn\" value=\""+_data.fileLst[i].fileSn+"\">";
				    		html += "<input type=\"hidden\" name=\"arrTitle\" value=\" \">";
				    		html += "<input type=\"hidden\" name=\"arrNote\" value=\" \">";
							html += "<span>"+_data.fileLst[i].lfile+"</span>";
				    		html += "	<a class=\"trash\" style=\"cursor:pointer\">";
							html += "		<i class=\"icon-bin trash text-danger\"></i>";
							html += "	</a>";
				    		html += "</li>";
				    		$("ul.file-upload-list").append(html);
		    			}	
	        		}else{
	        			$("input[name=files]").show();	// 추가
	        			$("ul.file-upload-list").css("display","none");	        			
	        		}
	            	$("#modal-construct").modal("show");
	            }
	        });
		};

		var save = function(_obj){
			
			if(
				$.trim($("#frm1").find("input[name=ctgrNm]").val()) == "" &&
				$.trim($("#frm1").find("input[name=certified]").val()) == "" &&
				$.trim($("#frm1").find("input[name=majorClient]").val()) == "" &&
				$.trim($("#frm1").find("textarea[name=constructResult]").val()) == "" &&
				$(".file-upload-list").find("li").length == 0 &&
				$.trim($("#frm1").find("textarea[name=note]").val()) == ""){
				swalInit.fire("데이터 입력 확인","최소한 입력 항목에서 한개 이상 입력해주세요","warning");
				return false;					
			}
			
			var server = "/mypage/company/construct/save.do";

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
								$.validateError("#frm1", _data, "#modal-construct");
			            	}
			            }
			        });

				}else{
					$("#modal-construct").modal("show");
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
			            url : "/mypage/company/construct/del.do",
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

        $("button[name=close]").on("click", function () {
            $('#handling-hierarchy')
                .jstree("deselect_all")
                .jstree("close_all")
                .jstree("clear_search")
                .jstree("open_node", function(a,b,c) {
                })
            $('.modal-body').find("input[id=item-search-input]").val("")
            $('.modal-body').find("input[id=selected-item-id]").val("")
            $('.modal-body').find("input[id=selected-item-nm]").val("")
        })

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
                data : {mnId, ctgrCd: 'cns'},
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
                                        depth: child1.lvl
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

			$("#modal-construct").modal("hide");
			$("#modal-item").modal("show");
		});

        $("button[name=itemSelect]").on("click", function(){
            if(!($("input[id=selected-item-id]").val() === "" || $("input[id=selected-item-nm]").val() === "")) {
                $("#frm1").find("input[name=ctgrId]").val($("input[id=selected-item-id]").val())
                $("#frm1").find("input[name=ctgrNm]").val($("input[id=selected-item-nm]").val())

                $("#modal-item").modal("hide");
                $("#modal-construct").modal("show");
            }
        });

        $("button[name=itemSelectClose]").on("click", function(){
            $("#modal-item").modal("hide");
            $("#modal-construct").modal("show");
        });
		
		$("input[name=files]").on("click", function(){
			if($("ul.file-upload-list").find("li").length > 0){
    			$("#modal-construct").modal("hide");
        		swalInit.fire("공사지명원 파일 업로드","파일 한개만 업로드 가능합니다. 기존 파일은 삭제 후 업로드 해주세요","warning").then(function(){
        			$("#modal-construct").modal("show");
        		});
				return false;
			}
		});
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			$(".table-item").find("tbody").rowspanizer({columns: [0,1,2]});
		};

		init();

	});

</script>