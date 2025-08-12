package dexcore.project.dao;


import java.sql.Timestamp;
import java.util.List;

import dexcore.project.vo.*;
import org.springframework.stereotype.Repository;

import dexcore.common.dao.DefualtAbstractMapper;


@Repository("projectDAO")
public class ProjectDAO extends DefualtAbstractMapper{

	/********************************************
	 *** PROJECT
	 ********************************************/
	public List<ProjectSearchVO> projectSearchLst(ProjectSearchVO _vo1){
		return selectList("ProjectDAO.projectSearchLst", _vo1);
	}
	
	public List<ProjectVO> projectLst(ProjectVO _vo1){
		return selectList("ProjectDAO.projectLst", _vo1);
	}
	
	public ProjectVO projectSel(ProjectVO _vo1){
		return selectOne("ProjectDAO.projectSel", _vo1);
	}
	
	public int projectSearchCnt(ProjectSearchVO _vo1){
		return selectOne("ProjectDAO.projectSearchCnt", _vo1);
	}
	
	/********************************************
	 *** PROJECT BID
	 ********************************************/
	public List<ProjectBidSearchVO> projectBidSearchLst(ProjectBidSearchVO _vo1){
		return selectList("ProjectDAO.projectBidSearchLst", _vo1);
	}

	public List<ProjectBidVO> projectBidSchedulingLst(ProjectBidVO _vo1){
		return selectList("ProjectDAO.projectBidSchedulingLst", _vo1);
	}

	public List<ProjectBidVO> projectBidBeginLst() {
		return selectList("ProjectDAO.projectBidBeginLst");
	}

	public List<ProjectBidVO> projectBidBeginLst(String bidBegin) {
		return selectList("ProjectDAO.projectBidBeginLst", bidBegin);
	}

	public List<ProjectBidVO> projectBidEndLst() {
		return selectList("ProjectDAO.projectBidEndLst");
	}

	public List<ProjectBidVO> projectBidEndLst(String bidEnd) {
		return selectList("ProjectDAO.projectBidEndLst", bidEnd);
	}

	public ProjectBidVO projectBidSel(ProjectBidVO _vo1){
		return selectOne("ProjectDAO.projectBidSel", _vo1);
	}
	
	public int projectBidSearchCnt(ProjectBidSearchVO _vo1){
		return selectOne("ProjectDAO.projectBidSearchCnt", _vo1);
	}

	public int projectBidNo(ProjectBidVO _vo1){
		return selectOne("ProjectDAO.projectBidNo", _vo1);
	}

	public int projectBidIns(ProjectBidVO _vo1){
		return insert("ProjectDAO.projectBidIns", _vo1);
	}

	public int projectBidEstimateCloseUpd(ProjectBidVO _vo1){
		return insert("ProjectDAO.projectBidEstimateCloseUpd", _vo1);
	}
	
	public int projectBidUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidUpd", _vo1);
	}

	public int projectBidSummaryUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidSummaryUpd", _vo1);
	}

	public int projectBidStateUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidStateUpd", _vo1);
	}
	
	public int projectBidStateOrderUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidStateOrderUpd", _vo1);
	}
	
	public int projectBidOrderUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidOrderUpd", _vo1);
	}
	
	public int projectBidEstimateCloseOrderUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidEstimateCloseOrderUpd", _vo1);
	}
	
	public int projectBidEstimateOrderUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidEstimateOrderUpd", _vo1);
	}

	public int projectBidOrderStateUpd(ProjectBidVO _vo1){
		return update("ProjectDAO.projectBidOrderStateUpd", _vo1);
	}

	
	/********************************************
	 *** PROJECT BID PERIOD
	 ********************************************/
	public int projectBidPeriodIns(ProjectBidPeriodVO _vo1){
		return insert("ProjectDAO.projectBidPeriodIns", _vo1);
	}
	
	/********************************************
	 *** PROJECT BID CNO
	 ********************************************/
	public List<ProjectBidCnoVO> projectBidCnoLst(ProjectBidCnoVO _vo1){
		return selectList("ProjectDAO.projectBidCnoLst", _vo1);
	}
	
	public List<ProjectBidCnoVO> projectBidCnoAvailableLst(ProjectBidCnoVO _vo1){
		return selectList("ProjectDAO.projectBidCnoAvailableLst", _vo1);
	}

	public ProjectBidCnoVO projectBidCnoSel(ProjectBidCnoVO _vo1){
		return selectOne("ProjectDAO.projectBidCnoSel", _vo1);
	}

	public List<ProjectBidCnoMailVO> projectBidInitCnoLst(ProjectBidCnoMailVO _vo1) {
		return selectList("ProjectDAO.projectBidInitCnoLst", _vo1);
	}
	public List<ProjectBidCnoMailVO> projectBidReCnoLst(ProjectBidCnoMailVO _vo1) {
		return selectList("ProjectDAO.projectBidReCnoLst", _vo1);
	}
	public List<ProjectBidCnoMailVO> projectBidFinalCnoLst(ProjectBidCnoMailVO _vo1) {
		return selectList("ProjectDAO.projectBidFinalCnoLst", _vo1);
	}


	public int projectBidCnoIns(ProjectBidCnoVO _vo1){
		return insert("ProjectDAO.projectBidCnoIns", _vo1);
	}

	public int projectBidCnoRegdateIns(ProjectBidCnoVO _vo1){
		return insert("ProjectDAO.projectBidCnoRegdateIns", _vo1);
	}

	public int projectBidCnoStateUpd(ProjectBidCnoVO _vo1){
		return update("ProjectDAO.projectBidCnoStateUpd", _vo1);
	}

	public int projectBidCnoGiveupUpd(ProjectBidCnoVO _vo1){
		return update("ProjectDAO.projectBidCnoGiveupUpd", _vo1);
	}

	public int projectBidCnoDefaultStateUpd(ProjectBidCnoVO _vo1){
		return update("ProjectDAO.projectBidCnoDefaultStateUpd", _vo1);
	}

	public int projectBidCnoDel(ProjectBidCnoVO _vo1){
		return update("ProjectDAO.projectBidCnoDel", _vo1);
	}
	
	
	/********************************************
	 *** PROJECT BID CNO ESTIMATE
	 ********************************************/
	
	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst(ProjectBidCnoEstimateVO _vo1){
		return selectList("ProjectDAO.projectBidCnoEstimateLst", _vo1);
	}

	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateAvailableLst(ProjectBidCnoEstimateVO _vo1){
		return selectList("ProjectDAO.projectBidCnoEstimateAvailableLst", _vo1);
	}

	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateOrderLst(ProjectBidCnoEstimateVO _vo1){
		return selectList("ProjectDAO.projectBidCnoEstimateOrderLst", _vo1);
	}

	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimatePrevOrderLst(ProjectBidCnoEstimateVO _vo1){
		return selectList("ProjectDAO.projectBidCnoEstimatePrevOrderLst", _vo1);
	}

	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateAvailableMailLst(ProjectBidCnoEstimateVO _vo1){
		return selectList("ProjectDAO.projectBidCnoEstimateAvailableMailLst", _vo1);
	}

	public ProjectBidCnoEstimateVO projectBidCnoEstimateSel(ProjectBidCnoEstimateVO _vo1){
		return selectOne("ProjectDAO.projectBidCnoEstimateSel", _vo1);
	}

	public ProjectBidCnoEstimateVO projectBidCnoEstimateSbSel(ProjectBidCnoEstimateVO _vo1){
		return selectOne("ProjectDAO.projectBidCnoEstimateSbSel", _vo1);
	}

	public ProjectBidCnoEstimateVO projectBidCnoEstimateUniqueSel(ProjectBidCnoEstimateVO _vo1){
		return selectOne("ProjectDAO.projectBidCnoEstimateUniqueSel", _vo1);
	}
	
	public int projectBidCnoEstimateIns(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateIns", _vo1);
	}

	public int projectBidCnoEstimateUpd(ProjectBidCnoEstimateVO _vo1){
		return update("ProjectDAO.projectBidCnoEstimateUpd", _vo1);
	}

	public int projectBidCnoEstimateInappropriateInitUpd(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateInappropriateInitUpd", _vo1);
	}

	public int projectBidCnoEstimateInappropriateUpd(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateInappropriateUpd", _vo1);
	}

	public int projectBidCnoEstimateResultIns(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateResultIns", _vo1);
	}

	public int projectBidCnoEstimateStateUpd(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateStateUpd", _vo1);
	}
	
	public int projectBidCnoEstimateTempStateUpd(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateTempStateUpd", _vo1);
	}
	
	public int projectBidCnoEstimateDel(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateDel", _vo1);
	}
	
	public int projectBidCnoEstimateAllDel(ProjectBidCnoEstimateVO _vo1){
		return insert("ProjectDAO.projectBidCnoEstimateAllDel", _vo1);
	}

	
	/********************************************
	 *** PROJECT BID CNO FINAL ESTIMATE
	 ********************************************/
	public ProjectBidCnoFinalEstimateVO projectBidCnoFinalEstimateUniqueSel(ProjectBidCnoFinalEstimateVO _vo1){
		return selectOne("ProjectDAO.projectBidCnoFinalEstimateUniqueSel", _vo1);
	}
	
	/********************************************
	 *** EBID MANA ASSI PROJ
	 ********************************************/
	public int ebidManaAssiProjCnt(EbidManaAssiProjVO _vo1){
		return selectOne("ProjectDAO.ebidManaAssiProjCnt", _vo1);
	}

	/********************************************
	 *** PROJECT CONTRACT
	 ********************************************/
	public List<ProjectContractSearchVO> projectContractSearchLst(ProjectContractSearchVO _vo1){
		return selectList("ProjectDAO.projectContractSearchLst", _vo1);
	}

	public List<ProjectContractSearchVO> projectContractLst(ProjectContractSearchVO _vo1){
		return selectList("ProjectDAO.projectContractLst", _vo1);
	}

	public List<ProjectContractVO> projectContractSignLst() {
		return selectList("ProjectDAO.projectContractSignLst");
	}

	public List<ProjectContractVO> projectContractSignLst(String sigdate) {
		return selectList("ProjectDAO.projectContractSignLst", sigdate);
	}
	
	public List<ProjectContractSearchVO> projectContractSel(ProjectContractSearchVO _vo1){
		return selectList("ProjectDAO.projectContractSel", _vo1);
	}

	public ProjectContractSearchVO projectContractFinalSel(ProjectContractSearchVO _vo1){
		return selectOne("ProjectDAO.projectContractFinalSel", _vo1);
	}

	public int projectContractSearchCnt(ProjectContractSearchVO _vo1){
		return selectOne("ProjectDAO.projectContractSearchCnt", _vo1);
	}

	public int projectContractBidNoCnt(ProjectContractVO _vo1){
		return selectOne("ProjectDAO.projectContractBidNoCnt", _vo1);
	}

	public int projectContractNo(ProjectContractVO _vo1){
		return selectOne("ProjectDAO.projectContractNo", _vo1);
	}

	public int projectContractIns(ProjectContractVO _vo1){
		return insert("ProjectDAO.projectContractIns", _vo1);
	}

	public int projectContractUpd(ProjectContractVO _vo1){
		return insert("ProjectDAO.projectContractUpd", _vo1);
	}

	public int projectContractFinalOrderNoUpd(ProjectContractVO _vo1){
		return insert("ProjectDAO.projectContractFinalOrderNoUpd", _vo1);
	}

	public int projectContractStateUpd(ProjectContractVO _vo1){
		return insert("ProjectDAO.projectContractStateUpd", _vo1);
	}

	public String projectContractStateCode(ProjectContractSearchVO _vo1) {
		return selectOne("ProjectDAO.projectContractStateCode", _vo1);
	}

}