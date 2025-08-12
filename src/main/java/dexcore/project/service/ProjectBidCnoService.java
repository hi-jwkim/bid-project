package dexcore.project.service;

import java.util.List;

import dexcore.project.vo.ProjectBidCnoMailVO;
import dexcore.project.vo.ProjectBidCnoVO;

public interface ProjectBidCnoService {

	List<ProjectBidCnoVO> projectBidCnoLst(ProjectBidCnoVO _vo1);

	List<ProjectBidCnoVO> projectBidCnoAvailableLst(ProjectBidCnoVO _vo1);
	
	ProjectBidCnoVO projectBidCnoSel(ProjectBidCnoVO _vo1);

    // 견적 참여업체
    List<ProjectBidCnoMailVO> projectBidInitCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO);

	// 재견적 참여업체
	List<ProjectBidCnoMailVO> projectBidReCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO);

	// 최종견적 참여업체
	List<ProjectBidCnoMailVO> projectBidFinalCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO);

	int projectBidCnoIns(ProjectBidCnoVO _vo1);

	int projectBidCnoStateUpd(ProjectBidCnoVO _vo1);

	int projectBidCnoGiveupUpd(ProjectBidCnoVO _vo1);

}
