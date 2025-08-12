package dexcore.bbs.service;

import java.util.List;

import dexcore.bbs.vo.BbsSearchVO;
import dexcore.bbs.vo.BbsVO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;

public interface BbsService {

	List<BbsSearchVO> bbsSearchLst(BbsSearchVO _vo1);

	BbsVO bbsSel(BbsVO _vo1);

	int bbsSearchCnt(BbsSearchVO _vo1);

	int bbsIns(BbsVO _vo1, FileTempVO _vo2);

	int bbsUpd(BbsVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int bbsInquiryPlusUpd(BbsVO _vo1);

	int bbsDel(BbsVO _vo1);

}
