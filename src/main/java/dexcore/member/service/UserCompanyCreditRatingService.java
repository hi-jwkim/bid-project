package dexcore.member.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyCreditRatingVO;

public interface UserCompanyCreditRatingService {

	List<UserCompanyCreditRatingVO> userCompanyCreditRatingLst(UserCompanyCreditRatingVO _vo1);

	UserCompanyCreditRatingVO userCompanyCreditRatingSel(UserCompanyCreditRatingVO _vo1);

	int userCompanyCreditRatingIns(UserCompanyCreditRatingVO _vo1, FileTempVO _vo2);

	int userCompanyCreditRatingUpd(UserCompanyCreditRatingVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int userCompanyCreditRatingDel(UserCompanyCreditRatingVO _vo1);

	int userCompanyCreditYearCnt(UserCompanyCreditRatingVO _vo1);

}