package dexcore.cmmn.web;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dexcore.cmmn.service.HandlingItemService;
import dexcore.cmmn.service.validate.HandlingItemValidator;
import dexcore.cmmn.vo.HandlingItemVO;
import dexcore.common.security.SecurityUser;
import dexcore.common.util.ValidatorUtil;

@Controller
@Slf4j
public class HandlingItemController {

	@Autowired
	private HandlingItemService handlingItemService;
	
	
	/**
	 * 취급 항목
	 * @param _handlingItemVO
	 * @param _model
	 * @return
	 */
	@GetMapping("/cmmn/handling/item/lst.do")
	public String handlingItemLst(HandlingItemVO _handlingItemVO, ModelMap _model) {

		if(StringUtils.defaultString(_handlingItemVO.getViewType()).equals("none")) {

			List<HandlingItemVO> handlingItemLst	= handlingItemService.handlingItemLst(_handlingItemVO);

			if(StringUtils.isNotEmpty(_handlingItemVO.getCtgrUpId())){
				_handlingItemVO.setCtgrId(_handlingItemVO.getCtgrUpId());
				List<HandlingItemVO> handlingItemPathLst = (List<HandlingItemVO>)handlingItemService.handlingItemPathLst(_handlingItemVO);
				_model.addAttribute("handlingItemPathLst", handlingItemPathLst);
				_model.addAttribute("ctgrUpId", _handlingItemVO.getCtgrUpId());
			}

			_model.addAttribute("handlingItemLst",	handlingItemLst);

			return "cmmn.handling.item.none.lst";

		}else {
			// 처음 페이지 접근 시 요청하는 controller
			HandlingItemVO handlingItemVO = new HandlingItemVO();
			List<HandlingItemVO> handlingItemEntiretyLst = handlingItemService.handlingItemEntiretyLst(handlingItemVO);
			_model.addAttribute("handlingItemEntiretyLst", handlingItemEntiretyLst);

			return "cmmn.handling.item.lst";

		}
	}

	@GetMapping("/cmmn/handling/item/tree/lst.do")
	public String handlingItemTreePartial(ModelMap _model) {

		HandlingItemVO handlingItemVO = new HandlingItemVO();
		List<HandlingItemVO> handlingItemEntiretyLst = handlingItemService.handlingItemEntiretyLst(handlingItemVO);
		_model.addAttribute("handlingItemEntiretyLst", handlingItemEntiretyLst);

		return "cmmn.handling.item.tree.lst";  // ★ tbody 전용 JSP
	}

	
	
	/************************************************************
	** REST API
	*************************************************************/
	@RestController
	public class RestHandlingItemController {

		/**
		 * 취급항목 목록
		 * @param _handlingItemVO
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/lst.do")
		public List<HandlingItemVO> handlingItemLstAJAX() {
			return handlingItemService.handlingItemEntiretyLst(null);
		}
		

		/**
		 * 취급항목 상세
		 * @param _handlingItemVO
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/sel.do")
		public HandlingItemVO handlingItemSelAJAX(HandlingItemVO _handlingItemVO) {
			return handlingItemService.handlingItemSel(_handlingItemVO);
		}

		/**
		 * 취급항목 등록
		 * @param _handlingItemVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/ins.do")
		public HashMap<String, Object> handlingItemInsAJAX(HandlingItemVO _handlingItemVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new HandlingItemValidator().validate(_handlingItemVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				
				_handlingItemVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				_handlingItemVO.setReguser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = handlingItemService.handlingItemIns(_handlingItemVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}

		
		/**
		 * 취급항목 수정
		 * @param _handlingItemVO
		 * @param _result
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/upd.do")
		public HashMap<String, Object> handlingItemUpdAJAX(HandlingItemVO _handlingItemVO, BindingResult _result, @AuthenticationPrincipal SecurityUser _securityUser) {
			new HandlingItemValidator().validate(_handlingItemVO, _result); 
			if (_result.hasErrors()) {
				return ValidatorUtil.resultError(_result);
			}else{
				
				_handlingItemVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
				
				int result = handlingItemService.handlingItemUpd(_handlingItemVO);
				
				return ValidatorUtil.resultSuccess(result);
			}
		}
		

		/**
		 * 취급항목 삭제
		 * @param _handlingItemVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/del.do")
		public HashMap<String, Object> handlingItemDelAJAX(HandlingItemVO _handlingItemVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			_handlingItemVO.setUpduser(_securityUser.getUserInfoVO().getUserKey());
			int result = handlingItemService.handlingItemDel(_handlingItemVO);
			return ValidatorUtil.resultSuccess(result);
		}


		/**
		 * 순서 변경
		 * @param _handlingItemVO
		 * @param _securityUser
		 * @return
		 */
		@PostMapping("/cmmn/handling/item/orders/upd.do")
		public HashMap<String, Object> handlingItemOrdersUpdAJAX(HandlingItemVO _handlingItemVO, @AuthenticationPrincipal SecurityUser _securityUser) {
			int result = handlingItemService.handlingItemOrdersUpd(_handlingItemVO);
			return ValidatorUtil.resultSuccess(result);
		}


		/**
		 * 취급항목 hier level( depth ) 조회
		 */
		@GetMapping("/cmmn/handling/item/lvl.do")
		public HashMap<String, Object> handlingItemLvlAJAX(String ctgrId) {
			Integer itemLevel = handlingItemService.handlingItemHierLvl(ctgrId);

			return ValidatorUtil.resultSuccess(1, itemLevel);
		}
	}
}