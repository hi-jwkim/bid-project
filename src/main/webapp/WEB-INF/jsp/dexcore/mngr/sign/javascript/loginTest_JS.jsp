<%--
  Created by IntelliJ IDEA.
  User: djkim2309
  Date: 2024-03-19
  Time: 오후 1:31
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<script src="/js/plugin/mask/dist/jquery.mask.min.js"></script>
<script>
    $(document).ready(function(){
        $.ajax({
            type: "get",
            url: "https://jsonip.com/",
            dataType: 'json',
            success: function (_data) {
                $(document).find("input[name=ip]").val(_data.ip)
            }
        })
    })
</script>
<script>
    var clickButton = function() {
        $.ajax({
            type : "post",
            url : "/s/i/g/n/l/o/g/i/n.do",
            dataType : "text",
            data : $("#frm1").serialize(),
            beforeSend : function(_xhr){
                _xhr.setRequestHeader(csrfHedaer, csrf);
            },
            error : function(_err){
                alert("실패")
            },
            success : function(_data){
                location.href = '/'
            }
        })
    }

    var getErpData = function() {
        $.ajax({
            type: 'get',
            url: '/sendMailTest.do',
            dataType: 'text',
            // data: $("#frm2").serialize(),
            // beforeSend : function(_xhr){
            //     _xhr.setRequestHeader(csrfHedaer, csrf);
            // },
            error : function(_err){
                alert("실패")
            },
            success : function(_data){
                console.log(_data)
            }
        })
    }

    var jsonpTest1 = function () {
        // $.ajax({
        //     url: '//175.116.18.234:1630/api/v1/interface/checkVendorEmp',
        //     dataType: 'jsonp',
        //     // jsonp: 'callback',
        //     success: function(_data) {
        //         console.log(_data)
        //     },
        //     error: function(xhr) {
        //         console.log(xhr)
        //     }
        // })
        var xhr = new XMLHttpRequest();
        xhr.withCredentials = true;

        xhr.addEventListener("readystatechange", function() {
            if(this.readyState === 4) {
                console.log(this.responseText);
            }
        });

        xhr.open("GET", "http://175.116.18.234:1630/api/v1/interface/checkVendorEmp");

        xhr.send();
    }

    var jsonpTest2 = function () {
        $.getJSON("http://175.116.18.234:1630/api/v1/interface/checkVendorEmp?callback=?", function(_data) {
            console.log(_data)
        })
    }

</script>
