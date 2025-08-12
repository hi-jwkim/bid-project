package dexcore.member.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.member.vo.UserCompanyLicenseVO;

public interface UserCompanyLicenseService {

	List<UserCompanyLicenseVO> userCompanyLicenseLst(UserCompanyLicenseVO _vo1);

	UserCompanyLicenseVO userCompanyLicenseSel(UserCompanyLicenseVO _vo1);

	int userCompanyLicenseIns(UserCompanyLicenseVO _vo1, FileTempVO _vo2);

	int userCompanyLicenseUpd(UserCompanyLicenseVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int userCompanyLicenseDel(UserCompanyLicenseVO _vo1);

}