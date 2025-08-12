package dexcore.project.service;

import java.util.List;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.project.vo.ProjectBidCnoVO;
import dexcore.project.vo.ProjectBidSearchVO;
import dexcore.project.vo.ProjectBidVO;

public interface ProjectBidService {

	List<ProjectBidSearchVO> projectBidSearchLst(ProjectBidSearchVO _vo1);

	ProjectBidVO projectBidSel(ProjectBidVO _vo1);

	int projectBidSearchCnt(ProjectBidSearchVO _vo1);

	int projectBidIns(ProjectBidVO _vo1, ProjectBidCnoVO _vo2, FileTempVO _vo3);

	int projectBidApiIns(ProjectBidVO _vo1);

	int projectBidUpd(ProjectBidVO _vo1);

	int projectBidUpd(ProjectBidVO _vo1, ProjectBidCnoVO _vo2, FileTempVO _vo3, FileVO _vo4);

	int projectBidReservedTickerUpd(ProjectBidVO _vo1);

	int projectBidEstimateTerminationUpd(ProjectBidVO _vo1);

	int projectBidFinalEstimateTerminationUpd(ProjectBidVO _vo1);

	int projectBidReestimateUpd(ProjectBidVO _vo1);

	int projectBidLeStartUpd(ProjectBidVO _vo1);
	
	int projectBidLeEndUpd(ProjectBidVO _vo1);
	
}
