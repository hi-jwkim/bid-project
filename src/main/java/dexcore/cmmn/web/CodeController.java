package dexcore.cmmn.web;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dexcore.cmmn.service.CodeGroupService;
import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.service.validate.CodeGroupValidator;
import dexcore.cmmn.service.validate.CodeValidator;
import dexcore.cmmn.vo.CodeGroupSearchVO;
import dexcore.cmmn.vo.CodeGroupVO;
import dexcore.cmmn.vo.CodeVO;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.HttpUtil;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.util.XssUtil;
import dexcore.common.vo.PagingInfo;

@Controller
public class CodeController {

	@Autowired
	private CodeService codeService;
	
	@Autowired
	private CodeGroupService codeGroupService;
	
	/**
	 * 코드 그룹 조회
	 * @param _codeGroupSearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/cmmn/code/group/lst.do")
	public String codeGroupLst(CodeGroupSearchVO _codeGroupSearchVO, ModelMap _model) {

		List<CodeVO> codeAllLst = codeService.codeLst(new CodeVO("CODE_GROUP".split(","), "TBL_CD".split(",")));

		PagingInfo pagingInfo = new PagingInfo(_codeGroupSearchVO);
		
		pagingInfo.setTotalRecord(codeGroupService.codeGroupSearchCnt(_codeGroupSearchVO));
		pagingInfo.setDataList(codeGroupService.codeGroupSearchLst(_codeGroupSearchVO));
		pagingInfo.setAction("/cmmn/code/group/lst.do");
		pagingInfo.setParameter(HttpUtil.getParameter("grpCd,grpNm,code,codeNm", _codeGroupSearchVO));
		
		_model.addAttribute("pagingInfo",	pagingInfo);
		_model.addAttribute("codeAllLst",	codeAllLst);
		
		return "cmmn.code.group.lst";
	}

	
	/**
	 * 코드 그룹 상세
	 * @param _model
	 * @param _codeGroupVO
	 * @param _codeVO
	 * @return
	 */
	@GetMapping("/cmmn/code/group/sel.do")
	public String codeGroupSel(CodeGroupVO _codeGroupVO, CodeVO _codeVO, ModelMap _model) {
	
		CodeGroupVO codeGroupSelVO = codeGroupService.codeGroupSel(_codeGroupVO);
		
		List<CodeVO> codeLst	= codeService.codeLst(_codeVO);
		List<CodeVO> codeAllLst = codeService.codeLst(new CodeVO("CMMN".split(","), "USE_YN".split(",")));

		
		_model.addAttribute("codeGroup",	codeGroupSelVO);
		_model.addAttribute("codeLst",		codeLst);
		_model.addAttribute("codeAllLst",	codeAllLst);
		
		return "cmmn.code.group.sel";
	}
	
	
	
	/************************************************************
	** REST API
	*************************************************************/
	@RestController
	public class RestCodeController {

		/**
		 * 그룹 중복 확인
		 * @param _roleVO
		 * @param _model
		 * @return
		 */
		@PostMapping("/cmmn/code/group/cd/check.do")
		public HashMap<String, Object> grpCdCheck(CodeGroupVO _codeGroupVO, ModelMap _model) {
			
			HashMap<String, Object> data = new HashMap<String, Object>();
			
			CodeGroupVO codeGroupSel = codeGroupService.codeGroupSel(_codeGroupVO);
			
			if(codeGroupSel!=null) {
				data.put("codeGroupCnt",	1);
			}else {
				data.put("codeGroupCnt",	0);
			}

			return ValidatorUtil.resultSuccess(1, data);
		}
		
		/**
		 * 그룹 상세
		 * @param _codeGroupVO
		 * @return
		 */
		@PostMapping("/cmmn/code/group/sel.do")
		public CodeGroupVO codeGroupSelAJAX(CodeGroupVO _codeGroupVO) {
			return codeGroupService.codeGroupSel(_codeGroupVO);
		}

		/**
		 * 그룹 등록
		 * @param _codeGroupVO
		 * @param _result
		 * @return
		 */
		@PostMapping("/cmmn/code/group/ins.do")
		public HashMap<String, Object> codeGroupInsAJAX(CodeGroupVO _codeGroupVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new CodeGroupValidator().validate(_codeGroupVO, _result); 
			CodeGroupVO codeGroupSel = codeGroupService.codeGroupSel(_codeGroupVO);
			if(codeGroupSel!=null) {
				_result.rejectValue("grpCd", "grpCd 오류");
			}
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_codeGroupVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_codeGroupVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = codeGroupService.codeGroupIns(_codeGroupVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}
	

		/**
		 * 그룹 수정
		 * @param _codeGroupVO
		 * @param _result
		 * @return
		 */
		@PostMapping("/cmmn/code/group/upd.do")
		public HashMap<String, Object> codeGroupUpdAJAX(CodeGroupVO _codeGroupVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new CodeGroupValidator().validate(_codeGroupVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_codeGroupVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = codeGroupService.codeGroupUpd(_codeGroupVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}		
		
		/**
		 * 코드 그룹 삭제
		 * @param _codeGroupVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/code/group/del.do")
		public HashMap<String, Object> codeGroupDelAJAX(CodeGroupVO _codeGroupVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new CodeGroupValidator().validate(_codeGroupVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_codeGroupVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = codeGroupService.codeGroupDel(_codeGroupVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}		

		/**
		 * 코드 상세
		 * @param _codeVO
		 * @return
		 */
		@PostMapping("/cmmn/code/sel.do")
		public CodeVO codeSelAJAX(CodeVO _codeVO) {
			
			CodeVO codeSel = codeService.codeSel(_codeVO);
			codeSel.setCodeNm(XssUtil.unescape(codeSel.getCodeNm()));
			codeSel.setMemo(XssUtil.unescape(codeSel.getMemo()));
			
			return codeSel;
		}

		/**
		 * 코드 중복 체크
		 * @param _userVO
		 * @return
		 */
		@PostMapping("/cmmn/code/check.do")
		public HashMap<String, Object> userIdCheck(CodeVO _codeVO) {
			
			HashMap<String, Object> data = new HashMap<String, Object>();

			int codeCnt = codeService.codeCnt(_codeVO);

			data.put("codeCnt",	codeCnt);
			
			return ValidatorUtil.resultSuccess(1, data);
		}

		/**
		 * 코드 등록
		 * @param _codeVO
		 * @param _result
		 * @return
		 */
		@PostMapping("/cmmn/code/ins.do")
		public HashMap<String, Object> codeInsAJAX(CodeVO _codeVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new CodeValidator().validate(_codeVO, _result); 
			CodeVO codeSel = codeService.codeSel(_codeVO);
			if(codeSel!=null) {
				_result.rejectValue("code", "코드 오류");
			}
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_codeVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_codeVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				int result = codeService.codeIns(_codeVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 코드 수정
		 * @param _codeVO
		 * @param _result
		 * @return
		 */
		@PostMapping("/cmmn/code/upd.do")
		public HashMap<String, Object> codeUpdAJAX(CodeVO _codeVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new CodeValidator().validate(_codeVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				_codeVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = codeService.codeUpd(_codeVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}


		/**
		 * 코드 삭제
		 * @param _codeVO
		 * @return
		 */
		@PostMapping("/cmmn/code/del.do")
		public HashMap<String, Object> codeDelAJAX(CodeVO _codeVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_codeVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = codeService.codeDel(_codeVO);
			return ValidatorUtil.resultSuccess(result);
		}

		/**
		 * 코드 순서 저장
		 * @param _codeVO
		 * @return
		 */
		@PostMapping("/cmmn/code/orders/upd.do")
		public HashMap<String, Object> codeOrdersUpdAJAX(CodeVO _codeVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_codeVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = codeService.codeOrdersUpd(_codeVO);
			return ValidatorUtil.resultSuccess(result);
		}
	
	}

}
