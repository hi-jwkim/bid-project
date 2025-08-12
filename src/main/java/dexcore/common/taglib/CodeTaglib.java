package dexcore.common.taglib;

import java.util.List;

import dexcore.cmmn.vo.CodeVO;

public class CodeTaglib{
	
	/**
	 * 코드값 출력(텍스트)
	 * @param _codeLst
	 * @param _col
	 * @param _code
	 * @return
	 */
	public static String codeNm(String _tblCd, List<CodeVO> _codeLst, String _grpCd, String _code, String _def){
		int listSize = 0;
		if(_codeLst != null) {
			listSize = _codeLst.size();
		}

		int arrCheck	= 0;
		String delim	= "@_@";
		arrCheck		= _code.split(delim).length;

		CodeVO codeVO = null;
		StringBuffer text = new StringBuffer();
		for(int i=0;i<listSize;i++){
			codeVO = (CodeVO)_codeLst.get(i);
			if(codeVO!=null){
				if(codeVO.getTblCd().equals(_tblCd)){
					if(codeVO.getGrpCd().equals(_grpCd)){
						if(arrCheck > 1) {
							for(int k=0;k<arrCheck;k++) {
								if( codeVO.getCode().equals(_code.split(delim)[k]) ){
									text.append(codeVO.getCodeNm());
									if(k != (arrCheck-1)) {
										text.append(",");
									}
								}
							}
						}else {
							if(codeVO.getCode().equals(_code)){
								return codeVO.getCodeNm();
							}
						}
					}
				}
			}
		}
		
		if(text.toString().length() > 0) {
			return text.toString();
		}
		
		return _def;
	}

	public static String codeRadioTagDef(List<CodeVO> _codeLst, String _tagName, String _opt, String _grpCd, String _value, String _def){

		int totalTag = 1;
		int listSize = 0;
		if(_codeLst != null) {
			listSize = _codeLst.size();
		}
		CodeVO codeVO = null;
		StringBuffer tag = new StringBuffer();

		for(int i=0;i<listSize;i++){
			codeVO = (CodeVO)_codeLst.get(i);
			if(codeVO!=null){
				if(codeVO.getGrpCd().equals(_grpCd)){
					
					tag.append("<div class=\"form-check-inline\">");
					
					if(!_def.equals("")){
						if(totalTag==1){
							tag.append("<input type=\"radio\" name=\"").append(_tagName).append("\" value=\"\" id=\"");
							tag.append(_tagName).append("_").append(totalTag).append("\"").append(_opt);
							if(_value.equals("")){
								tag.append(" checked=\"checked\"");
							}
							tag.append(" />").append("<label>").append(_def).append("</label>");
						}
					}
					tag.append("<input type=\"radio\" name=\"").append(_tagName).append("\" value=\"").append(codeVO.getCode());
					tag.append("\" id=\"").append(_tagName).append("_").append(totalTag).append("\" ").append(_opt);
					if( codeVO.getCode().equals(_value) ){
						tag.append(" checked=\"checked\"");
					}
					tag.append(" />").append("<label for=\"").append(_tagName).append("_");
					tag.append(totalTag).append("\">").append(codeVO.getCodeNm()).append("</label>");

					tag.append("</div>\r\n");
					
					totalTag++;
				}
			}
		}
		
		return tag.toString();
	}

	public static String codeRadioTagStyle1(String _tblCd, List<CodeVO> _codeLst, String _tagName, String _classOpt, String _attrOpt, String _grpCd, String _value, String _def){

		int totalTag = 1;
		int listSize = 0;

		int arrCheck	= 0;
		String delim	= "@_@";
		arrCheck		= _value.split(delim).length;

		if(_codeLst != null) {
			listSize = _codeLst.size();
		}
		CodeVO codeVO = null;
		StringBuffer tag = new StringBuffer();

		for(int i=0;i<listSize;i++){
			codeVO = (CodeVO)_codeLst.get(i);
			if(codeVO!=null){
				if(codeVO.getTblCd().equals(_tblCd)) {
					if(codeVO.getGrpCd().equals(_grpCd)){
						
						if(!_def.equals("")){
							if(totalTag==1){
								tag.append("<div class=\"form-check form-check-inline form-check-reverse\">");
								tag.append("	<input type=\"radio\" name=\"").append(_tagName).append("\" id=\"").append(_tagName).append("_0").append("\" ").append(" class=\"").append(_classOpt).append("\" ").append(_attrOpt);
								tag.append(" />");
								tag.append("	<label class=\"form-check-label\" for=\"").append(_tagName).append("_0").append("\">").append(_def).append("</label>");
								tag.append("</div>");
							}
						}
						
						tag.append("<div class=\"form-check form-check-inline form-check-reverse\">");
						tag.append("	<input type=\"radio\" name=\"").append(_tagName).append("\" value=\"").append(codeVO.getCode()).append("\" id=\"").append(_tagName).append("_").append(totalTag).append("\" ").append(" class=\"").append(_classOpt).append("\" ").append(_attrOpt);
	
						if(arrCheck!=-1) {
							// 배열 처리 일 경우
							for(int k=0;k<_value.split(delim).length;k++) {
								if( codeVO.getCode().equals(_value.split(delim)[k]) ){
									tag.append(" checked=\"checked\"");
								}
							}
						}else {
							// 배열 처리가 아닐 경우
							if( codeVO.getCode().equals(_value) ){
								tag.append(" checked=\"checked\"");
							}
						}
	
						tag.append(" />");
						tag.append("	<label class=\"form-check-label\" for=\"").append(_tagName).append("_").append(totalTag).append("\">").append(codeVO.getCodeNm()).append("</label>");
						tag.append("</div>");
						totalTag++;
					}
				}
			}
		}
		
		return tag.toString();
	}
	
	public static String codeSelectTagStyle1(String _tblCd, List<CodeVO> _codeLst, String _tagName, String _classOpt, String _attrOpt, String _grpCd, String _value, String _def){

		int totalTag = 1;
		int listSize = 0;
		if(_codeLst != null) {
			listSize = _codeLst.size();
		}
		CodeVO codeVO = null;
		StringBuffer tag = new StringBuffer();

		tag.append("<select name="+_tagName+" class=\"").append(_classOpt).append("\" "+_attrOpt+">");
		for(int i=0;i<listSize;i++){
			codeVO = (CodeVO)_codeLst.get(i);
			if(codeVO!=null){
				if(codeVO.getTblCd().equals(_tblCd)) {
					
					if(codeVO.getGrpCd().equals(_grpCd)){

						if(!_def.equals("")){
							if(totalTag==1){
						   		tag.append("<option value=\"\">");
								tag.append(_def);
								tag.append("</option>");
							}
						}
						tag.append("<option value=\"").append(codeVO.getCode()).append("\"");
						if( codeVO.getCode().equals(_value) ){
							tag.append(" selected");
						}
						tag.append(">");
						tag.append(codeVO.getCodeNm());
						tag.append("</option>");

						totalTag++;
					}					
					
				}

			}
		}
		tag.append("</select>\r\n");
		
		return tag.toString();
	}

	
	public static String codeCheckboxTagStyle1(String _tblCd, List<CodeVO> _codeLst, String _tagName, String _classOpt, String _attrOpt, String _grpCd, String _value, String _def){

		int totalTag	= 1;
		int listSize	= 0;
		int arrCheck	= 0;
		String delim	= "@_@";
		arrCheck		= _value.split(delim).length;
		
		if(_codeLst != null) {
			listSize = _codeLst.size();
		}
		CodeVO codeVO = null;
		StringBuffer tag = new StringBuffer();

		for(int i=0;i<listSize;i++){
			codeVO = (CodeVO)_codeLst.get(i);
			if(codeVO!=null){

				if(codeVO.getTblCd().equals(_tblCd)) {

					if(codeVO.getGrpCd().equals(_grpCd)){
						
						if(!_def.equals("")){
							if(totalTag==1){
								
								tag.append("<div class=\"form-check form-check-inline\">");
								tag.append("	<input type=\"checkbox\" name=\"").append(_tagName).append("\" id=\"").append(_tagName).append("_0").append("\" ").append(" class=\"").append(_classOpt).append("\" ").append(_attrOpt);
								tag.append(" />");
								tag.append("	<label class=\"form-check-label\" for=\"").append(_tagName).append("_0").append("\">").append(_def).append("</label>");
								tag.append("</div>");
							}
						}
						
						tag.append("<div class=\"form-check form-check-inline\">");
						tag.append("	<input type=\"checkbox\" name=\"").append(_tagName).append("\" value=\"").append(codeVO.getCode()).append("\" id=\"").append(_tagName).append("_").append(totalTag).append("\" ").append(" class=\"").append(_classOpt).append("\" ").append(_attrOpt);
						
						if(arrCheck!=-1) {
							// 배열 처리 일 경우
							for(int k=0;k<_value.split(delim).length;k++) {
								if( codeVO.getCode().equals(_value.split(delim)[k]) ){
									tag.append(" checked=\"checked\"");
								}
							}
						}else {
							// 배열 처리가 아닐 경우
							if( codeVO.getCode().equals(_value) ){
								tag.append(" checked=\"checked\"");
							}
						}
	
						tag.append(" />");
						tag.append("	<label class=\"form-check-label\" for=\"").append(_tagName).append("_").append(totalTag).append("\">").append(codeVO.getCodeNm()).append("</label>");
						tag.append("</div>");
						
						totalTag++;
					}
				}
			}
		}
		
		return tag.toString();
	}

}