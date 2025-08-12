<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"			prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" 	prefix="fn" %>
<%@ taglib uri="/WEB-INF/tlds/CodeTaglib.tld"				prefix="code" %>

<c:choose>
	<c:when test="${not empty handlingItemEntiretyLst}">
		<c:forEach items="${handlingItemEntiretyLst}" var="item" varStatus="status">
			<tr data-ctgr="${fn:substring(item.ctgrNoPath, 1, fn:length(item.ctgrNoPath))}">
				<td>
					<div class="d-flex justify-content-between align-items-center">
						<div>
							<c:forEach begin="2" end="${item.lvl}" step="1">
								<span class="px-3"></span>
							</c:forEach>
							<c:choose>
								<c:when test="${item.isLeaf eq 0}">
									<i class="icon-folder-minus4 icon-folder me-1" style="cursor:pointer"></i>
								</c:when>
								<c:otherwise>
									<i class="icon-folder4 icon-folder-empty me-1" style="cursor:pointer"></i>
								</c:otherwise>
							</c:choose>
							<strong>${fn:substring(item.ctgrNoPath, 1, fn:length(item.ctgrNoPath))}</strong>.
							<span class="handleItem link-dark text" style="cursor:pointer">
                                <input type="hidden" name="ctgrUpId" value="${item.ctgrId}" />
                                <span class="ctgr">${item.ctgrNm}</span>
                            </span>
						</div>
					</div>
				</td>
			</tr>
		</c:forEach>
	</c:when>
	<c:otherwise>
		<tr>
			<td colspan="2" class="text-center">조회된 목차가 없습니다.</td>
		</tr>
	</c:otherwise>
</c:choose>
