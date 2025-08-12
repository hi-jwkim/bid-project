package dexcore.cmmn.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import lombok.extern.slf4j.Slf4j;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.HandlingItemDAO;
import dexcore.cmmn.service.HandlingItemService;
import dexcore.cmmn.vo.HandlingItemVO;
import dexcore.common.util.SecurityUtil;

	
@Service("handlingItemService")
@Slf4j
public class HandlingItemServiceImpl extends EgovAbstractServiceImpl implements HandlingItemService {

	@Autowired
	private HandlingItemDAO handlingItemDAO;

	@Override
	public List<HandlingItemVO> handlingItemLst(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemLst(_handlingItemVO);
	}

	@Override
	public List<HandlingItemVO> handlingItemPathLst(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemPathLst(_handlingItemVO);
	}

	@Override
	public List<HandlingItemVO> handlingItemEntiretyLst(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemEntiretyLst(_handlingItemVO);
	}

	@Override
	public List<HandlingItemVO> handlingItemReverseEntiretyLst(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemReverseEntiretyLst(_handlingItemVO);
	}

	@Override
	public HandlingItemVO handlingItemSel(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemSel(_handlingItemVO);
	}

	@Override
	public int handlingItemIns(HandlingItemVO _handlingItemVO) {
		_handlingItemVO.setCtgrId(SecurityUtil.getUuid());
		return handlingItemDAO.handlingItemIns(_handlingItemVO);
	}

	@Override
	public int handlingItemUpd(HandlingItemVO _handlingItemVO) {
		return handlingItemDAO.handlingItemUpd(_handlingItemVO);
	}

	@Override
	public int handlingItemOrdersUpd(HandlingItemVO _handlingItemVO) {
		int result = 0;
		if (_handlingItemVO.getArrOrders() != null) {
			HandlingItemVO handlingItemVO = new HandlingItemVO();
			for (int i = 0; i < _handlingItemVO.getArrOrders().length; i++) {
				handlingItemVO.setCtgrId(_handlingItemVO.getArrCtgrId()[i]);
				handlingItemVO.setOrders(Integer.parseInt(_handlingItemVO.getArrOrders()[i]));
				handlingItemDAO.handlingItemOrdersUpd(handlingItemVO);
				result++;
			}
			if (result > 0) {
				result = 1;
			}
		}
		return result;
	}

	@Override
	public int handlingItemDel(HandlingItemVO _handlingItemVO) {
		/*
		 * 하위 카테고리가 있을 경우, 삭제 불가
		 */
		int result = 0;
		int subTotalCnt = handlingItemDAO.handlingItemSubCnt(_handlingItemVO);

		if (subTotalCnt == 0) {

			HandlingItemVO handlingItemSel = handlingItemDAO.handlingItemSel(_handlingItemVO);
			result = handlingItemDAO.handlingItemDel(_handlingItemVO);

			if (result > 0) {

				/*
				 * 순수 초기화, 순차저 번호로 지정
				 */
				handlingItemDAO.handlingItemOrdersInitUpd(handlingItemSel);
			}

		}

		return result;
	}

	@Override
	public List<HandlingItemVO> handlingItemHierLst(String ctgrCd) {
		List<HandlingItemVO> list = handlingItemDAO.handlingItemHierLst();

		List<HandlingItemVO> lvl1 = list.stream().filter(x -> x.getLvl() == 1).collect(Collectors.toList());
		List<HandlingItemVO> lvl2 = list.stream().filter(x -> x.getLvl() == 2).collect(Collectors.toList());
		List<HandlingItemVO> lvl3 = list.stream().filter(x -> x.getLvl() == 3).collect(Collectors.toList());
		List<HandlingItemVO> lvl4 = list.stream().filter(x -> x.getLvl() == 4).collect(Collectors.toList());

		List<HandlingItemVO> returnList = new ArrayList<>();

		lvl1.forEach(lv1 -> {
			lvl2.forEach(lv2 -> {
				if (lv1.getCtgrId().equals(lv2.getCtgrUpId())) {
					if (!lv1.getChildList().stream().map(x -> x.getCtgrId()).collect(Collectors.toList()).contains(lv2.getCtgrUpId())) {
						lv1.getChildList().add(lv2);
					}
					lvl3.forEach(lv3 -> {
						if (lv2.getCtgrId().equals(lv3.getCtgrUpId())) {
							if (!lv2.getChildList().stream().map(x -> x.getCtgrId()).collect(Collectors.toList()).contains(lv3.getCtgrUpId())) {
								lv2.getChildList().add(lv3);
							}
							lvl4.forEach(lv4 -> {
								if (lv3.getCtgrId().equals(lv4.getCtgrUpId())) {
									if (!lv3.getChildList().stream().map(x -> x.getCtgrId()).collect(Collectors.toList()).contains(lv4.getCtgrUpId())) {
										lv3.getChildList().add(lv4);
									}
								}
							});
						}
					});
				}
			});
			switch (ctgrCd) {
				case "srv":
					if(lv1.getCtgrId().equals("9bd05acd-a972-4b18-9201-fd57f2973bfb")) {
						returnList.add(lv1);
					}
					break;
				case "fac":
					if(lv1.getCtgrId().equals("ce046307-3b78-42f5-b3f4-f728e5310691")) {
						returnList.add(lv1);
					}
					break;
				case "cns":
					if(lv1.getCtgrId().equals("c2e97e4f-14b2-42ff-9318-5e8b7ac1b50e")) {
						returnList.add(lv1);
					}
					break;
				default:
					returnList.add(lv1);
			}
		});
		return returnList;
	}

	@Override
	public Integer handlingItemHierLvl(String ctgrId) {
		return handlingItemDAO.handlingItemHierLvl(ctgrId);
	}

}