<%--
  Created by IntelliJ IDEA.
  User: djkim2309
  Date: 2024-02-15
  Time: 오전 10:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=utf-8" %>
<%@ taglib uri="http://www.springframework.org/tags"	prefix="spring" %>

<link href="/js/plugin/summernote-0.8.18/summernote-lite.css" rel="stylesheet">
<script src="/js/plugin/blockui/jquery.blockUI.js"></script>
<script src="/js/plugin/summernote-0.8.18/summernote-lite.js"></script>
<script src="/js/plugin/summernote-0.8.18/lang/summernote-ko-KR.js"></script>
<script>
    $(document).ready(function() {
        var init = function(){
            $("textarea[name=text-editor]").summernote({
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
    })

    function viewCode() {
        var code = $('textarea[name=text-editor]').summernote('code');
        $('input[name=text-result]').val(code)
    }
</script>