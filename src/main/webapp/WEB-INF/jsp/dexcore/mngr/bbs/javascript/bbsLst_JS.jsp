<%@ page contentType="text/html; charset=utf-8" %>

<script>
    $(document).ready(function () {
        $('#formSearch').find('button[name=resetForm]').on('click', function() {
            $('#formSearch').find('input[name=schKeyValue]').val('')
            $('#formSearch').find('select[name=schKeyWord]').val('title')
            $('#formSearch').submit();
        })
    })
</script>