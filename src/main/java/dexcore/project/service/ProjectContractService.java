package dexcore.project.service;

import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.project.vo.ProjectContractSearchVO;
import dexcore.project.vo.ProjectContractVO;

public interface ProjectContractService {

	List<ProjectContractSearchVO> projectContractSearchLst(ProjectContractSearchVO _vo1);

	List<ProjectContractSearchVO> projectContractLst(ProjectContractSearchVO _vo1);

	List<ProjectContractSearchVO> projectContractSel(ProjectContractSearchVO _projectContractSearchVO);

	ProjectContractSearchVO projectContractFinalSel(ProjectContractSearchVO _vo1);

	int projectContractSearchCnt(ProjectContractSearchVO _vo1);

	int projectContractBidNoCnt(ProjectContractVO _vo1);

	int projectContractIns(ProjectContractVO _vo1, FileTempVO _fileTempVO);

	int projectContractChangeIns(ProjectContractVO _vo1, FileTempVO _fileTempVO);

	int projectContractChangeApiIns(ProjectContractVO _vo1, ProjectContractSearchVO _vo2);

	int projectContractApiIns(ProjectContractVO _vo1);

	int projectContractUpd(ProjectContractVO _vo1, FileTempVO _fileTempVO, FileVO _fileVO);

	void projectContractDigitalError(String code, String msg, String userId, String projectNo, String contractNo);

	int projectContractStateUpd(ProjectContractVO _vo1);

	int projectContractCancelUpd(ProjectContractVO _vo1);

	String projectContractStateCode(ProjectContractSearchVO _vo1);

	HashMap<String, String> projectContractCancelApiUpd(ProjectContractVO _vo1);

	HashMap<String, Object> projectContractFileUpload(ProjectContractVO _vo1, HttpServletRequest _vo2);

	HashMap<String, Object> projectContractDigitalSign(ProjectContractVO _vo1, HttpServletRequest _vo2);

}
