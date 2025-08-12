<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/air-datepicker/css/datepicker.min.css" rel="stylesheet" type="text/css">
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/air-datepicker/js/datepicker.min.js"></script>
<script src="/js/plugin/air-datepicker/js/i18n/datepicker.ko.js"></script>
<script src="/js/plugin/touch-table-row-sorter/RowSorter.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-containsi@0.1.0/jquery-containsi.min.js"></script>

<script>
    /** 화면 첫 진입 or 새로고침시 모드 트리노드 오픈 상태로 변경 **/
    var navType = performance.getEntriesByType("navigation")[0]?.type || "navigate";
    if(navType === "reload" || navType === "navigate"){
        localStorage.removeItem("closedPaths");
    }

	$(document).ready(function(){
		/******************************************
		**** function
		******************************************/
		var reg = function(_obj){
            if($('input[id=item-lvl]').val() != "4") {
                $("#frm1").find("input[name=ctgrNm]").val("");
                $("#frm1").find("input[name=ctgrId]").val("");
                $("#frm1").find("input[name=ctgrUpId]").val($("#frm2").find("input[name=ctgrUpId]").val());
                $("#modal-item").modal("show");
            }
		};

		var edit = function(_obj){
			
			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/cmmn/handling/item/sel.do",
		        dataType : "json",
		        data : {
		        	mnId	:	mnId,
		        	ctgrId	:	$(_obj).parent().find("input[name=ctgrId]").val()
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
	            	$("#frm1").find("input[name=ctgrId]").val(_data.ctgrId);
	            	$("#frm1").find("input[name=ctgrUpId]").val(_data.ctgrUpId);
	            	$("#frm1").find("input[name=ctgrNm]").val(_data.ctgrNm);
	            	$("#frm1").find("input[name=manpower]").val(_data.manpower);
	            	$("#frm1").find("input[name=certified]").val(_data.certified);
	            	$("#frm1").find("input[name=equipment]").val(_data.equipment);
	            	$("#frm1").find("input[name=dateOfEstablishment]").val(_data.dateOfEstablishment);
	            	$("#frm1").find("textarea[name=note]").val(_data.note);
	            	$("#modal-item").modal("show");
	            	focusIn("#frm1 input[name=ctgrNm]");
	            }
	        });
		};

		var save = function(_obj){

			if($.validateTextLength("#frm1 input[name=ctgrNm]")){
				return false;
			}

			var server = "/cmmn/handling/item/ins.do";
			// key 값이 있냐에 따라 ins, upd 처리
			if($("form#frm1").find("input[name=ctgrId]").val() != ""){
				server = "/cmmn/handling/item/upd.do";
			}
			
			swalInit.fire({
				title: "<spring:message code="validate.cmmn.confirm.save.default.title" />",
				text: '저장시 현재 화면은 초기화 됩니다.',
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
                            $("#modal-item").modal("hide");
			            	if(_data.result == "success"){
			            		swalInit.fire("<spring:message code="validate.cmmn.success.save.default.title" />","<spring:message code="validate.cmmn.success.save.default.message" />","success").then(function(){
			            			// document.location.reload();
                                    var ctgrUpId = $("#ctgrUpId").val();
                                    dataLoad(ctgrUpId);
                                    treeDataLoad();
			            		});
			            	}else{
								$.validateError("#frm1", _data, "#modal-item");
			            	}
			            }
			        });

				}else{
					$("#modal-item").modal("show");
				}
			});

		};

		var del = function(_obj){
			
			swalInit.fire({
				title: "선택하신 분류를 삭제 하시겠습니까?",
				text: '삭제시 현재 화면은 초기화 됩니다.',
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
			            url : "/cmmn/handling/item/del.do",
				        data : {
				        	mnId	:	mnId,
				        	ctgrId	:	$(_obj).parent().find("input[name=ctgrId]").val()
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
			            			// document.location.reload();
                                    var ctgrUpId = $("#ctgrUpId").val();
                                    dataLoad(ctgrUpId);
                                    treeDataLoad();
			            		});
			            	}else{
				            	swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
			            	}
			            }
			        });

				}
			});

		};

		var updOrders = function(){
			
			$("#table-ctgr").find("tbody tr").each(function(index){ 
				$(this).find("input[name=arrOrders]").val(index+1);
				$(this).find(".ordersNumber").text(index+1);
			});			

			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/cmmn/handling/item/orders/upd.do",
		        data : $("#frm2").serialize(),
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
                        swalInit.fire("수정완료","정상적으로 수정했습니다.","success").then(function(){
                            // document.location.reload();
                            var ctgrUpId = $("#ctgrUpId").val();
                            dataLoad(ctgrUpId);
                            treeDataLoad();
                        });
                    }else{
                        swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
                    }
	            }
	        });
		};
		
		var ordersEdit = function(_obj){
            if($('input[id=item-lvl]').val() == "4") {
                return;
            }
			if($("#table-ctgr tbody tr td").hasClass("no-ctgr")){
				swalInit.fire("순서 변경 불가","등록되어 있는 분류가 없습니다","info");
			}else{
				if($("#table-ctgr tbody tr").length <= 1){
					swalInit.fire("순서 변경 불가","분류가 2개 이상일 경우에만 순서 변경이 가능합니다","info");
				}else{
					
					if($("#table-ctgr").find(".orders").hasClass("display-none")){

						swalInit.fire("순서 편집","순서 편집 완료 이후 화면이 초기화 됩니다.","info");

						$(_obj).text("순서 편집 완료");
						$("#table-ctgr").find(".orders").removeClass("display-none");
					}else{

						
						swalInit.fire({
							title: "순서 편집",
							text: '순서 편집을 완료하시겠습니까?',
							icon: 'warning',
							showCancelButton: true,
							allowOutsideClick: false,
							confirmButtonColor: '#3085d6',
							cancelButtonColor: '#d33',
							confirmButtonText: "종료",
							cancelButtonText: "취소"
						}).then(function(result){
							if (result.value) {
								document.location.reload();
							}
						});
						
					}
				}
			}
		};
		

		var ctgrSearchResult = function(_obj){
			if($.trim($("#formSearch input[name=ctgrNm]").val()) == 0){
				$(".search_result").hide();
				$(".search_result").find(".result").text("");
			}else{
				$(".search_result").show();
			}
		};
		
		var ctgrSearch = function(_obj){

			$("#ctgrTable .text").each(function() {
				$(this).parent().find("span.ctgr").removeClass("bg-dark").removeClass("text-white").removeClass("rounded").removeClass("py-1").removeClass("px-2");
			});
			$("#ctgrTable .move").attr("data-number","").hide();

			ctgrSearchResult(_obj);

			if($.trim($("#formSearch input[name=ctgrNm]").val()) == 0){
	    		return false;
			}
			
			treeInit();
			
			var searchText = $.trim($("#formSearch input[name=ctgrNm]").val());
			var searchTextRegex = new RegExp(searchText, "gi"); 
			
			var matches = $("#ctgrTable .text:containsi(" + searchText + ")");
			var changeText = "<span class='bg-dark py-1 px-2 rounded text-white'>"+searchText+"</span>";
			
	
			$("#ctgrTable").find("tbody tr a.text").each(function(){
				$(this).text($.trim($(this).text()));
			});
	
			$(matches).each(function(index, text){

				var inputString = $.trim($(this).text());
				var searchString = searchText;

				// 대소문자 구분 없이 검색하는 정규식 패턴 생성
				var regexPattern = new RegExp(searchString, 'gi');

				// 문자열에서 검색 패턴과 일치하는 부분을 찾아서 원본 데이터와 검색된 값을 출력
				var matches = inputString.match(regexPattern);
				
				$(this).parent().find("span.ctgr").addClass("bg-dark").addClass("text-white").addClass("rounded").addClass("py-1").addClass("px-2");
				$(this).parent().next().attr("data-number", index);
				$(this).parent().next().show();
			});

			$(".search_result").find(".result").text("총 " + matches.length + "개");

			ctgrSearchMove($(this), 0);
			
			ctgrSearchResult(_obj);
		};

		var ctgrSearchMove = function(_obj, _num){

			var searchText = $.trim($("#formSearch input[name=ctgrNm]").val());
			var firstMatchElement = $("#ctgrTable .text:containsi(" + searchText + ")");

			if (firstMatchElement.length > 0) {
				
				if(_num < 0 || firstMatchElement.length === _num){
					return false;
				}

				firstMatchElement[_num].scrollIntoView({
			        behavior: "smooth", // 스크롤 부드럽게 이동하도록 설정할 수 있음
			        block: "start", // 엘리먼트의 시작 부분으로 스크롤을 이동
			        inline: "nearest" // 엘리먼트를 화면 내에서 가능한 한 가까운 위치로 스크롤
			    });
			}
		}		
		

		var treeInit = function(_path){
			
			var patternString1 = "^"+_path+"-(?:\\d+)$";
			if(_path == undefined){
				patternString1 = "^(?:\\d+)$";
			}
			
			var pt = new RegExp(patternString1);
			$("#ctgrTable").find("tr[data-ctgr]").filter(function(tr) {
				if(pt.test($(this).attr("data-ctgr"))){
					$(this).show();
					if(!$(this).find("i").hasClass("icon-folder-empty")){
						// 하위 폴더가 있을 경우
						$(this).find("i").removeClass("icon-folder-empty").addClass("icon-folder-minus4");
						treeInit($(this).attr("data-ctgr"));
					}
				}
			});
		};
		
		var treeOpenClose = function(_path){
			var patternString1 = "^"+_path+"-(?:\\d+)$";
			var pt = new RegExp(patternString1);
			$("#ctgrTable").find("tr[data-ctgr]").filter(function(tr) {
				if(pt.test($(this).attr("data-ctgr"))){
					$(this).show();
					if(!$(this).find("i").hasClass("icon-folder-empty")){
						// 하위 폴더가 있을 경우
						if($(this).find("i").hasClass("icon-folder-minus4")){
							// 폴더가 클로즈 상태
							treeOpenClose($(this).attr("data-ctgr"));
						}
					}
				}
			});
		};
		
		/******************************************
		**** event
		******************************************/
		$("button[name=reg]").on("click", function(){
			reg($(this));
		});

		$(document).on("click", "button[name=edit]", function(){
			edit($(this));
		});
	
		$(document).on("click", "button[name=save]", function(){
			save($(this));
		});

		$(document).on("click", "button[name=del]", function(){
			del($(this));
		});
		
		$("button[name=ordersEdit]").on("click", function(){
			ordersEdit($(this));
		});

		$("#formSearch button[name=btnSearch]").on("click", function(){
			ctgrSearch($(this));
		});

		$("#formSearch").on("submit", function(){
			ctgrSearch($(this));
		});
		
		$("#ctgrTable .textMoveUp").on("click", function(){
			var num = parseInt($(this).parent().attr("data-number"));
			ctgrSearchMove($(this), num-1);
		});
		
		$("#ctgrTable .textMoveDn").on("click", function(){
			var num = parseInt($(this).parent().attr("data-number"));
			ctgrSearchMove($(this), num+1);
		});

        // 부모 요소(ctgrTable)에 이벤트 위임
        $("#ctgrTable").on("click", ".icon-folder", function(){
            var path = $(this).parent().parent().parent().parent().attr("data-ctgr");

            // localStorage에 저장된 상태 가져오기
            var closedPaths = JSON.parse(localStorage.getItem("closedPaths") || "[]");

            if($(this).hasClass("icon-folder-minus4")){
                // 폴더 닫기
                $("#ctgrTable").find("tr[data-ctgr^='"+path+"-']").hide();
                $(this).removeClass("icon-folder-minus4").addClass("icon-folder-plus4");

                // 닫힌 path 추가
                if (!closedPaths.includes(path)) {
                    closedPaths.push(path);
                }

            }else{
                // 폴더 열기
                treeOpenClose(path);
                $(this).removeClass("icon-folder-plus4").addClass("icon-folder-minus4");

                // 열려있으면 closedPaths에서 삭제
                closedPaths = closedPaths.filter(p => p !== path);
            }

            // 변경된 상태 localStorage에 저장
            localStorage.setItem("closedPaths", JSON.stringify(closedPaths));
        });


        // 저장된 닫힌 path 들을 찾아서 폴더를 닫음
        var restoreClosedPaths = function(){
            var closedPaths = JSON.parse(localStorage.getItem("closedPaths") || "[]");

            closedPaths.forEach(function(path){
                var icon = $("#ctgrTable").find("tr[data-ctgr='"+path+"']").find(".icon-folder");
                if(icon.hasClass("icon-folder-minus4")){
                    icon.click(); // 폴더 닫기
                }
            });
        };

        // 취급항목 목차 조회
		var dataLoad = function(_ctgrUpId){
			var url = "/cmmn/handling/item/lst.do?viewType=none&ctgrUpId="+_ctgrUpId+"&mnId="+mnId;

			$.loadingUI();
			$("#dataList").load(url, function(){
				setTimeout(function(){
					$.unloadingUI()
				,1000});
				
		        RowSorter("#table-ctgr", {
		            handler: 'i.icon-move',
		            stickFirstRow: true,
		            stickLastRow: false,
		            onDragStart: function(tbody, row, index) {
		            },
		            onDrop: function(tbody, row, new_index, old_index) {
		                updOrders();
		            }
		        });
			});
		};

        // 취급항목 트리 목차 조회
        var treeDataLoad = function(){
            var url = "/cmmn/handling/item/tree/lst.do?viewType=none&mnId="+mnId;

            $.loadingUI();
            $("#ctgrTable tbody").load(url, function(){
                setTimeout(function(){
                    $.unloadingUI()
                        ,1000});
                restoreClosedPaths();
            });
        };

		$(document).on("click", ".handleItem", function(){
			var ctgrUpId = $(this).parent().find("input[name=ctgrUpId]").val();
            getItemLvl(ctgrUpId)
			dataLoad(ctgrUpId);
		});
		
		/******************************************
		**** init
		******************************************/
		var init = function(){
			dataLoad("");
		};

		init();

	});

</script>
<script>
    var getItemLvl = function (_ctgrId) {
        $.ajax({
            type:'get',
            url: '/cmmn/handling/item/lvl.do',
            dataType: "text",
            data: {
                mnId,
                ctgrId: _ctgrId
            },
            beforeSend : function(_xhr){
                _xhr.setRequestHeader(csrfHedaer, csrf);
            },
            error : function(){
                $.unloadingUI();
                swalInit.fire("<spring:message code="validate.cmmn.error.default.title" />","<spring:message code="validate.cmmn.error.default.message" />","error");
            },
            success : function(_res){
                let lvl = JSON.parse(_res).data;

                if(lvl === 4) {
                    $("button[name=reg]").hide();
                    $("button[name=ordersEdit]").hide();
                } else {
                    $("button[name=reg]").show();
                    $("button[name=ordersEdit]").show();
                }
            }
        })
    }
</script>