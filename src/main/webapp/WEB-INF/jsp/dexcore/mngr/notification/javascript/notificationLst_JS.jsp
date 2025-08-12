<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/cmmns/validate.js"></script>
<script>

	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/

		var notification = function(_obj){

			$.loadingUI();			
			$.ajax({
	            type : "post",
	            url : "/notification/sel.do",
		        dataType : "json",
		        data : {
		        	mnId	:	mnId,
		        	notiId	:	$(_obj).parent().find("input[name=notiId]").val()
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
	        		if(_data.notificationCnt == 0){
	        			$("ul li.nav-item").find(".notification-count").text("");
	        		}else{
		        		$("ul li.nav-item").find(".notification-count").text(_data.notificationCnt);
	        		}
	        		$(_obj).parent().find(".isRead").text("읽음");
                    $(_obj).parent().find(".fw-bold").removeClass("fw-bold")
	        		$("#modal-notification").find(".message").text("").html(_data.message);
	        		$("#modal-notification").modal("show");
	            }
	        });

		};
		
		/******************************************
		**** event
		******************************************/
		$("#notiTable").find(".notification").on("click", function(){
			notification($(this));
		});

        $('#set-read-all').on('click', function () {
            alert('read-all')
        })

        $('#frm1').on('submit', function () {
            let schKeyValue = $('#frm1').find('input[name=schKeyValue]').val();
            document.location = "/notification/lst.do?mnId=" + mnId + (!schKeyValue ? "" : "&schKeyValue=" + schKeyValue);
        })

        // 검색 input 내 제거버튼
        $('#frm1').find('input[name=schKeyValue]').val().length > 0 ?
            $('button[id=search-keyword-clear]').show()
            : $('button[id=search-keyword-clear]').hide()

        $('#frm1').find('input[name=schKeyValue]').on('propertychange change keyup paste input', function () {
            $('#frm1').find('input[name=schKeyValue]').val().length > 0 ?
                $('button[id=search-keyword-clear]').show()
                : $('button[id=search-keyword-clear]').hide()
        })

        $('#frm1').find('button[id=search-keyword-clear]').on('click', function () {
            $(this).parent().find('input[name=schKeyValue]').val("")
            $(this).parent().submit();
        })
	});

</script>