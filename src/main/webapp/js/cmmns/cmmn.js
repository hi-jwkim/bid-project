
var sss;
$(document).ready(function(){

	/******************************************
	**** function
	******************************************/
	$(".hrefLink").on("click", function(){
		document.location = $(this).parent().attr("data-href");
	});
	
	$.toUpLoCase = function(_obj, _type){
		if(_type === "upper"){
			$(_obj).val($(_obj).val().toUpperCase());
		}else{
			$(_obj).val($(_obj).val().toLowerCase());
		}
	};

	/**
	* 태그 배열 정리
	**/
	$.listSet = function(_form, _listName, _tags){
		var tags = _tags.split(",");
		for(var i=0;i<tags.length;i++){
			var tagClass = tags[i].split(":");
			var tagClassLength = $(_form).find(".".concat(tagClass[0])).length;
			for(var j=0;j<tagClassLength;j++){
				$($(_form).find(".".concat(tagClass[0]))[j]).attr("name", _listName.concat("[").concat(j).concat("].").concat(tagClass[1]));
			}
		}
	};


	/**
	* 첨부파일 업로드
	**/
	var fileUpload = function(_obj){

		var obj = _obj;

		if($(obj).val() != ""){

			var total = 0;
			var form;
			if($(obj).parent().find("input[name=frmName]").val() == ""){
				form = document.forms[0];
			}else{
				form = document.forms[$(obj).parent().find("input[name=frmName]").val()];
			}
		    var formData	= new FormData(form);
		    var gubun		= $(obj).parent().find("input[name=gubun]").val();
		    var inflowType	= $(obj).parent().find("input[name=inflowType]").val();
		    var uploadType	= $(obj).parent().find("input[name=uploadType]").val();
		    var fileExt		= $(obj).parent().find("input[name=fileExt]").val();
		    var fileSize	= $(obj).parent().find("input[name=fileSize]").val();
			formData.append("gubun",		gubun);
		    formData.append("inflowType",	inflowType);
		    formData.append("uploadType",	uploadType);

		    // 파일 확장자 체크
		    var ext = $.trim($(obj).val()).split(".").pop().toLowerCase();
            if(($.inArray(ext, fileExt.replaceAll(".","").split(",")) == -1) && (fileExt !== '*')){
				swalInit.fire("오류 발생","["+fileExt+"] 파일만 업로드 해주세요.","error");
                $(_obj).val("");
                return false;
            }

            // 용량 체크
            var upFileSize = obj[0].files[0].size;
            var maxSize = parseInt(fileSize);
            
            if(upFileSize > maxSize){
				swalInit.fire(
					"용량 초과",
					(parseInt(fileSize) / 1024 / 1024).toFixed() +
					"MB 미만의 파일만 업로드 해주시기 바랍니다.(" +
					(parseInt(upFileSize) / 1024 / 1024).toFixed() +
					"MB)",
					"error");
                $(_obj).val("");
                return false;
            }

		    var ajaxReq = $.ajax({
				url : '/cmmn/file/upload.do',
				type : 'post',
				data : formData,
				cache : false,
				contentType : false,
				processData : false,
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
				xhr: function(){
					//Get XmlHttpRequest object
					var xhr = $.ajaxSettings.xhr() ;
					//Set onprogress event handler 
					xhr.upload.onprogress = function(event){
			        	var progress = parseInt(event.loaded / event.total * 100, 10);
			        	$(obj).parent().find(".progress").show();
			        	$(obj).parent().find(".progress").find(".progress-bar").css("width",progress+"%").text(progress+"%");
					};
					return xhr;
		    	},
		    	complete: function( xhr, data ) {
		    		var rtn = eval(xhr.responseText);

		    		$(obj).val("");
		    		$(obj).parent().find(".progress").hide();
					
		    		if(uploadType == '02'){

		    			$("div.boardGallery .card-img-actions").find("img").remove();
		    			//$("div.boardGallery .card-img-actions").show().append("<img>").parent().find("img").addClass("card-img").addClass("img-fluid").attr("src","http://i.imgur.com/PheULkL.jpg");
		    			$("div.boardGallery .card-img-actions").show().append("<img>").parent().find("img").addClass("card-img").addClass("img-fluid").attr("src", rtn[0].fileTempPath + rtn[0].pfile);

						$(obj).parent().parent().find("input[name=arrTitle],textarea[name=arrNote]").val("");

						if($(obj).parent().find(".file-upload-list").find("li input[name=arrTempFileSn]").val() != undefined ){
							$("div#file-delete-list").append("<input type=\"hidden\" name=\"arrDelFileSn\" value=\""+$(obj).parent().find(".file-upload-list").find("li input[name=arrTempFileSn]").val()+"\" />");					
						}			    			
		    			
		    			$(obj).parent().find(".file-upload-list").find("li").remove();
		    			$(obj).parent().parent().find("button[name=imageDel]").show();
		    			for(var i=0;i<rtn.length;i++){
				    		var html = "";
				    		html += "<li class=\"list-group-item d-flex justify-content-between align-items-center px-2 py-2\">";
				    		html += "<input type=\"hidden\" name=\"arrTempFileSn\" value=\"\">";
				    		html += "<input type=\"hidden\" name=\"arrFileSn\" value=\""+rtn[i].fileSn+"\">";
				    		html += "</li>";
				    		$(obj).parent().find(".file-upload-list").append(html);
		    			}	

						// 기존 저장되어 있는 이미지 제거

		    		}else{
			
						if($(obj).parent().find("input[name=fileMultiUpload]").val() != "Y"){
							$(obj).hide();
						}
			
						//alert($(obj).parent().find("input[name=fileMultiUpload]").val());
			
			    		$(obj).parent().find(".file-upload-list").show();
		    			for(var i=0;i<rtn.length;i++){
				    		var html = "";
				    		html += "<li class=\"list-group-item d-flex justify-content-between align-items-center px-2 py-1\">";
				    		html += "<input type=\"hidden\" name=\"arrTempFileSn\" value=\"\">";
				    		html += "<input type=\"hidden\" name=\"arrFileSn\" value=\""+rtn[i].fileSn+"\">";
				    		html += "<input type=\"hidden\" name=\"arrTitle\" value=\" \">";
				    		html += "<input type=\"hidden\" name=\"arrNote\" value=\" \">";
							html += "<span>"+rtn[i].lfile+"</span>";
				    		html += "	<a class=\"trash\" style=\"cursor:pointer\">";
							html += "		<i class=\"icon-bin trash text-danger\"></i>";
							html += "	</a>";
				    		html += "</li>";
				    		$(obj).parent().find(".file-upload-list").append(html);
		    			}	
		    		}
		    	}
			});
		}
	};
	
	
/*
	var fileUpload = function(_obj){
		var obj = _obj;

		if($(obj).val() != ""){

			var total = 0;
			var form;
			if($(obj).parent().find("input[name=frmName]").val() == ""){
				form = document.forms[0];
			}else{
				form = document.forms[$(obj).parent().find("input[name=frmName]").val()];
			}
		    var formData	= new FormData(form);
		    var gubun		= $(obj).parent().find("input[name=gubun]").val();
		    var inflowType	= $(obj).parent().find("input[name=inflowType]").val();
		    var uploadType	= $(obj).parent().find("input[name=uploadType]").val();
		    var fileExt		= $(obj).parent().find("input[name=fileExt]").val();
		    var fileSize	= $(obj).parent().find("input[name=fileSize]").val();
			formData.append("gubun",		gubun);
		    formData.append("inflowType",	inflowType);
		    formData.append("uploadType",	uploadType);

		    // 파일 확장자 체크
		    var ext = $.trim($(obj).val()).split(".").pop().toLowerCase();
            if($.inArray(ext, fileExt.replaceAll(".","").split(",")) == -1){
				swalInit.fire("오류 발생","["+fileExt+"] 파일만 업로드 해주세요.","error");
                $(_obj).val("");
                return false;
            }

            // 용량 체크
            var upFileSize = obj[0].files[0].size;
            var maxSize = parseInt(fileSize);
            
            if(upFileSize > maxSize){
				swalInit.fire("오류 발생","파일용량 "+fileSize+"을 초과했습니다.","error");
                $(_obj).val("");
                return false;
            }

		    var ajaxReq = $.ajax({
				url : '/cmmn/file/upload.do',
				type : 'post',
				data : formData,
				cache : false,
				contentType : false,
				processData : false,
		        beforeSend : function(_xhr){
		    		_xhr.setRequestHeader(csrfHedaer, csrf);
		    	},
				xhr: function(){
					//Get XmlHttpRequest object
					var xhr = $.ajaxSettings.xhr() ;
					//Set onprogress event handler 
					xhr.upload.onprogress = function(event){
			        	var progress = parseInt(event.loaded / event.total * 100, 10);
			        	$(obj).parent().find(".progress").show();
			        	$(obj).parent().find(".progress").find(".progress-bar").css("width",progress+"%").text(progress+"%");
					};
					return xhr;
		    	},
		    	complete: function( xhr, data ) {
		    		var rtn = eval(xhr.responseText);

		    		$(obj).val("");
		    		$(obj).parent().find(".progress").hide();
					$(obj).parent().find(".file-upload-list").show();

	    			for(var i=0;i<rtn.length;i++){
			    		var html = "";
			    		html += "<li class=\"list-group-item d-flex justify-content-between align-items-center px-2 py-2\">";
			    		html += "<input type=\"hidden\" name=\"arrTempFileSn\" value=\"\">";
			    		html += "<input type=\"hidden\" name=\"arrFileSn\" value=\""+rtn[i].fileSn+"\">";
			    		html += "<input type=\"hidden\" name=\"arrTitle\" value=\" \">";
			    		html += "<input type=\"hidden\" name=\"arrNote\" value=\" \">";
						html += "<span>"+rtn[i].lfile+"</span>";
			    		html += "	<a class=\"trash\" style=\"cursor:pointer\">";
						html += "		<i class=\"icon-bin trash text-danger\"></i>";
						html += "	</a>";
			    		html += "</li>";
			    		$(obj).parent().find(".file-upload-list").append(html);
	    			}	
		    	}
			});
		}

	};
*/
	/**
	* 첨부파일 삭제
	**/
	var fileUploadTrash = function(_obj){
		var obj = _obj;
		swalInit.fire({
			title: "파일을 삭제하시겠습니까?",
			icon: 'warning',
			showCancelButton: true,
			confirmButtonColor: '#3085d6',
			cancelButtonColor: '#d33',
			confirmButtonText: "삭제",
			cancelButtonText: "취소"
		}).then(function(result){
			if (result.value) {
				if($(obj).parent().find("input[name=arrFileSn]").val() != undefined){
					$("div#file-delete-list").append("<input type=\"hidden\" name=\"arrDelFileSn\" value=\""+$(obj).parent().find("input[name=arrFileSn]").val()+"\" />");					
				}
				$(obj).parent().parent().parent().find("input[name=files]").css("display","");
				$(obj).parent().remove();
				if($("ul.file-upload-list").find("li").length == 0){
					$("ul.file-upload-list").css("display","none").hide();
				}
			}
		});
	};

	/**
	* 대표 이미지 파일 삭제
	**/
	var fileUploadImageTrash = function(_obj){
		var obj = _obj;
		swalInit.fire({
			title: "이미지 파일을 삭제하시겠습니까?",
			text: "",
			type: 'warning',
			showCancelButton: true,
			confirmButtonColor: '#3085d6',
			cancelButtonColor: '#d33',
			confirmButtonText: "삭제",
			cancelButtonText: "취소"
		}).then(function(result){
			if (result.value) {
				if($(obj).parent().find("input[name=arrFileSn]").val() != undefined){
					$("div#file-delete-list").append("<input type=\"hidden\" name=\"arrDelFileSn\" value=\""+$(obj).parent().find("input[name=arrFileSn]").val()+"\" />");					
				}
				$("div.boardGallery .card-img-actions").hide().find("img").remove().hide();
				$(obj).parent().parent().find(".file-upload-list").find("li").remove().parent().hide();
				$(obj).parent().parent().find("input[name=arrTitle],textarea[name=arrNote]").val("");
				$(obj).hide();
				/*
				if($("#file-upload-list").find("li").length == 0){
					$("#file-upload-list").hide();
				}
				*/
			}
		});
	};


	$.cmmnImageUploadExt = function(_obj){
		var image = $(_obj);

		if($(image).val() != ""){

			var total = 0;
			var form;
			if($(_obj).parent().find("input[name=frmName]").val() == ""){
				form = document.forms[0];
			}else{
				form = document.forms[$(_obj).parent().find("input[name=frmName]").val()];
			}
		    var formData	= new FormData(form);

		    var fileType	= $(_obj).parent().find("input[name=fileType]").val();
		    var ctgrId		= $(_obj).parent().find("input[name=ctgrId]").val();

		    var inflowType	= $(_obj).parent().find("input[name=inflowType]").val();
		    var uploadType	= $(_obj).parent().find("input[name=uploadType]").val();
		    var fileExt	= $(_obj).parent().find("input[name=fileExt]").val();
		    var fileSize	= $(_obj).parent().find("input[name=fileSize]").val();
		    
		    formData.append("fileType",		fileType);
		    formData.append("ctgrId",		ctgrId);
		    formData.append("inflowType",	inflowType);
		    formData.append("uploadType",	uploadType);
		    
		    // 파일 확장자 체크
		    var ext = $.trim($(_obj).val()).split(".").pop().toLowerCase();
	        if($.inArray(ext, fileExt.replaceAll(".","").split(",")) == -1){
	            swalInit.fire("확인","["+fileExt+"] 파일만 업로드 해주세요.","info");
	            $(_obj).val("");
	            return false;
	        }

	        // 용량 체크
	        var upFileSize = $(_obj)[0].files[0].size;
	        var maxSize = parseInt(fileSize);
	        if(upFileSize > maxSize){
				swalInit.fire(
					"용량 초과",
					(parseInt(fileSize) / 1024 / 1024).toFixed() +
					"MB 미만의 파일만 업로드 해주시기 바랍니다.(" +
					(parseInt(upFileSize) / 1024 / 1024).toFixed() +
					"MB)",
					"error");
	            $(_obj).val("");
	            return false;
	        }
		    
		    var ajaxReq = $.ajax({
				url : '/cmmn/file/upload.do',
				type : 'post',
				data : formData,
				cache : false,
				contentType : false,
				processData : false,
		    	complete: function( xhr, data ) {
		    		var obj = eval(xhr.responseText);
		    		$(image).parent().parent().parent().parent().find(".tagFileTempSn").val(obj[0].fileTempSn);
		    		$(image).parent().parent().parent().parent().find(".img-box img").remove();
		    		$(image).parent().parent().parent().parent().find(".img-box").append("<img src='"+obj[0].fileTempPath+obj[0].pfile+"' width='100%' height='100%' />");
		    	}
			});
		  
		}else{
			$(image).prev().val("");
			$(image).parent().parent().parent().parent().find(".img-box img").remove();
		}
	};

	$.cmmnImageRemove = function(_obj){
		$(_obj).parent().parent().parent().parent().remove();
		if($(".imageUploadExt .item-list > div").length == 0){
			imageAppend($(_obj), "이미지");
		}
		if($.trim($(_obj).attr("data-fileSn"))!=""){
			$(".imageUploadExt div.item-list").append("<input type=\"hidden\" name=\"arrDelFileSn\" value=\""+$.trim($(_obj).attr("data-fileSn"))+"\" />");
		}
	};

	$.cmmnImageAppend = function(_obj, _title){
		if($(_obj).parent().parent().find("select[name=imageNumberAdd]").val() == undefined){
			$("#box-image").find(".item-list:last").append($("#box-image-temp").html());
			$("#box-image").find(".item-list>div:last").find(".title").text(_title);
		}else{
			for(var i=0;i<parseInt($("select[name=imageNumberAdd]").val());i++){
				$("#box-image").find(".item-list:last").append($("#box-image-temp").html());
				$("#box-image").find(".item-list>div:last").find(".title").text(_title);
			}
		}
	};
	
	/******************************************
	**** event
	******************************************/
	/**
	 * 공통 : 첨부파일 업로드 이벤트 
	 */
/*
	$("input[name=files].fileUpload").on("change", function(){
		fileUpload($(this));
	});
*/
	$("input[name=files].fileUpload").on("click", function() {
	//
		if(mnId) {
			// 세션 체크
			$.ajax({
				type : "get",
				url : "/security/sel.do",
				async: false,
				dataType : "json",
				data : { mnId },
				beforeSend : function(_xhr){
					_xhr.setRequestHeader(csrfHedaer, csrf);
				},
				error : function(){
					alert('세션이 종료되었습니다. 재 로그인해주세요.');
					document.location.reload();
					$.unloadingUI();
					return;
				},
				success : function(_data){
					if(!_data) {
						return false;
					}
				}
			})
		}
	//
	})

	$("input[name=files].fileUpload").on("change", function(){
		fileUpload($(this));
	});


	/**
	 * 공통 : 첨부파일 업로드 삭제 이벤트 
	 */
	$(document).on("click", ".file-upload-list .trash", function(){
		fileUploadTrash($(this));
	});
	

	$("button[name=imageDel].trash").on("click", function(){
		fileUploadImageTrash($(this));
	});


	/**
	 * 공통 : 이미지 업로드 이벤트
	 */	
	$(document).on("change", ".imageUploadExt input[name=files]", function(){
		$.cmmnImageUploadExt($(this));
	});

	/**
	 * 공통 : 이미지 업로드 삭제 이벤트
	 */
	$(document).on("click", ".imageUploadExt button[name=del]", function(){
		$.cmmnImageRemove($(this));
	});

	/**
	 * 공통 : 이미지 업로드 추가 이벤트
	 */
	$("button[name=add]").on("click", function(){
		$.cmmnImageAppend($(this), "이미지");
	});














































	codeNm = function(_codeLst, _grpCd, _code, _def){
		var listSize = 0;
		if(_codeLst != undefined) {
			listSize = _codeLst.length;
		}
		for(var i=0;i<listSize;i++){
			if(_codeLst[i].grpCd == _grpCd){
				if(_codeLst[i].code == _code){
					return _codeLst[i].codeNm;
				}
			}
		}
	}

	focusIn = function(_obj){
		setTimeout(function(){
			$(_obj).focus();
		},500);
	};

	byteCalculation = function(bytes) {
        var bytes = parseInt(bytes);
        var s = ['bytes', 'kb', 'mb', 'gb', 'tb', 'pb'];
        var e = Math.floor(Math.log(bytes)/Math.log(1024));
        if(e == "-Infinity"){
        	return "0 "+s[0]; 
        }else{ 
        	return (bytes/Math.pow(1024, Math.floor(e))).toFixed(0)+" "+s[e];
        }
	};
	
	$(".download").on("click", function(){
    	var linkId	= $(this).parent().find("input[name=linkId]").val();
    	var fileSn	= $(this).parent().find("input[name=fileSn]").val();
		document.location = "/cmmn/file/download.do?linkId="+linkId+"&fileSn="+fileSn;
	});
	
	$(".logout").on("click", function(){
		document.location = "/sign/logout.do";
	});

	// 에디터에 대한 이미지 이벤트
	$(document).on("change", "div.note-editor input[name=files]", function(){

		var obj = $(this);
		if($(this).val() != ""){

			var total = 0;
		    var formData = new FormData();
		    formData.append("files", $(this)[0].files[0]);

		    var ajaxReq = $.ajax({
				url : '/cmmn/file/image/upload.do',
				type : 'post',
				data : formData,
				cache : false,
				contentType : false,
				processData : false,
		    	complete: function(xhr, data) {
		    		var ajaxObj = eval(xhr.responseText);
		    		$("div.note-editor input[name=files]").val("");
		    		$("div.modal").modal("hide");
		    		var objName = $(obj).parent().parent().parent().parent().parent().parent().parent().find("textarea").attr("name");
		    		$("textarea[name="+objName+"]").summernote('insertImage', "/images/temp/editor/"+ajaxObj[0].pfile, ajaxObj[0].lfile);
		    	}
			});
		  
			ajaxReq.fail(function(jqXHR) {
				//$('#alertMsg').text(jqXHR.responseText+'('+jqXHR.status+' - '+jqXHR.statusText+')');
				//$('button[type=submit]').prop('disabled',false);
			});			
		}
	});

	
	
	
	
	$(document).on("click", "button[name=postSearch]", function(){
		new daum.Postcode({
            oncomplete: function(data) {
                // 팝업에서 검색결과 항목을 클릭했을때 실행할 코드를 작성하는 부분.

                // 도로명 주소의 노출 규칙에 따라 주소를 표시한다.
                // 내려오는 변수가 값이 없는 경우엔 공백('')값을 가지므로, 이를 참고하여 분기 한다.
                var roadAddr = data.roadAddress; // 도로명 주소 변수
                var extraRoadAddr = ''; // 참고 항목 변수

                // 법정동명이 있을 경우 추가한다. (법정리는 제외)
                // 법정동의 경우 마지막 문자가 "동/로/가"로 끝난다.
                if(data.bname !== '' && /[동|로|가]$/g.test(data.bname)){
                    extraRoadAddr += data.bname;
                }
                // 건물명이 있고, 공동주택일 경우 추가한다.
                if(data.buildingName !== '' && data.apartment === 'Y'){
                   extraRoadAddr += (extraRoadAddr !== '' ? ', ' + data.buildingName : data.buildingName);
                }
                // 표시할 참고항목이 있을 경우, 괄호까지 추가한 최종 문자열을 만든다.
                if(extraRoadAddr !== ''){
                    extraRoadAddr = ' (' + extraRoadAddr + ')';
                }

                $("input[name=post]").val(data.zonecode);
                $("input[name=address]").val(roadAddr+extraRoadAddr);
                
            }
        }).open();
	});
	
	$(document).on("click", ".modal .modal-close, button.close", function(){
		$(".modal").modal("hide");
	});

	$("#onlineHelpEdit").on("click", function(){
		var tbl = $(this).attr("data-tbl");
		var code = $(this).attr("data-code");
		var mnId = $(this).attr("data-mnId");
		$(this).attr("href","/support/doc/upd.do?tbl="+tbl+"&code="+code+"&mnId=1028");
		$("#modal-online-help").modal("hide");
	});
	
	$(".online-help").on("click", function(){

		var tbl = $(this).attr("data-tbl");
		var code = $(this).attr("data-code");
		
		$.ajax({
            type : "post",
            url : "/support/doc/sel.do",
	        async : false,
	        dataType : "json",
	        data : {
				tbl : tbl	,
				code : code
	        },
            error : function(){
				swalInit.fire("오류 발생","서버 요청 도중 오류가 발생했습니다!!!","error");
            },
            success : function(_data){
    			$("#modal-online-help .modal-body").html(_data.detail);
    			$("#onlineHelpEdit").attr("data-tbl",	tbl);
    			$("#onlineHelpEdit").attr("data-code",	code);
            }
        });

		$("#modal-online-help").modal("show");
	});

	$.unloadingUI = function(){
		$.unblockUI();
	};
	
	$.loadingUI = function(_msg){

		var msg = "<i class=\"icon-spinner4 spinner\"></i>";
		if(_msg != undefined){
			msg = _msg;				
		}

		$.blockUI({
		    message: msg,
		    overlayCSS: {
		        backgroundColor: '#1b2024',
		        opacity: 0.8,
		        cursor: 'wait'
		    },
		    css: {
		        border: 0,
		        color: '#fff',
		        padding: 0,
		        backgroundColor: 'transparent'
		    }
		});
	};
	
	$(document).on("mousewheel", function (e) {
		$("input").blur();	
	});

});
