<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/summernote-0.8.18/summernote-lite.css" rel="stylesheet">
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/summernote-0.8.18/summernote-lite.js"></script>
<script src="/js/plugin/summernote-0.8.18/lang/summernote-ko-KR.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>

$(document).ready(function(){

	/******************************************
	**** function
	******************************************/
	var ins = function(_obj){

		if($.validateTextLength("input[name=title]")){
			return false;
		}

		if($.validateTextLength("input[name=userName]")){
			return false;
		}

		swalInit.fire({
			title: "<spring:message code="validate.cmmn.confirm.save.default.title" />",
			icon: 'warning',
			showCancelButton: true,
			allowOutsideClick: false,
			confirmButtonColor: '#3085d6',
			cancelButtonColor: '#d33'
		}).then(function(result){
			if (result.value) {
	
				//$.listSet("#frm1", "fileList", "tagFileTempSn:fileTempSn,tagFileSn:fileSn");

				$.loadingUI();			
				$.ajax({
		            type : "post",
		            url : "/bbs/ins.do",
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
				            	document.location = "/bbs/lst.do?tbl="+$("#frm1").find("input[name=tbl]").val()+"&mnId="+mnId;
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
	$("button[name=ins]").on("click", function(){
		ins($(this));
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
			lang: 'ko-KR',
			tabsize: 2,
			height: 300,
			toolbar: [
		          ['style', ['style']],
		          ['font', ['bold', 'underline', 'clear']],
		          ['color', ['color']],
		          ['para', ['ul', 'ol', 'paragraph']],
		          ['table', ['table']],
		          ['insert', ['link', 'picture', 'video']],
		          ['view', ['codeview', 'help']]
			]				
		});

		$(".note-editor").addClass("mb-0").addClass("shadow-none");
		$(".note-toolbar").addClass("px-2").addClass("pb-1");
		
		focusIn("#frm1 input[name=title]");
	};
	
	init();
	
});

</script>