<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/summernote-0.8.18/summernote-lite.css" rel="stylesheet">
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/summernote-0.8.18/summernote-lite.js"></script>
<script src="/js/plugin/summernote-0.8.18/lang/summernote-ko-KR.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script type="text/javascript">

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var upd = function(_obj){

			if($.validateTextLength("input[name=title]")){
				return false;
			}

			if($.validateTextLength("input[name=userName]")){
				return false;
			}

			swalInit.fire({
				title: "입력하신 정보로 저장을 하시겠습니까?",
				icon: "warning",
				showCancelButton: true,
				allowOutsideClick: false,
				confirmButtonColor: "#3085d6",
				cancelButtonColor: "#d33",
				confirmButtonText: "저장",
				cancelButtonText: "취소"
			}).then(function(result){
				if (result.value) {
		
					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/bbs/upd.do",
				        dataType : "json",
				        data : $("#frm1").serialize(),
				        beforeSend : function(_xhr){
				    		_xhr.setRequestHeader(csrfHedaer, csrf);
				    	},
			            error : function(){
			        		$.unloadingUI();
			            	swalInit.fire("오류 발생","서버 요청 도중 오류가 발생했습니다!!!","error");
			            },
			            success : function(_data){
			        		$.unloadingUI();
			            	if(_data.result == "success"){
			            		swalInit.fire("저장완료","정상적으로 저장했습니다.","success").then(function(){
					            	document.location = "/bbs/sel.do?tbl="+$("#frm1").find("input[name=tbl]").val()+"&code="+$("#frm1").find("input[name=code]").val()+"&mnId="+mnId;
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
		$("button[name=upd]").on("click", function(){
			upd($(this));
		});

		$("input[name=files]").on("click", function(){
			if($("ul.file-upload-list").find("li").length > 0){
        		swalInit.fire("파일 업로드","파일 한개만 업로드 가능합니다. 기존 파일은 삭제 후 업로드 해주세요","warning");
				return false;
			}
		});

		/******************************************
		**** init
		******************************************/
		var init = function(){
			$("textarea[name=detail]").summernote({
				tabsize: 2,
				height: 300
			});

			$(".note-editor").addClass("mb-0").addClass("shadow-none");
			$(".note-toolbar").addClass("px-2").addClass("pb-1");

			focusIn("#frm1 input[name=title]");
		};

		init();
		
	});

</script>

