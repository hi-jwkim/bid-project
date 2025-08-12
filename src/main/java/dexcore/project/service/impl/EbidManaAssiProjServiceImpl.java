package dexcore.project.service.impl;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.EbidManaAssiProjService;
import dexcore.project.vo.EbidManaAssiProjVO;

@Service("ebidManaAssiProjService")
public class EbidManaAssiProjServiceImpl extends EgovAbstractServiceImpl implements EbidManaAssiProjService{

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;

	/**
	 * 매니저에게 할당된 프로젝트 개수 조회
	 *
	 * @param _ebidManaAssiProjVO
	 * @return
	 */
	@Override
	public int ebidManaAssiProjCnt(EbidManaAssiProjVO _ebidManaAssiProjVO){
		return projectDAO.ebidManaAssiProjCnt(_ebidManaAssiProjVO);
	}
	
}
