package dexcore.bbs.web;



import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import dexcore.bbs.service.BbsService;
import dexcore.bbs.service.BbsTblService;
import dexcore.bbs.validate.BbsValidator;
import dexcore.bbs.vo.BbsSearchVO;
import dexcore.bbs.vo.BbsTblVO;
import dexcore.bbs.vo.BbsVO;
import dexcore.cmmn.service.CodeService;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.vo.CodeVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.HttpUtil;
import dexcore.common.util.PagingUtil;
import dexcore.common.util.ValidatorUtil;
import dexcore.common.vo.PagingInfo;

@Controller
public class BbsController {

	@Autowired
	private BbsService bbsService;

	@Autowired
	private BbsTblService bbsTblService;

	@Autowired
	private CodeService codeService;

	@Autowired
	private FileService fileService;

	/**
	 * 게시물 목록
	 * @param _bbsTblVO
	 * @param _bbsSearchVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/bbs/lst.do")
	public String bbsLst(BbsTblVO _bbsTblVO, BbsSearchVO _bbsSearchVO, ModelMap _model) {

		
		BbsTblVO bbsTblSel = bbsTblService.bbsTblSel(_bbsTblVO);
		
		if(bbsTblSel!=null) {
			
			PagingInfo pagingInfo = new PagingInfo(_bbsSearchVO);
			
			pagingInfo.setTotalRecord(bbsService.bbsSearchCnt(_bbsSearchVO));
			pagingInfo.setDataList(bbsService.bbsSearchLst(_bbsSearchVO));
			pagingInfo.setAction("/bbs/lst.do");
			pagingInfo.setParameter(HttpUtil.getParameter("tbl", _bbsSearchVO));
			
			_model.addAttribute("bbsTblSel",	bbsTblSel);
			_model.addAttribute("pagingInfo",	pagingInfo);
			
		}
		
		return "bbs.lst";
	}

	
	/**
	 * 게시물 상세
	 * @param _bbsTblVO
	 * @param _bbsVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/bbs/sel.do")
	public String bbsSel(BbsTblVO _bbsTblVO, BbsVO _bbsVO, ModelMap _model) {

		BbsVO bbsSel			= bbsService.bbsSel(_bbsVO);
		BbsTblVO bbsTblSel		= bbsTblService.bbsTblSel(_bbsTblVO);

		bbsService.bbsInquiryPlusUpd(_bbsVO);
		
		List<CodeVO> codeLst	= codeService.codeLst(new CodeVO("CMMN".split(","), "USE_YN".split(",")));

		if(bbsTblSel!=null) {

			if(bbsTblSel.getPdsYn().equals("Y")) {
				
				if(StringUtils.isNotEmpty(bbsSel.getLinkId())) {
				
					FileVO fileVO = new FileVO();
					fileVO.setLinkId(bbsSel.getLinkId());
					List<FileVO> fileLst = fileService.fileLst(fileVO);

					_model.addAttribute("fileLst", fileLst);

				}
				
			}
			
		}
		
		_model.addAttribute("bbsSel", 		bbsSel);
		_model.addAttribute("bbsTblSel",	bbsTblSel);
		_model.addAttribute("codeLst",		codeLst);
		
		return "bbs.sel";
	}


	/**
	 * 게시물 등록 화면
	 * @param _bbsTblVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/bbs/ins.do")
	public String bbsIns(BbsTblVO _bbsTblVO, ModelMap _model) {

		BbsTblVO bbsTblSel		= bbsTblService.bbsTblSel(_bbsTblVO);
		List<CodeVO> codeLst	= codeService.codeLst(new CodeVO("CMMN".split(","), "USE_YN".split(",")));
		
		_model.addAttribute("bbsTblSel",	bbsTblSel);
		_model.addAttribute("codeLst",		codeLst);
		
		return "bbs.ins";
	}

	
	/**
	 * 게시물 편집 화면
	 * @param _bbsTblVO
	 * @param _bbsVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/bbs/upd.do")
	public String bbsUpd(BbsTblVO _bbsTblVO, BbsVO _bbsVO, ModelMap _model) {

		BbsVO bbsSel			= bbsService.bbsSel(_bbsVO);
		BbsTblVO bbsTblSel		= bbsTblService.bbsTblSel(_bbsTblVO);
		List<CodeVO> codeLst	= codeService.codeLst(new CodeVO("CMMN".split(","), "USE_YN".split(",")));

		if(bbsTblSel!=null) {
			if(bbsTblSel.getPdsYn().equals("Y")) {
				if(StringUtils.isNotEmpty(bbsSel.getLinkId())) {
					FileVO fileVO = new FileVO();
					fileVO.setLinkId(bbsSel.getLinkId());
					List<FileVO> fileLst = fileService.fileLst(fileVO);

					_model.addAttribute("fileLst", fileLst);
				}
			}
		}
		
		_model.addAttribute("bbsSel", bbsSel);
		_model.addAttribute("bbsTblSel", bbsTblSel);
		_model.addAttribute("codeLst",	codeLst);
		
		return "bbs.upd";
	}

	
	/************************************************************
	** REST API
	*************************************************************/
	@RestController
	public class RestBbsController {
	
		/**
		 * 게시물 등록
		 * @param _bbsVO
		 * @param _fileTempVO
		 * @param _model
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/bbs/ins.do")
		public HashMap<String, Object> bbsInsAJAX(BbsVO _bbsVO, FileTempVO _fileTempVO, ModelMap _model, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new BbsValidator().validate(_bbsVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{

				HttpServletRequest req = ((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes()).getRequest();
				String ip = req.getHeader("X-Forwarded-For");
				if(Optional.ofNullable(ip).isEmpty()) {
					ip = req.getHeader("X-Real-IP");
				}
				_bbsVO.setIp(ip);

				_bbsVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_bbsVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				_fileTempVO.setReguser(_securityUser.getUserInfoVO().getUserKey());

				int result = bbsService.bbsIns(_bbsVO, _fileTempVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 게시물 수정
		 * @param _bbsVO
		 * @param _fileTempVO
		 * @param _fileVO
		 * @param _model
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/bbs/upd.do")
		public HashMap<String, Object> bbsUpdAJAX(BbsVO _bbsVO, FileTempVO _fileTempVO, FileVO _fileVO, ModelMap _model, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new BbsValidator().validate(_bbsVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				HttpServletRequest req = ((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes()).getRequest();
				String ip = req.getHeader("X-FORWARDED-FOR");
				if(ip == null){
					ip = req.getRemoteAddr();
				}
				_bbsVO.setIp(ip);
				_bbsVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_fileVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				int result = bbsService.bbsUpd(_bbsVO, _fileTempVO, _fileVO);
				return ValidatorUtil.resultSuccess(result);
			}
		}

		/**
		 * 게시물 삭제
		 * @param _bbsVO
		 * @param _model
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/bbs/del.do")
		public HashMap<String, Object> bbsDelAJAX(BbsVO _bbsVO, ModelMap _model, @AuthenticationPrincipal SecurityUser _securityUser) {
			HttpServletRequest req = ((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes()).getRequest();
			String ip = req.getHeader("X-FORWARDED-FOR");
			if(ip == null){
				ip = req.getRemoteAddr();
			}
			_bbsVO.setIp(ip);
			
			_bbsVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());

			int result = bbsService.bbsDel(_bbsVO);
			return ValidatorUtil.resultSuccess(result);
		}
		
	}	
	
}