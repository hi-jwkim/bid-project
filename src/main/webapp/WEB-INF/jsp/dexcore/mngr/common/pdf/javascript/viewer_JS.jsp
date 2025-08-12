<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: djkim2309
  Date: 2024-07-03
  Time: 오후 5:28
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<script src="https://cdnjs.cloudflare.com/ajax/libs/pdf.js/2.6.347/pdf.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/pdf.js/2.6.347/pdf.worker.min.js"></script>

<style type="text/css">
    div.manual-button-container {
        display: flex;
    }

    i {
        &:not(.cannot) {
            cursor: pointer;
        }
        color: #757575;

        &:hover {
            &:not(.cannot) {
                color: black;
            }
        }
    }

    div.manual-select-button {
        display: flex;
        justify-content: center;
        align-items: center;
        color: white;
        width: 120px;
        height: 50px;
        background-color: #586072;
        border-top-left-radius: 10px;
        border-top-right-radius: 10px;
        &:hover {
            cursor: pointer;
            background-color: #323639;
        }
        &.select {
            background-color: #323639;
        }
    }

    .pdf-canvas-container {
        display: flex;
        flex-direction: column;
        border: 3px solid #323639;
        border-radius: 0px 10px 10px;
        direction: ltr;
    }

    .pdf-canvas {
        border-radius: 0px 10px 10px;
    }

    .toolbar {
        padding: 2px 8px;

        > div {
            display: flex;
            justify-content: space-around;
            align-items: center;
            > div {
                padding: 0 2px;
            }
        }
        &.toolbar-top {
            border-radius: 0 9px 0 0;
        }
        &.toolbar-bottom {
            border-radius: 0 0 9px 9px;
        }
        display: flex;
        justify-content: space-between;
        align-items: center;
        background-color: #cbcbcb;
        height: 35px;

        ::selection {
            background-color: transparent;
        }
    }

</style>
<script>
    $(document).ready(() => {
        const key = "${requestScope.linkList[0].key}";
        $('div#' + key + '-container').show();
        $('input#' + key).parent().addClass("select")
    })

    const changeManual = (obj) => {
        $('.pdf-canvas-container').hide();
        $('div#' + $(obj).find('input[name=key]').attr('id') + '-container').show();
        $('.manual-select-button').removeClass("select")
        $(obj).addClass("select")
    }
</script>

<script type="text/javascript">

    $(document).ready(function() {
        const linkList = [
            <c:forEach items="${requestScope.linkList}" var="item" varStatus="loop">
            {
                key: "${item.key}",
                name: "${item.name}",
                url: "${item.url}"
            },
            </c:forEach>
        ];

        const {pdfjsLib} = globalThis;
        pdfjsLib.GlobalWorkerOptions.workerSrc = '//mozilla.github.io/pdf.js/build/pdf.worker.mjs';

        let pdfDocuments = []; // 입력받은 모든 pdf document 리스트
        let currentPageList = []; // 현재 페이지 번호
        let scaleList = []; // 현재 zoom 비율


        // initializer
        function init() {
            linkList.forEach(linkProps => {
                const url = linkProps.url;
                const key = linkProps.key;
                currentPageList = [...currentPageList, {key, 'value': 1}]
                scaleList = [...scaleList, {key, 'value' : 1}]

                let loadingTask = pdfjsLib.getDocument(url);
                loadingTask.promise.then(function (pdf) {
                    pdfDocuments[key] = pdf; // pdf 문서 배열에 저장
                    renderPage(key); // 첫 페이지 렌더.
                }).catch(function (reason) {
                    // PDF 로드 오류 처리
                    console.error('Unable to load PDF:', reason);
                });
            });

        }

        // 페이지 렌더링
        function renderPage(key) {
            let pdf = pdfDocuments[key];
            if (!pdf) {
                // pdf 로드 에러
                return;
            }
            let pageNumber = currentPageList.find(curr => curr.key === key).value;
            let scale = scaleList.find(scale => scale.key === key).value;

            pdf.getPage(pageNumber).then(function (page) {

                // 페이지 로딩 완료
                var viewport = page.getViewport({scale});

                var canvas = document.getElementById(key + '-pdf');
                if(scale > 1) {
                    canvas.style.cursor = 'grab'
                } else {
                    canvas.style.cursor = 'default'
                }

                $(document).find('div#' + key + '-container').find('span[name=current-page]').text(currentPageList.find(curr => curr.key === key).value  + " / " + pdf.numPages)

                var canvasContext = canvas.getContext('2d');
                canvas.height = viewport.height;
                canvas.width = viewport.width;

                var renderContext = {
                    canvasContext,
                    viewport
                };
                var renderTask = page.render(renderContext);
                renderTask.promise.then(function () {
                    // 페이지 렌더링 완료
                });

                let isDragging = false;
                let prevX = 0;
                let prevY = 0;

                canvas.addEventListener('mousedown', function(e) {
                    if(scale > 1) {
                        isDragging = true;
                        prevX = e.clientX;
                        prevY = e.clientY;
                        $(this).css('cursor', 'grabbing');
                    }
                })

                canvas.addEventListener('mouseup', function() {
                    if(scale > 1) {
                        isDragging = false;
                        $(this).css('cursor', 'grab');
                    }
                })

                canvas.addEventListener('mousemove', function (e) {
                    if(scale > 1 && isDragging) {
                        const dx = e.clientX - prevX;
                        const dy = e.clientY - prevY;
                        prevX = e.clientX;
                        prevY = e.clientY;

                        document.getElementById(key + '-wrap').scrollBy(-(dx / scale / 4), -(dy / scale/ 4));
                    }
                })

            }).catch(function (reason) {
                // 페이지 렌더링 오류 처리
                // pdf 렌더 에러
            });
        }

        function goToPreviousPage(key) {
            const currentPage = currentPageList.find(curr => curr.key === key).value;
            if (currentPage > 1) {
                currentPageList = [...currentPageList.filter(curr => curr.key !== key), {key, value: currentPage - 1}]
                renderPage(key);
            }
        }

        function goToNextPage(key) {
            let pdf = pdfDocuments[key];
            if(pdf) {
                const currentPage = currentPageList.find(curr => curr.key === key).value;
                if (currentPage < pdf.numPages) {
                    currentPageList = [...currentPageList.filter(curr => curr.key !== key), {key ,value: currentPage + 1}]
                    renderPage(key);
                }
            }
        }

        function doZoom(key, type, value) {

            const scale = scaleList.find(sc => sc.key === key).value;

            switch (type) {
                case 'in':
                    scaleList = [...scaleList.filter(sc => sc.key !== key), {key, value: Math.min(4.0, scale + value)}]
                    renderPage(key);
                    break;
                case 'out':
                    scaleList = [...scaleList.filter(sc => sc.key !== key), {key, value: Math.max(0.8, scale - value)}]
                    renderPage(key);
                    break;
                default:
                    scaleList = [...scaleList.filter(sc => sc.key !== key), {key, value: 1}]
                    renderPage(key);

            }
            $('i#' + key + '-zoom-rate').text(Math.round(scaleList.find(sc => sc.key === key).value * 100) + '%');
        }

        function doPrintPdf(key) {
            const id = key + '-hidden-iframe';
            const url = linkList.find(link => link.key === key).url;

            if(document.getElementById(id) == null) {
                $("<iframe>")
                    .attr("id", id)
                    .attr("style", 'width:2px;height:2px;position:fixed;')
                    .attr("src", url)
                    .appendTo("body");
            }

            const pdfFrame = document.getElementById(id);
            pdfFrame.contentWindow.focus();
            pdfFrame.contentWindow.print();
            console.log(pdfFrame.contentWindow)
        }

        async function doDownloadPdf(key) {
            const linkProp = linkList.find(link => link.key === key);
            const url = linkProp.url;
            const data = await fetch(url, {method: 'get'})
            const blob = await data.blob()

            const blobUrl = URL.createObjectURL(await blob);
            const temp = document.createElement('a');
            temp.href = blobUrl;
            temp.download = '하이테크엔지니어링 전자입찰시스템 - ' + linkProp.name.replaceAll("<br />", "") + '.pdf';
            document.body.appendChild(temp);
            temp.click();
            window.URL.revokeObjectURL(url);
            temp.remove();

        }

        // pdf문서 로드
        init();

        $('i[name=prev-page]').on('click', function() {
            const key = $(this).data('key');
            goToPreviousPage(key);
        });

        $('i[name=next-page]').on('click', function() {
            const key = $(this).data('key');
            goToNextPage(key);
        });

        $('i[name=zoom-in]').on('click', function() {
            const key = $(this).data('key');
            doZoom(key, 'in', 0.2);
        })

        $('i[name=zoom-out]').on('click', function() {
            const key = $(this).data('key');
            doZoom(key, 'out', 0.2);
        })

        $('i[name=zoom-default]').on('click', function() {
            const key = $(this).data('key');
            doZoom(key, 'default', 0);
        })

        $('i[name=print-pdf]').on('click', function() {
            const key = $(this).data('key');
            doPrintPdf(key);
        })

        $('i[name=download-pdf]').on('click', function() {
            const key = $(this).data('key');
            doDownloadPdf(key);
        })
    })

</script>
