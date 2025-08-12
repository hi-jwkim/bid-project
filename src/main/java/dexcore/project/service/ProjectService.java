package dexcore.project.service;

import java.util.List;

import dexcore.project.vo.ProjectSearchVO;
import dexcore.project.vo.ProjectVO;

public interface ProjectService {

	List<ProjectSearchVO> projectSearchLst(ProjectSearchVO _vo1);

	List<ProjectVO> projectLst(ProjectVO _vo1);

	ProjectVO projectSel(ProjectVO _vo1);

	int projectSearchCnt(ProjectSearchVO _vo1);

}
