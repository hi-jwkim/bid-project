<%--
  Created by IntelliJ IDEA.
  User: djkim2309
  Date: 2024-07-03
  Time: 오후 5:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="manualContainer">
    <div style="padding: 30px; background-color: white; border-radius: 10px; border: 2px solid #cbcbcb">
        <div class="manual-button-container">
            <c:forEach var="linkProps" items="${linkList}">
                    <div class="manual-select-button" onclick="changeManual($(this))">
                        <input name="key" id=${linkProps.key} hidden />
                        <span class="text-center">${linkProps.name}</span>
                    </div>
            </c:forEach>
        </div>
        <c:forEach var="linkProps" items="${linkList}">
            <div class="pdf-canvas-container" id="${linkProps.key}-container" style="display: none">
                <div class="toolbar toolbar-top">
                    <div class="col-4"></div>
                    <div class="col-4">
                        <i class="icon-arrow-left13" name="prev-page" data-key="${linkProps.key}"></i>
                        <span name="current-page" data-key="${linkProps.key}"></span>
                        <i class="icon-arrow-right14" name='next-page' data-key="${linkProps.key}"></i>
                    </div>
                    <div class="col-4">
                        <div>
                            <i class="icon-plus2" name="zoom-in" data-key="${linkProps.key}"></i>
                            <i class="icon-minus2" name="zoom-out" data-key="${linkProps.key}"></i>
                            <span>│</span>
                            <i id="${linkProps.key}-zoom-rate" name='zoom-default'data-key="${linkProps.key}" style="font-size: 14px !important"> 100% </i>
                        </div>
                        <span>│</span>
                        <div>
                            <i class="icon-printer" name="print-pdf" data-key="${linkProps.key}"></i>
                        </div>
                        <span>│</span>
                        <div>
                            <i class="icon-download4" name="download-pdf" data-key="${linkProps.key}"></i>
                        </div>
                    </div>
                </div>
                <div id="${linkProps.key}-wrap" style="width: 600px; height: 850px; background-color: transparent; overflow: auto; display: flex; align-items: center; justify-content: center">
                    <canvas class="pdf-canvas" id="${linkProps.key}-pdf" ></canvas>
                </div>
                <div class="toolbar toolbar-bottom" hidden>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
