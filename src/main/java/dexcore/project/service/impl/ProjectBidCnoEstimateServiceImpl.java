package dexcore.project.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import com.google.gson.Gson;
import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.*;
import dexcore.project.service.ProjectBidCnoService;
import dexcore.project.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.ProjectBidCnoEstimateService;

@Service("projectBidCnoEstimateService")
@Slf4j
public class ProjectBidCnoEstimateServiceImpl extends EgovAbstractServiceImpl implements ProjectBidCnoEstimateService{

	@Autowired
	private FileProp fileProp;
	
	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;

	@Autowired private ProjectBidCnoService projectBidCnoService;
	@Autowired private MailService mailService;
	@Autowired private MailQueueService mailQueueService;
	
	@Override
	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		return projectDAO.projectBidCnoEstimateLst(_projectBidCnoEstimateVO);
	}

	@Override
	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateAvailableLst(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		return projectDAO.projectBidCnoEstimateAvailableLst(_projectBidCnoEstimateVO);
	}
	
	@Override
	public List<ProjectBidCnoEstimateVO> projectBidCnoEstimateOrderLst(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		return projectDAO.projectBidCnoEstimateOrderLst(_projectBidCnoEstimateVO);
	}
	
	@Override
	public ProjectBidCnoEstimateVO projectBidCnoEstimateUniqueSel(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		return projectDAO.projectBidCnoEstimateUniqueSel(_projectBidCnoEstimateVO);
	}

	@Override
	public ProjectBidCnoEstimateVO projectBidCnoEstimateSbSel(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		return projectDAO.projectBidCnoEstimateSbSel(_projectBidCnoEstimateVO);
	}

	/**
	 * 협력업체 견적 정보 삽입
	 *
	 * 특이사항 : estimateOrder: 최종견적차수, 최종견적 단계가 아니거나 첫 최종견적 제출단계일경우 null
	 *
	 * @param _projectBidCnoEstimateVO
	 * @param _fileTempVO
	 * @return
	 */
	@Override
	public int projectBidCnoEstimateIns(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, FileTempVO _fileTempVO){

		int result = 0;
		
		/**
		 * 0차 > (첫) 견적이기 때문에 신규데이터 insert
		 * n차 > 재견적이기 때문에 기존데이터 update
		 */
		
		ProjectBidVO projectBidVO = new ProjectBidVO();
		projectBidVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(projectBidVO); 
		
		_projectBidCnoEstimateVO.setEstimateId(SecurityUtil.getUuid());

		if(projectBidSel!=null) {
			if(_projectBidCnoEstimateVO.getEstimateOrder() == null) {
				if(_projectBidCnoEstimateVO.getBidOrder() > 0) {
					// 재견적일 경우
					result += projectDAO.projectBidCnoEstimateUpd(_projectBidCnoEstimateVO);
				} else {
					// 견적일 경우
					result += projectDAO.projectBidCnoEstimateIns(_projectBidCnoEstimateVO);
					
					if(projectBidSel.getBidType().equals("01")) {
						// 공개입찰일 경우, 초기 견적 제출 시 BID_CNO 데이터 등록
						ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
						projectBidCnoVO.setProjectNo(projectBidSel.getProjectNo());
						projectBidCnoVO.setBidNo(projectBidSel.getBidNo());
						projectBidCnoVO.setCno(_projectBidCnoEstimateVO.getCno());
						
						projectDAO.projectBidCnoIns(projectBidCnoVO);
						
					}
				}
			} else {
				// 최종견적일 경우
				result += projectDAO.projectBidCnoEstimateIns(_projectBidCnoEstimateVO);
			}
			
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _projectBidCnoEstimateVO.getEstimateId());

			if(result > 0) {

				MailVO searchParam = MailVO.builder().projectNo(projectBidSel.getProjectNo()).bidNo(projectBidSel.getBidNo()).build();
				int currentCnt = (int) mailService.mailDataLst(searchParam).stream()
                        .filter(data -> Optional.ofNullable(data.getCnoState()).isEmpty() && Optional.ofNullable(data.getBidMoney()).isPresent()).count();

				int totalCnt = projectBidCnoService.projectBidCnoAvailableLst(ProjectBidCnoVO.builder()
								.projectNo(projectBidSel.getProjectNo())
								.bidNo(projectBidSel.getBidNo())
								.build()).size();

				if(currentCnt == totalCnt) {
					// 제출가능한 인원과 현재 인원이 같을 경우(최종견적일경우 currentCnt == totalCnt는 항상 true임.)
					MailVO mailData = mailService.mailDataSel(searchParam);
					Optional.ofNullable(_projectBidCnoEstimateVO.getEstimateOrder()).ifPresentOrElse(exist -> {
						// 최종견적 제출인 경우
						int finalCurrentCnt = mailService.mailDataLst(searchParam).stream()
								.filter(data -> Optional.ofNullable(data.getCnoState()).isEmpty() && Optional.ofNullable(data.getBidMoney()).isPresent() && data.getEstimateOrder() == data.getCompEstimateOrder())
								.collect(Collectors.toList())
								.size();
						if(totalCnt == finalCurrentCnt) {
							// 구조가 이상해서 최종견적일경우는 한번 더 체크
							HashMap<String, String> fileInfo =
									mailService.makeSubmitCompleteNotifyForm(MailVO.builder()
													.mailFormType("BID-05-01")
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
												.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 최종견적 제출 완료 안내")
												.receiverId(mailData.getCreateUno())
												.receiverEmail(mailData.getCreateEmail())
												.receiverType("TO")
												.opt1("BID-05-01")
												.opt2(String.valueOf(mailData.getProjectNo()))
												.opt3(String.valueOf(mailData.getBidNo()))
												.refDirPath(fileInfo.get("dirPath"))
												.refFileName(fileInfo.get("fileName"))
												.build());
							}
						}
					}, () -> {
						if(_projectBidCnoEstimateVO.getBidOrder() > 0) {
							// 재견적 제출인 경우
							HashMap<String, String> fileInfo =
									mailService.makeSubmitCompleteNotifyForm(MailVO.builder()
													.mailFormType("BID-04-01")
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
												.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 재견적 제출 완료 안내")
												.receiverId(mailData.getCreateUno())
												.receiverEmail(mailData.getCreateEmail())
												.receiverType("TO")
												.opt1("BID-04-01")
												.opt2(String.valueOf(mailData.getProjectNo()))
												.opt3(String.valueOf(mailData.getBidNo()))
												.refDirPath(fileInfo.get("dirPath"))
												.refFileName(fileInfo.get("fileName"))
												.build());
							}
						} else {
							ProjectBidVO bidSearchParam = new ProjectBidVO();
							bidSearchParam.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
							bidSearchParam.setBidNo(_projectBidCnoEstimateVO.getBidNo());
							var bidSel = projectDAO.projectBidSel(bidSearchParam);

							if("02".equals(bidSel.getBidType())) {
								// 지명입찰 견적 제출인 경우
								HashMap<String,String> fileInfo =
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
					});
				}
			}

		}
		
		return result;
	}

	/**
	 * TBE 저장
	 *
	 * @param _projectBidCnoEstimateVO
	 * @param _fileTempVO
	 * @param _fileVO
	 * @return
	 */
	@Override
	public int projectBidCnoEstimateResultIns(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, FileTempVO _fileTempVO, FileVO _fileVO){
		
		int result = 0;
				
		FileVO fileVO = null;
		FileTempVO fileTempVO = null;
		ProjectBidCnoEstimateVO projectBidCnoEstimateVO = null;
		ProjectBidCnoEstimateVO projectBidCnoEstimateSel = null;
		for(int i=0;i<_projectBidCnoEstimateVO.getArrCno().length;i++) {
			
			projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
			projectBidCnoEstimateVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
			projectBidCnoEstimateVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
			projectBidCnoEstimateVO.setBidOrder(_projectBidCnoEstimateVO.getBidOrder());
			projectBidCnoEstimateVO.setCno(_projectBidCnoEstimateVO.getArrCno()[i]);
			projectBidCnoEstimateVO.setInappropriateYn(_projectBidCnoEstimateVO.getArrInappropriateYn()[i]);
			projectBidCnoEstimateVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
			
			projectBidCnoEstimateSel = projectDAO.projectBidCnoEstimateSel(projectBidCnoEstimateVO);
			
			if(projectBidCnoEstimateSel != null) {

				fileVO = new FileVO();
				fileVO.setFileSn(_fileVO.getArrFileSn()[i]);
				
				FileVO fileSel = fileDAO.fileUniqueSel(fileVO);
				
				if(fileSel==null) {
					projectBidCnoEstimateVO.setResultId(SecurityUtil.getUuid());
				
				}else {
					projectBidCnoEstimateVO.setResultId(projectBidCnoEstimateSel.getResultId());
				}
				
				result = projectDAO.projectBidCnoEstimateResultIns(projectBidCnoEstimateVO);
				
				if(fileSel==null) {
					fileTempVO = new FileTempVO();
					fileTempVO.setArrFileSn(new String[]{_fileTempVO.getArrFileSn()[i]});
					FileUtil.cmmnFileIns(fileProp, fileDAO, fileTempVO, _fileVO, projectBidCnoEstimateVO.getResultId());
				}

			}
		}


		// TBE 저장 성공 시 메일 양식 생성 및 큐에 삽입
		if(result > 0) {
			MailVO mailData = mailService.mailDataSel(MailVO.builder()
					.projectNo(_projectBidCnoEstimateVO.getProjectNo())
					.bidNo(_projectBidCnoEstimateVO.getBidNo())
					.build());

			HashMap<String, String> fileInfo = mailService.makeTbeEndForm(MailVO.builder()
							.projectNo(mailData.getProjectNo())
							.projectName(mailData.getProjectName())
							.bidNo(mailData.getBidNo())
							.bidName(mailData.getBidName())
							.leEmail(mailData.getLeEmail())
							.leName(mailData.getLeName())
							.createEmail(mailData.getCreateEmail())
							.createName(mailData.getCreateName())
							.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " TBE 평가 완료")
								.senderId(mailData.getLeUno())
								.senderEmail(mailData.getLeEmail())
								.receiverId(mailData.getCreateUno())
								.receiverEmail(mailData.getCreateEmail())
								.receiverType("TO")
								.opt1("BID-03-01")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(String.valueOf(mailData.getBidNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}
		}

		return result;
	}

	
	@Override
	public int projectBidCnoFinalEstimateMoneyIns(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO, FileTempVO _fileTempVO){
		int result = 1;

		_projectBidCnoEstimateVO.setEstimateId(SecurityUtil.getUuid());
		
		ProjectBidVO projectBidVO = new ProjectBidVO();
		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		
		/**
		 * 입찰 상태
		 */
		projectBidVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		projectBidVO.setBidState("SB");

		/**
		 * 입찰 업체 상태
		 */
		projectBidCnoVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		projectBidCnoVO.setCno(_projectBidCnoEstimateVO.getCno());
		projectBidCnoVO.setCnoState("SB");

		/**
		 * 최종 금액
		 */
		
		result += projectDAO.projectBidStateUpd(projectBidVO);
		result += projectDAO.projectBidCnoStateUpd(projectBidCnoVO);
		result += projectDAO.projectBidCnoEstimateDel(_projectBidCnoEstimateVO);
		result += projectDAO.projectBidCnoEstimateIns(_projectBidCnoEstimateVO);
		
		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _projectBidCnoEstimateVO.getEstimateId());
		
		return result;
	}


	/**
	 * TBE단계 중 협력업체 부적합 처리
	 *
	 * @param _projectBidCnoEstimateVO
	 * @return
	 */
	@Override
	public int projectBidCnoEstimateInappropriateUpd(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		
		/**
		 * 견적서 상태 변경
		 * 전체 상태 초기화 -> 값이 등록된 값만 Y 처리
		 */
		
		int result = 0;
		
		ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
		projectBidCnoEstimateVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidCnoEstimateVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		projectBidCnoEstimateVO.setBidOrder(_projectBidCnoEstimateVO.getBidOrder());
		projectBidCnoEstimateVO.setCno(_projectBidCnoEstimateVO.getCno());
		
		if(_projectBidCnoEstimateVO.getInappropriateYn() == null) {
			projectBidCnoEstimateVO.setInappropriateYn(null);
		}else {
			projectBidCnoEstimateVO.setInappropriateYn("Y");
		}
		
		result += projectDAO.projectBidCnoEstimateInappropriateUpd(projectBidCnoEstimateVO);
		
		return result;
	}
	
	
	
	
	
	@Override
	public int projectBidCnoEliminateUpd(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		
		int result = 0;
		
		ProjectBidVO projectBidVO = new ProjectBidVO();
		projectBidVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(projectBidVO);
		
		if(projectBidSel!=null) {
		
			ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
			projectBidCnoVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
			projectBidCnoVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
			projectBidCnoVO.setCno(_projectBidCnoEstimateVO.getCno());
			projectBidCnoVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
			
			if(StringUtils.defaultString(_projectBidCnoEstimateVO.getTemp()).equals("Y")) {
				if(projectBidSel.getBidState().equals("LB")) {
					_projectBidCnoEstimateVO.setTempCnoState("O");
					result += projectDAO.projectBidCnoEstimateTempStateUpd(_projectBidCnoEstimateVO);
				}
			}else {
				if(!StringUtils.defaultString(projectBidSel.getBidState()).equals("LB")) {
					projectBidCnoVO.setCnoState("O");
					_projectBidCnoEstimateVO.setCnoState("O");
					result += projectDAO.projectBidCnoStateUpd(projectBidCnoVO);
					result += projectDAO.projectBidCnoEstimateStateUpd(_projectBidCnoEstimateVO);
				}
			}
		}
		
		
		return result;
	}



	@Override
	public int projectBidCnoEliminateCancelUpd(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){
		
		int result = 0;
		
		ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
		projectBidCnoVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidCnoVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		projectBidCnoVO.setCno(_projectBidCnoEstimateVO.getCno());

		if(StringUtils.defaultString(_projectBidCnoEstimateVO.getTemp()).equals("Y")) {

			_projectBidCnoEstimateVO.setTempCnoState(null);
			result += projectDAO.projectBidCnoEstimateTempStateUpd(_projectBidCnoEstimateVO);
			
		}
		
		
		return result;
	}

	
	@Override
	public int projectBidCnoFinalEstimateUpd(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){

		int result = 0;
		
		ProjectBidVO projectBidVO = new ProjectBidVO();
		projectBidVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(projectBidVO);
		
		if(projectBidSel!=null) {
			
			ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
			projectBidCnoVO.setProjectNo(projectBidSel.getProjectNo());
			projectBidCnoVO.setBidNo(projectBidSel.getBidNo());
			List<ProjectBidCnoVO> projectBidCnoLst = projectDAO.projectBidCnoLst(projectBidCnoVO); 
			
			projectBidVO.setBidOrder(_projectBidCnoEstimateVO.getBidOrder());
			projectBidVO.setBidState("FE");
			projectBidVO.setEstimateOrder(projectBidSel.getEstimateOrder());
			projectBidVO.setBidEnd(_projectBidCnoEstimateVO.getBidEnd());
			projectBidVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
			
			/**
			 * BID_STATE 상태 값 변경 : 최종견적 FE  --> 날짜 변경 필요
			 */

			if(projectBidSel.getBidState().equals("ET") || projectBidSel.getBidState().equals("LE")) {
				
				/**
				 * 현재 상태가 견적 종료(ET) 일 경우
				 * 견적 종료일 때 -> 최종견적 요청시 차수 증가 및 최종견적시 1로 초기화
				 */

				int bidOrder = _projectBidCnoEstimateVO.getBidOrder();
				
				/**
				 * 최종견적 차수 증가, 일반 견적에서 최종견적으로 이동하기 때문에 최종견적 차수를 1로 초기화
				 */
				projectBidVO.setEstimateOrder(1);
				result += projectDAO.projectBidEstimateOrderUpd(projectBidVO);
				
				/**
				 * 업체가 선택되지 않을 경우 탈락 처리
				 */
				ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
				projectBidCnoEstimateVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
				projectBidCnoEstimateVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
				
				ProjectBidCnoEstimateVO projectBidCnoEstimateTempVO = null;
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimateLst(projectBidCnoEstimateVO);
				if(projectBidCnoEstimateLst!=null) {
					for(int i=0;i<projectBidCnoEstimateLst.size();i++) {
						projectBidCnoEstimateTempVO = projectBidCnoEstimateLst.get(i);
						if(projectBidCnoEstimateTempVO.getBidOrder() == bidOrder) {

							// 해당 차수의 업체 
							boolean cnoCheck = false;
							if(_projectBidCnoEstimateVO.getArrCno()!=null) {
								for(int j=0;j<_projectBidCnoEstimateVO.getArrCno().length;j++) {
									if(projectBidCnoEstimateTempVO.getCno().equals(_projectBidCnoEstimateVO.getArrCno()[j])) {
										cnoCheck = true;
									}
								}
							}
							
							if(!cnoCheck) {
								/**
								 * 선택이 되지 않았기 때문에, 자동 탈락 처리
								 */
								projectBidCnoEstimateTempVO.setCnoState("O");
								projectBidCnoEstimateTempVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
								projectDAO.projectBidCnoEstimateStateUpd(projectBidCnoEstimateTempVO);
							}
							
						}
					}
				}
				
			}else {
				
				/**
				 * FT -> FE 일 경우
				 * 견적 차수 증가, 그리고 선택 하지 않은 업체 탈락 처리
				 */
				
				int bidOrder		= _projectBidCnoEstimateVO.getBidOrder();
				int estimateOrder	= 1;

				if(_projectBidCnoEstimateVO.getEstimateOrder() != null) {
					estimateOrder	= _projectBidCnoEstimateVO.getEstimateOrder();
				}
				
				ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
				projectBidCnoEstimateVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
				projectBidCnoEstimateVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
				
				ProjectBidCnoEstimateVO projectBidCnoEstimateTempVO = null;
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimateLst(projectBidCnoEstimateVO);
				if(projectBidCnoEstimateLst!=null) {
					for(int i=0;i<projectBidCnoEstimateLst.size();i++) {
						projectBidCnoEstimateTempVO = projectBidCnoEstimateLst.get(i);
						if(projectBidCnoEstimateTempVO.getBidOrder().equals(bidOrder)) {
							if(projectBidCnoEstimateTempVO.getEstimateOrder()!=null) {
								if(projectBidCnoEstimateTempVO.getEstimateOrder().equals(estimateOrder)) {
									// 해당 차수의 업체 
									boolean cnoCheck = false;
									if(_projectBidCnoEstimateVO.getArrCno()!=null) {
										for(int j=0;j<_projectBidCnoEstimateVO.getArrCno().length;j++) {
											if(projectBidCnoEstimateTempVO.getCno().equals(_projectBidCnoEstimateVO.getArrCno()[j])) {
												cnoCheck = true;
											}
										}
									}

									if(!cnoCheck) {
										/**
										 * 선택이 되지 않았기 때문에, 자동 탈락 처리
										 */
										projectBidCnoEstimateTempVO.setCnoState("O");
										projectBidCnoEstimateTempVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
										projectDAO.projectBidCnoEstimateStateUpd(projectBidCnoEstimateTempVO);
									}
								}
							}
						}
					}
				}

				projectBidVO.setEstimateOrder(projectBidVO.getEstimateOrder()+1);
				result += projectDAO.projectBidEstimateOrderUpd(projectBidVO);
			}
			

			ProjectBidCnoVO projectBidCnoTempVO = null;

			for(int i=0;i<projectBidCnoLst.size();i++) {
				projectBidCnoTempVO = projectBidCnoLst.get(i);
				boolean nominationCheck = false;
				for(int j=0;j<_projectBidCnoEstimateVO.getArrCno().length;j++) {
					if(projectBidCnoTempVO.getCno().equals(_projectBidCnoEstimateVO.getArrCno()[j])) {
						nominationCheck = true;
					}
				}
				
				if(!nominationCheck) {
					projectBidCnoVO.setCnoState("O");
					projectBidCnoVO.setCno(projectBidCnoTempVO.getCno());
					projectBidCnoVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
					projectDAO.projectBidCnoStateUpd(projectBidCnoVO);
				}
				
			}

			
			ProjectBidVO projectBidReSel = projectDAO.projectBidSel(projectBidVO);
			if(projectBidReSel!=null) {

				ProjectBidPeriodVO projectBidPeriodVO = new ProjectBidPeriodVO();
				projectBidPeriodVO.setProjectNo(projectBidReSel.getProjectNo());
				projectBidPeriodVO.setBidNo(projectBidReSel.getBidNo());
				projectBidPeriodVO.setBidBegin(projectBidReSel.getBidBegin());
				projectBidPeriodVO.setBidEnd(projectBidReSel.getBidEnd());

				result += projectDAO.projectBidPeriodIns(projectBidPeriodVO);

			}
			
		}
		if(result > 0) {
			List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(projectBidSel.getProjectNo()).bidNo(projectBidSel.getBidNo()).build());

			mailDataLst.forEach(mailData -> {
				if(Optional.ofNullable(mailData.getCnoState()).isEmpty()) {
					// 견적제외되지 않은 업체에게 재견적 요청 메일 전송
					HashMap<String, String> fileInfo =
							mailService.makeSubmitReqForm(MailVO.builder()
											.mailFormType("BID-05-00")
											.projectNo(mailData.getProjectNo())
											.projectName(mailData.getProjectName())
											.bidNo(mailData.getBidNo())
											.bidName(mailData.getBidName())
											.bidBegin(mailData.getBidBegin())
											.bidEnd(mailData.getBidEnd())
											.createName(mailData.getCreateName())
											.createEmail(mailData.getCreateEmail())
											.createTel(mailData.getCreateTel())
											.companyKor(mailData.getCompanyKor())
											.companyEmail(mailData.getCompanyEmail())
											.build());

					if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
						String group = UUID.randomUUID().toString();
						mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 최종견적 요청")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getUserKey())
								.receiverType("TO")
								.opt1("BID-05-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(String.valueOf(mailData.getBidNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
					}
				}
			});
		}
		
		return result;
	}

	
	@Override
	public int projectBidCnoEstimateSuccessfulUpd(ProjectBidCnoEstimateVO _projectBidCnoEstimateVO){

		/**
		 * BID 상태 -> 낙찰 처리
		 */
		
		int result = 1;
		
		if(_projectBidCnoEstimateVO.getArrCno()!=null) {
			for(int i=0;i<_projectBidCnoEstimateVO.getArrCno().length;i++) {
				_projectBidCnoEstimateVO.setCno(_projectBidCnoEstimateVO.getArrCno()[i]);
			}
		}
		
		ProjectBidVO projectBidVO = new ProjectBidVO();
		projectBidVO.setProjectNo(_projectBidCnoEstimateVO.getProjectNo());
		projectBidVO.setBidNo(_projectBidCnoEstimateVO.getBidNo());
		projectBidVO.setBidState("SB");	// 낙찰 처리
		projectBidVO.setUpduser(_projectBidCnoEstimateVO.getUpduser());
		_projectBidCnoEstimateVO.setCnoState("SB");	// 낙찰 처리

		result += projectDAO.projectBidStateUpd(projectBidVO);
		result += projectDAO.projectBidCnoEstimateStateUpd(_projectBidCnoEstimateVO);

		if(result > 0) {
			List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(_projectBidCnoEstimateVO.getProjectNo()).bidNo(_projectBidCnoEstimateVO.getBidNo()).build());

			Optional.ofNullable(mailDataLst).ifPresent(list -> {
				if(list.size() > 0) {
					list.forEach(mailData -> {
						if("O".equals(mailData.getIsWin())) {
							// 낙찰 안내
							HashMap<String, String> fileInfo =
									mailService.makeWinnerForm(MailVO.builder()
													.projectNo(mailData.getProjectNo())
													.projectName(mailData.getProjectName())
													.bidNo(mailData.getBidNo())
													.bidName(mailData.getBidName())
													.createName(mailData.getCreateName())
													.createEmail(mailData.getCreateEmail())
													.createTel(mailData.getCreateTel())
													.companyKor(mailData.getCompanyKor())
													.companyEmail(mailData.getCompanyEmail())
													.bidMoney(mailData.getBidMoney())
													.build());

							if (fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
								String group = UUID.randomUUID().toString();
								mailQueueService.mailQueueIns(MailQueueVO.builder()
												.group(group)
												.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 낙찰 안내")
												.senderId(mailData.getCreateUno())
												.senderEmail(mailData.getCreateEmail())
												.receiverId(mailData.getUserKey())
												.receiverEmail(mailData.getCompanyEmail())
												.receiverType("TO")
												.opt1("BID-06-00")
												.opt2(String.valueOf(mailData.getProjectNo()))
												.opt3(String.valueOf(mailData.getBidNo()))
												.refDirPath(fileInfo.get("dirPath"))
												.refFileName(fileInfo.get("fileName"))
												.build());

								mailQueueService.mailQueueIns(MailQueueVO.builder()
												.group(group)
												.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 낙찰 안내")
												.senderId(mailData.getCreateUno())
												.senderEmail(mailData.getCreateEmail())
												.receiverId(mailData.getCreateUno())
												.receiverEmail(mailData.getCreateEmail())
												.receiverType("BCC")
												.opt1("BID-06-00")
												.opt2(String.valueOf(mailData.getProjectNo()))
												.opt3(String.valueOf(mailData.getBidNo()))
												.refDirPath(fileInfo.get("dirPath"))
												.refFileName(fileInfo.get("fileName"))
												.build());
							}

						} else if("X".equals(mailData.getIsWin()) && Optional.ofNullable(mailData.getCnoState()).isEmpty()) {
							// 미선정 안내
							HashMap<String, String> fileInfo =
									mailService.makeNotWinnerForm(MailVO.builder()
													.projectNo(mailData.getProjectNo())
													.projectName(mailData.getProjectName())
													.bidNo(mailData.getBidNo())
													.bidName(mailData.getBidName())
													.createName(mailData.getCreateName())
													.createEmail(mailData.getCreateEmail())
													.createTel(mailData.getCreateTel())
													.companyKor(mailData.getCompanyKor())
													.companyEmail(mailData.getCompanyEmail())
													.bidMoney(mailData.getBidMoney())
													.build());

							if (fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
								String group = UUID.randomUUID().toString();
								mailQueueService.mailQueueIns(MailQueueVO.builder()
												.group(group)
												.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 미선정 안내")
												.senderId(mailData.getCreateUno())
												.senderEmail(mailData.getCreateEmail())
												.receiverId(mailData.getUserKey())
												.receiverEmail(mailData.getCompanyEmail())
												.receiverType("TO")
												.opt1("BID-06-01")
												.opt2(String.valueOf(mailData.getProjectNo()))
												.opt3(String.valueOf(mailData.getBidNo()))
												.refDirPath(fileInfo.get("dirPath"))
												.refFileName(fileInfo.get("fileName"))
												.build());
							}
						}
					});
				}
			});
		}
		
		return result;
	}


}
