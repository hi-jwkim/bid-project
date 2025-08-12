<%--
  Created by IntelliJ IDEA.
  User: djkim2309
  Date: 2024-02-15
  Time: 오전 10:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <div>
        <textarea name="text-editor" class="form-control form-control-sm" rows="5" title="내용" onchange="viewCode()"></textarea>
        <input name="text-result"/>
        <button name="convert-source" onclick="viewCode()">코드생성</button>
        <p>add text jquery script >> $('textarea[name=text-editor]').summernote('insertText', "some text")</p>
        <p>call src jquery script >> $('textarea[name=text-editor]').summernote('code')</p>
    </div>
</body>
</html>
