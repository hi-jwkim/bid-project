<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>

<script src="/js/jquery-3.6.1.min.js"></script>

<script>
	$(document).ready(function(){

		/******************************************
		**** function
		******************************************/

        setTimeout(() => {
            // alert('전자수입인지 납부가 완료되었습니다!');
            //opener.location.reload();
            opener.document.location = "/project/contract/sel.do?projectNo=${param.projectNo}&contractNo=${param.contractNo}&mnId=df78789b-c34c-48a8-b0f1-dc7f90f28b77";
            top.close();
        }, 1000)

		
		/******************************************
		**** init
		******************************************/
		
	});
</script>