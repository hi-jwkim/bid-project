package dexcore.project.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.cmmn.vo.MailVO;
import dexcore.project.vo.ProjectBidCnoMailVO;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.ProjectBidCnoService;
import dexcore.project.vo.ProjectBidCnoEstimateVO;
import dexcore.project.vo.ProjectBidCnoVO;
import dexcore.project.vo.ProjectBidVO;

@Service("projectBidCnoService")
public class ProjectBidCnoServiceImpl extends EgovAbstractServiceImpl implements ProjectBidCnoService{

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;
	@Autowired ProjectBidCnoService projectBidCnoService;
	@Autowired MailService mailService;
	@Autowired MailQueueService mailQueueService;
	
	@Override
	public List<ProjectBidCnoVO> projectBidCnoLst(ProjectBidCnoVO _projectBidCnoVO){
		return projectDAO.projectBidCnoLst(_projectBidCnoVO);
	}

	public List<ProjectBidCnoVO> projectBidCnoAvailableLst(ProjectBidCnoVO _projectBidCnoVO){
		return projectDAO.projectBidCnoAvailableLst(_projectBidCnoVO);
	}
	
	public ProjectBidCnoVO projectBidCnoSel(ProjectBidCnoVO _projectBidCnoVO){
		return projectDAO.projectBidCnoSel(_projectBidCnoVO);
	}

	@Override
	// 견적 참여업체
	public List<ProjectBidCnoMailVO> projectBidInitCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO) {
		return projectDAO.projectBidInitCnoLst(_projectBidCnoMailVO);
	}
	@Override
	// 재견적 참여업체
	public List<ProjectBidCnoMailVO> projectBidReCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO) {
		return projectDAO.projectBidReCnoLst(_projectBidCnoMailVO);
	}
	@Override
	// 최종견적 참여업체
	public List<ProjectBidCnoMailVO> projectBidFinalCnoLst(ProjectBidCnoMailVO _projectBidCnoMailVO) {
		return projectDAO.projectBidFinalCnoLst(_projectBidCnoMailVO);
	}

	/**
	 * 업체 추가
	 *
	 * @param _projectBidCnoVO
	 * @return
	 */
	@Override
	public int projectBidCnoIns(ProjectBidCnoVO _projectBidCnoVO){
		
		int result = 0;
		if(_projectBidCnoVO.getArrCno()!=null) {

			ProjectBidCnoVO projectBidCnoVO					= null;
			ProjectBidCnoVO projectBidCnoSel				= null;
			ProjectBidCnoEstimateVO projectBidCnoEstimateVO = null;
			for(int i=0;i<_projectBidCnoVO.getArrCno().length;i++) {
				projectBidCnoVO = new ProjectBidCnoVO();
				projectBidCnoVO.setProjectNo(_projectBidCnoVO.getProjectNo());
				projectBidCnoVO.setBidNo(_projectBidCnoVO.getBidNo());
				projectBidCnoVO.setCno(_projectBidCnoVO.getArrCno()[i]);
				projectBidCnoVO.setUpduser(_projectBidCnoVO.getUpduser());
				projectBidCnoVO.setReguser(_projectBidCnoVO.getReguser());
				
				projectBidCnoSel = projectDAO.projectBidCnoSel(projectBidCnoVO);
				if(projectBidCnoSel==null) {

					projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
					projectBidCnoEstimateVO.setProjectNo(_projectBidCnoVO.getProjectNo());
					projectBidCnoEstimateVO.setBidNo(_projectBidCnoVO.getBidNo());
					projectBidCnoEstimateVO.setBidOrder(_projectBidCnoVO.getBidOrder());
					projectBidCnoEstimateVO.setCno(_projectBidCnoVO.getArrCno()[i]);
					projectBidCnoEstimateVO.setUpduser(_projectBidCnoVO.getReguser());
					projectBidCnoEstimateVO.setReguser(_projectBidCnoVO.getReguser());

					result += projectDAO.projectBidCnoRegdateIns(projectBidCnoVO);
					projectDAO.projectBidCnoEstimateIns(projectBidCnoEstimateVO);
					
				}
				
			}
		}
		
		return result;
	}

	/**
	 * 견적 포기
	 *
	 * @param _projectBidCnoVO
	 * @return
	 */
	@Override
	public int projectBidCnoGiveupUpd(ProjectBidCnoVO _projectBidCnoVO){

		ProjectBidVO projectBidVO = new ProjectBidVO();
		projectBidVO.setProjectNo(_projectBidCnoVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoVO.getBidNo());
		
		int result = 0;
		
		if(projectBidVO!=null) {

			ProjectBidVO projectBidSel	= projectDAO.projectBidSel(projectBidVO);

			if(projectBidSel!=null) {
				
				if(projectBidSel.getBidType().equals("02")) {
					// 지명입찰(bidType == 02)일 경우에만 견적포기 가능.
					if(projectBidSel.getBidOrder().equals(0)) {
						// 해당 협력업체가 견적서를 제출하지 않은 상태에서만 견적포기 가능.
						result = projectDAO.projectBidCnoGiveupUpd(_projectBidCnoVO);
						
						List<ProjectBidCnoVO> projectBidCnoLst = projectDAO.projectBidCnoLst(_projectBidCnoVO);						
						if(projectBidCnoLst.size() > 0) {
							// 해당 협력업체가 견적서를 제출하지않았는지 한번 더 체크

							int cnoOutCount = 0;
							ProjectBidCnoVO projectBidCnoVO = null;
							for(int i=0;i<projectBidCnoLst.size();i++) {
								projectBidCnoVO = projectBidCnoLst.get(i);
								if(projectBidCnoVO != null) {
									if(StringUtils.defaultString(projectBidCnoVO.getCnoState()).equals("O")) {
										cnoOutCount++;
									}
								}
							}

							// 모든 업체가 견적 포기할 경우 바로 유찰 처리
							if(projectBidCnoLst.size() == cnoOutCount) {
								projectBidSel.setBidState("RT");
								result += projectDAO.projectBidStateUpd(projectBidSel);
								// TODO : 유찰 안내 메일 추가 필요할 경우 여기에 추가
							} else {
								// 마지막 업체가 견적을 포기했을 때 메일 전송 ( BID-02-01 )
								ProjectBidCnoMailVO cnoLstSearchParam = new ProjectBidCnoMailVO();
								cnoLstSearchParam.setProjectNo(projectBidSel.getProjectNo());
								cnoLstSearchParam.setBidNo(projectBidSel.getBidNo());

								if(result > 0) {
									MailVO searchParam = MailVO.builder().projectNo(projectBidSel.getProjectNo()).bidNo(projectBidSel.getBidNo()).build();

									int currentCnt = mailService.mailDataLst(searchParam).stream()
											.filter(data -> Optional.ofNullable(data.getCnoState()).isEmpty() && Optional.ofNullable(data.getBidMoney()).isPresent())
											.collect(Collectors.toList())
											.size();

									int totalCnt = projectBidCnoService.projectBidCnoAvailableLst(ProjectBidCnoVO.builder()
											.projectNo(projectBidSel.getProjectNo())
											.bidNo(projectBidSel.getBidNo())
											.build()).size();
									if(totalCnt == currentCnt) {
										// 견적제출 가능한 업체 수 == 참여한 업체 수 일경우 견적제출 완료 안내 메일 전송
										MailVO mailData = mailService.mailDataSel(searchParam);
										HashMap<String, String> fileInfo =
												mailService.makeSubmitCompleteNotifyForm(MailVO.builder()
														.mailFormType("BID-02-01")
														.projectNo(mailData.getProjectNo())
														.projectName(mailData.getProjectName())
														.bidNo(mailData.getBidNo())
														.bidName(mailData.getBidName())
														.bidBegin(mailData.getBidBegin())
														.bidEnd(mailData.getBidEnd())
														.createName(mailData.getCreateName())
														.createEmail(mailData.getCreateEmail())
														.companyKor(mailData.getCompanyKor())
														.companyEmail(mailData.getCompanyEmail())
														.build());

										if (fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
											String group = UUID.randomUUID().toString();
											mailQueueService.mailQueueIns(MailQueueVO.builder()
													.group(group)
													.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 견적 제출 완료 안내")
													.receiverId(mailData.getCreateUno())
													.receiverEmail(mailData.getCreateEmail())
													.receiverType("TO")
													.opt1("BID-02-01")
													.opt2(String.valueOf(mailData.getProjectNo()))
													.opt3(String.valueOf(mailData.getBidNo()))
													.refDirPath(fileInfo.get("dirPath"))
													.refFileName(fileInfo.get("fileName"))
													.build());
										}

									}
								}
							}


						}
					}
				}
			}
		}
		
		return result;
	}

	@Override
	public int projectBidCnoStateUpd(ProjectBidCnoVO _projectBidCnoVO){
		return projectDAO.projectBidCnoStateUpd(_projectBidCnoVO);
	}

}
