package dexcore.project.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.project.vo.ProjectBidCnoEstimateVO;

public interface ProjectBidCnoEstimateService {

	List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst(ProjectBidCnoEstimateVO _vo1);

	List<ProjectBidCnoEstimateVO> projectBidCnoEstimateAvailableLst(ProjectBidCnoEstimateVO _vo1);

	List<ProjectBidCnoEstimateVO> projectBidCnoEstimateOrderLst(ProjectBidCnoEstimateVO _vo1);
	
	ProjectBidCnoEstimateVO projectBidCnoEstimateUniqueSel(ProjectBidCnoEstimateVO _vo1);

	ProjectBidCnoEstimateVO projectBidCnoEstimateSbSel(ProjectBidCnoEstimateVO _vo1);

	int projectBidCnoEstimateIns(ProjectBidCnoEstimateVO _vo1, FileTempVO _vo2);

	int projectBidCnoEstimateInappropriateUpd(ProjectBidCnoEstimateVO _vo1);

	int projectBidCnoEstimateResultIns(ProjectBidCnoEstimateVO _vo1, FileTempVO _vo2, FileVO _vo3);

	int projectBidCnoFinalEstimateMoneyIns(ProjectBidCnoEstimateVO _vo1, FileTempVO _vo2);

	int projectBidCnoEliminateUpd(ProjectBidCnoEstimateVO _vo1);
	
	int projectBidCnoEliminateCancelUpd(ProjectBidCnoEstimateVO _vo1);
	
	int projectBidCnoFinalEstimateUpd(ProjectBidCnoEstimateVO _vo1);

	int projectBidCnoEstimateSuccessfulUpd(ProjectBidCnoEstimateVO _vo1);

}
