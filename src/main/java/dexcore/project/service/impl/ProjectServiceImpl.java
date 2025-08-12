package dexcore.project.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.ProjectService;
import dexcore.project.vo.ProjectSearchVO;
import dexcore.project.vo.ProjectVO;

@Service("projectService")
public class ProjectServiceImpl extends EgovAbstractServiceImpl implements ProjectService{

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;
	
	@Override
	public List<ProjectSearchVO> projectSearchLst(ProjectSearchVO _projectSearchVO){
		return projectDAO.projectSearchLst(_projectSearchVO);
	}
	
	@Override
	public List<ProjectVO> projectLst(ProjectVO _projectVO){
		return projectDAO.projectLst(_projectVO);
	}
	
	@Override
	public ProjectVO projectSel(ProjectVO _projectVO){
		return projectDAO.projectSel(_projectVO);
	}
	
	@Override
	public int projectSearchCnt(ProjectSearchVO _projectSearchVO){
		return projectDAO.projectSearchCnt(_projectSearchVO);
	}
	
}
