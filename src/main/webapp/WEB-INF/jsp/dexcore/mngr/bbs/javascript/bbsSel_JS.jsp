<%@ page contentType="text/html; charset=utf-8" %>
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<link rel="stylesheet" href="/css/common.css" type="text/css">

<script>
	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/
		var bbsDel = function(_obj){

			swalInit.fire({
				title				: "선택하신 게시물을 삭제 하시겠습니까?",
				icon: 'warning',
				showCancelButton	: true,
				allowOutsideClick	: false,
				confirmButtonColor	: "#3085d6",
				cancelButtonColor	: "#d33",
				confirmButtonText	: "삭제",
				cancelButtonText	: "취소"
			}).then(function(result){
				if (result.value) {

					$.loadingUI();			
					$.ajax({
			            type : "post",
			            url : "/bbs/del.do",
				        data : {
				        	mnId	:	mnId,
				        	tbl		:	$("#frm1").find("input[name=tbl]").val()	,
				        	code	:	$("#frm1").find("input[name=code]").val()
				        },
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
			            		swalInit.fire("삭제 완료","정상적으로 삭제했습니다.","success").then(function(){
					            	document.location = "/bbs/lst.do?tbl="+$("#frm1").find("input[name=tbl]").val()+"&mnId="+mnId;
			            		});
			            	}else{
			            		swalInit.fire("삭제 실패!","삭제 실패했습니다","error")
			            	}
			            }
			        });

				}
			});

		};

		/******************************************
		**** event
		******************************************/
		$("button[name=btnBbsDel]").on("click", function(){
			bbsDel($(this));
		});
	
	});

</script>

