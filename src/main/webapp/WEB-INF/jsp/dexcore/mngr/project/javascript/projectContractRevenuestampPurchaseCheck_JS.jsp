<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"		prefix="c" %>

<script src="/js/jquery-3.6.1.min.js"></script>

<script>
	$(document).ready(function(){

		<c:choose>
			<c:when test="${not empty taxAmount}">
				<c:choose>
					<c:when test="${taxAmount le sum}">
						alert('결제가 완납되었습니다!');
						document.location = "/project/contract/revenuestamp/purchase/issue.do?mnId=${param.mnId}&projectNo=${param.projectNo}&contractNo=${param.contractNo}&issueContractNo=${param.issueContractNo}&issueContractTitle=${param.issueContractTitle}&issueContractDate=${param.issueContractDate}&issueContractAmount=${param.issueContractAmount}";
					</c:when>
					<c:otherwise>
						alert('결제가 완납되지 않았습니다. 잠시후에 다시 확인 바랍니다!');
						self.close();
					</c:otherwise>
				</c:choose>
			</c:when>
			<c:otherwise>
				alert('결제가 완납되지 않았습니다. 잠시후에 다시 확인 바랍니다!');
				self.close();
			</c:otherwise>
		</c:choose>
		
	});
</script>