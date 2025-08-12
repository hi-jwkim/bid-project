package dexcore.common.scheduled;

import java.io.File;
import java.io.FileReader;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import com.google.gson.Gson;
import com.ktnet.asn1comp.pkix1implicit88.Hash;
import dexcore.cmmn.dao.SendMailDAO;
import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.MailQueueSearchVO;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.cmmn.vo.MailVO;
import dexcore.cmmn.vo.SmtpVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SmtpUtil;
import dexcore.project.service.ProjectBidCnoService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import dexcore.project.dao.ProjectDAO;
import dexcore.project.vo.ProjectBidCnoEstimateVO;
import dexcore.project.vo.ProjectBidCnoVO;
import dexcore.project.vo.ProjectBidVO;


@Configuration	
@EnableScheduling
@Service
@Slf4j
public class SchedulingTask {

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;
	@Autowired
	private MailService mailService;
	@Autowired
	private MailQueueService mailQueueService;
	@Autowired
	private ProjectBidCnoService projectBidCnoService;

	@Scheduled(cron = "1 0 0 * * ?")	// 매일 00시 00분 01초에 실행
	public void execute() {
		log.info("<========== 스케쥴링 실행 ==========>");

		/**
		 * 종료일이 지난 입찰 내역 조회
		 */
		List<ProjectBidVO> projectBidSchedulingLst = projectDAO.projectBidSchedulingLst(null);

		ProjectBidVO projectBidVO = null;
		for(int i=0;i<projectBidSchedulingLst.size();i++) {
			projectBidVO = projectBidSchedulingLst.get(i);
			if(projectBidVO!=null) {
				
				ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
				projectBidCnoVO.setProjectNo(projectBidVO.getProjectNo());
				projectBidCnoVO.setBidNo(projectBidVO.getBidNo());
			
				ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
				projectBidCnoEstimateVO.setProjectNo(projectBidVO.getProjectNo());
				projectBidCnoEstimateVO.setBidNo(projectBidVO.getBidNo());
				
				
				List<ProjectBidCnoVO> projectBidCnoLst = projectDAO.projectBidCnoLst(projectBidCnoVO);
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimateLst(projectBidCnoEstimateVO);

				if(projectBidVO.getBidState().equals("BI")) {

					/**
					 * 최초 입찰
					 * 1. 지명 업체 내역 조회
					 * 2. 해당 차수에 견적서 제출한 업체 내역 조회
					 * 3. 공개 및 지명 유무
					 * 		- 공개는 상태값만 변경, 입찰할때 공개에 등록하기 떄문에 견적 제외될 일이 없음
					 * 		- 지명은 지명된 업체가 견적서를 제출했는지 확인, 제출이 안됐을 경우 견적 제외 처리
					 * 4. 상태값 변경
					 */

					if(projectBidVO.getBidType().equals("02")) {
						/**
						 * 지명 입찰 확인, 지명된 업체가 견적서를 제출했는지 확인 후 제출이 안됐을 경우 견적 제외 처리
						 */
						boolean check = false;
						for(int j=0;j<projectBidCnoLst.size();j++) {
							projectBidCnoVO = projectBidCnoLst.get(j);
							if(projectBidCnoVO!=null) {

								if(!StringUtils.defaultString(projectBidCnoVO.getCnoState()).equals("O")) {

									check = false;
									for(int k=0;k<projectBidCnoEstimateLst.size();k++) {
										projectBidCnoEstimateVO = projectBidCnoEstimateLst.get(k);
										if(projectBidCnoEstimateVO!=null) {
											if(projectBidCnoEstimateVO.getEstimateOrder() == null) {
												if(projectBidCnoEstimateVO.getBidOrder() == projectBidVO.getBidOrder()) {
													if(projectBidCnoEstimateVO.getEstimateId() != null) {
														if(StringUtils.defaultString(String.valueOf(projectBidCnoVO.getCno())).equals(StringUtils.defaultString(String.valueOf(projectBidCnoEstimateVO.getCno())))) {
															check = true;
														}
													}
												}
											}
										}
									}

									
									if(!check) {
	
										/**
										 * 견적서를 제출하지 않은 업체, 견적 제외 처리
										 */
										try {
											log.info("<========== 최초입찰 견적서 제출하지 않은업체 견적제외 처리 ==========>");
											projectBidCnoVO.setCnoState("O");
											projectDAO.projectBidCnoStateUpd(projectBidCnoVO);
										} catch (Exception e) {
											e.printStackTrace();
										}

									}
								}								
							}
						}

						
						
					}

					/**
					 * 상태 값 변경
					 * ET : 견적 종료 처리
					 */
					projectBidVO.setBidState("ET"); // 견적 종료
					projectDAO.projectBidStateUpd(projectBidVO);

					
				}else if(projectBidVO.getBidState().equals("RE")) {
					/**
					 * 재견적
					 * 1. 지명 업체 내역 조회
					 * 2. 해당 차수에 견적서 제출한 업체 내역 조회
					 * 3. 지명은 지명된 업체가 견적서를 제출했는지 확인, 제출이 안됐을 경우 견적 제외 처리
					 * 4. 상태값 변경 : ET
					 */
				
					boolean check = false;
					for(int j=0;j<projectBidCnoLst.size();j++) {
						projectBidCnoVO = projectBidCnoLst.get(j);
						if(projectBidCnoVO!=null) {

							check = false;
							if(!StringUtils.defaultString(projectBidCnoVO.getCnoState()).equals("O")) {
								for(int k=0;k<projectBidCnoEstimateLst.size();k++) {
									projectBidCnoEstimateVO = projectBidCnoEstimateLst.get(k);
									if(projectBidCnoEstimateVO != null) {
										if(projectBidCnoEstimateVO.getEstimateOrder() == null) {
											if(projectBidCnoEstimateVO.getBidOrder() == projectBidVO.getBidOrder()) {
												if(projectBidCnoEstimateVO.getEstimateId() != null) {
													if(StringUtils.defaultString(String.valueOf(projectBidCnoVO.getCno())).equals(StringUtils.defaultString(String.valueOf(projectBidCnoEstimateVO.getCno())))) {
														check = true;
													}
												}
											}
										}
									}
								}


								if(!check) {
									/**
									 * 견적서를 제출하지 않은 업체, 견적 제외 처리
									 */
									try {
										log.info("<========== 재견적단계 견적서 미제출업체 견적제외처리 ==========>");
										projectBidCnoVO.setCnoState("O");
										projectDAO.projectBidCnoStateUpd(projectBidCnoVO);


										projectBidCnoEstimateVO.setBidOrder(projectBidVO.getBidOrder());
										projectBidCnoEstimateVO.setEstimateOrder(projectBidVO.getEstimateOrder());
										projectBidCnoEstimateVO.setCno(projectBidCnoVO.getCno());
										projectBidCnoEstimateVO.setCnoState("O");

										projectDAO.projectBidCnoEstimateStateUpd(projectBidCnoEstimateVO);
									} catch (Exception e) {
										e.printStackTrace();
									}

								}							
							}

						}
					}
					
					projectBidVO.setBidState("ET"); // 견적 종료
					projectDAO.projectBidStateUpd(projectBidVO);
					
					
				}else if(projectBidVO.getBidState().equals("FE")) {
					/**
					 * 최종견적
					 * 1. 지명 업체 내역 조회
					 * 2. 해당 차수에 견적서 제출한 업체 내역 조회
					 * 3. 지명은 지명된 업체가 견적서를 제출했는지 확인, 제출이 안됐을 경우 견적 제외 처리
					 * 4. 상태값 변경 : ET
					 */
				
					boolean check = false;
					for(int j=0;j<projectBidCnoLst.size();j++) {
						projectBidCnoVO = projectBidCnoLst.get(j);
						if(projectBidCnoVO!=null) {

							check = false;
							if(!StringUtils.defaultString(projectBidCnoVO.getCnoState()).equals("O")) {
								for(int k=0;k<projectBidCnoEstimateLst.size();k++) {
									projectBidCnoEstimateVO = projectBidCnoEstimateLst.get(k);
									if(projectBidCnoEstimateVO != null) {

										if(projectBidCnoEstimateVO.getEstimateOrder() == null) {
											if(projectBidCnoEstimateVO.getBidOrder() == projectBidVO.getBidOrder()) {
												if(projectBidCnoEstimateVO.getEstimateId() != null) {
												
													if(StringUtils.defaultString(String.valueOf(projectBidCnoVO.getCno())).equals(StringUtils.defaultString(String.valueOf(projectBidCnoEstimateVO.getCno())))) {
														check = true;
													}

												}
											}
										}
										
									}
								}


								if(!check) {

									/**
									 * 견적서를 제출하지 않은 업체, 견적 제외 처리
									 */
									log.info("<========== 최종견적단계 견적서 미제출업체 견적제외처리 ==========>");
									try {
										projectBidCnoVO.setCnoState("O");
										projectDAO.projectBidCnoStateUpd(projectBidCnoVO);


										projectBidCnoEstimateVO.setBidOrder(projectBidVO.getBidOrder());
										projectBidCnoEstimateVO.setEstimateOrder(projectBidVO.getEstimateOrder());
										projectBidCnoEstimateVO.setCno(projectBidCnoVO.getCno());
										projectBidCnoEstimateVO.setCnoState("O");

										projectDAO.projectBidCnoEstimateStateUpd(projectBidCnoEstimateVO);
									} catch (Exception e) {
										e.printStackTrace();
									}

								}							
							}

						}
					}
					
					projectBidVO.setBidState("FT"); // 견적 종료
					projectDAO.projectBidStateUpd(projectBidVO);
					
					
				}
			}
		}
		log.info("<========== 스케쥴링 종료 ==========>");
	}

	@Scheduled(cron = "0 30 8 * * ?") // 매일 8시 30분에 큐 등록 시작
	public void mailQueueIns() {

		var todayBidEndLst = projectDAO.projectBidEndLst();

		// 1. 오늘(yyyy-MM-dd)이 BID_END값과 같을 경우 견적, 재견적, 최종견적 미제출 업체가 있을 경우 미제출 업체 안내 메일 전송 ( 시스템 → 구매담당자 )
		if(!todayBidEndLst.isEmpty()) {
			todayBidEndLst.forEach(today -> {
				ProjectBidVO bidSearchParam = new ProjectBidVO();
				bidSearchParam.setProjectNo(today.getProjectNo());
				bidSearchParam.setBidNo(today.getBidNo());
				var bidInfo = projectDAO.projectBidSel(bidSearchParam);

				MailVO searchParam = MailVO.builder().projectNo(today.getProjectNo()).bidNo(today.getBidNo()).build();
				int currentCnt = mailService.mailDataLst(searchParam).stream()
						.filter(data -> Optional.ofNullable(data.getCnoState()).isEmpty() && Optional.ofNullable(data.getBidMoney()).isPresent())
						.collect(Collectors.toList())
						.size();

				int totalCnt = projectBidCnoService.projectBidCnoAvailableLst(ProjectBidCnoVO.builder()
						.projectNo(today.getProjectNo())
						.bidNo(today.getBidNo())
						.build()).size();

				if("BI".equals(bidInfo.getBidState())) {
					if("02".equals(bidInfo.getBidType()) && (totalCnt > currentCnt)) {
						// 견적 미제출 업체는 지명입찰에 한함.
						HashMap<String,String> fileInfo =
								mailService.makeNotSubmitCompanyNotifyForm(MailVO.builder()
												.projectNo(bidInfo.getProjectNo())
												.projectName(bidInfo.getProjectName())
												.bidNo(bidInfo.getBidNo())
												.bidName(bidInfo.getBidTitle())
												.bidBegin(bidInfo.getBidBegin())
												.bidEnd(bidInfo.getBidEnd())
												.createUno(bidInfo.getCreateUno().toString())
												.createEmail(bidInfo.getCreateEmail())
												.mailFormType("BID-02-02")
												.build());
						if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
							String group = UUID.randomUUID().toString();
							mailQueueService.mailQueueIns(MailQueueVO.builder()
											.group(group)
											.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 견적 미제출업체 안내")
											.receiverId(bidInfo.getCreateUno().toString())
											.receiverEmail(bidInfo.getCreateEmail())
											.receiverType("TO")
											.opt1("BID-02-02")
											.opt2(String.valueOf(bidInfo.getProjectNo()))
											.opt3(String.valueOf(bidInfo.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
						}
					}
				} else if("RE".equals(bidInfo.getBidState())) {
					// 재견적 미제출 업체
					if(totalCnt > currentCnt) {
						HashMap<String,String> fileInfo =
								mailService.makeNotSubmitCompanyNotifyForm(MailVO.builder()
												.projectNo(bidInfo.getProjectNo())
												.projectName(bidInfo.getProjectName())
												.bidNo(bidInfo.getBidNo())
												.bidName(bidInfo.getBidTitle())
												.bidBegin(bidInfo.getBidBegin())
												.bidEnd(bidInfo.getBidEnd())
												.createUno(bidInfo.getCreateUno().toString())
												.createEmail(bidInfo.getCreateEmail())
												.mailFormType("BID-04-02")
												.build());
						if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
							String group = UUID.randomUUID().toString();
							mailQueueService.mailQueueIns(MailQueueVO.builder()
											.group(group)
											.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 재견적 미제출업체 안내")
											.receiverId(bidInfo.getCreateUno().toString())
											.receiverEmail(bidInfo.getCreateEmail())
											.receiverType("TO")
											.opt1("BID-04-02")
											.opt2(String.valueOf(bidInfo.getProjectNo()))
											.opt3(String.valueOf(bidInfo.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
						}
					}
				} else if("FE".equals(bidInfo.getBidState())) {

					int finalCurrentCnt = mailService.mailDataLst(searchParam).stream()
							.filter(data -> Optional.ofNullable(data.getCnoState()).isEmpty() && Optional.ofNullable(data.getBidMoney()).isPresent() && data.getEstimateOrder() == data.getCompEstimateOrder())
							.collect(Collectors.toList())
							.size();

					if(totalCnt > finalCurrentCnt) {
						HashMap<String,String> fileInfo =
								mailService.makeNotSubmitCompanyNotifyForm(MailVO.builder()
												.projectNo(bidInfo.getProjectNo())
												.projectName(bidInfo.getProjectName())
												.bidNo(bidInfo.getBidNo())
												.bidName(bidInfo.getBidTitle())
												.bidBegin(bidInfo.getBidBegin())
												.bidEnd(bidInfo.getBidEnd())
												.createUno(bidInfo.getCreateUno().toString())
												.createEmail(bidInfo.getCreateEmail())
												.mailFormType("BID-05-02")
												.build());
						if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
							String group = UUID.randomUUID().toString();
							mailQueueService.mailQueueIns(MailQueueVO.builder()
											.group(group)
											.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 최종견적 미제출업체 안내")
											.receiverId(bidInfo.getCreateUno().toString())
											.receiverEmail(bidInfo.getCreateEmail())
											.receiverType("TO")
											.opt1("BID-05-02")
											.opt2(String.valueOf(bidInfo.getProjectNo()))
											.opt3(String.valueOf(bidInfo.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
						}
					}
				}
			});
		}

		// 2. ............
		var yesterdayBidEndLst = projectDAO.projectBidEndLst(LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		if(!yesterdayBidEndLst.isEmpty()) {
			yesterdayBidEndLst.forEach(yesterday -> {
				ProjectBidVO bidSearchParam = new ProjectBidVO();
				bidSearchParam.setProjectNo(yesterday.getProjectNo());
				bidSearchParam.setBidNo(yesterday.getBidNo());
				var bidInfo = projectDAO.projectBidSel(bidSearchParam);

				// 견적(ET), 재견적(ET), 최종견적(FT) 종료 안내 메일 구매담당자에게 전송
				if("ET".equals(yesterday.getBidState())) {
					if(yesterday.getBidOrder() > 0) {
						// 재견적
						HashMap<String,String> fileInfo =
								mailService.makeBidEndNotifyForm(MailVO.builder()
										.projectNo(bidInfo.getProjectNo())
										.projectName(bidInfo.getProjectName())
										.bidNo(bidInfo.getBidNo())
										.bidName(bidInfo.getBidTitle())
										.bidBegin(bidInfo.getBidBegin())
										.bidEnd(bidInfo.getBidEnd())
										.createUno(bidInfo.getCreateUno().toString())
										.createEmail(bidInfo.getCreateEmail())
										.mailFormType("BID-04-04")
										.build());
						if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
							String group = UUID.randomUUID().toString();
							mailQueueService.mailQueueIns(MailQueueVO.builder()
									.group(group)
									.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 재견적 종료 안내")
									.receiverId(bidInfo.getCreateUno().toString())
									.receiverEmail(bidInfo.getCreateEmail())
									.receiverType("TO")
									.opt1("BID-04-04")
									.opt2(String.valueOf(bidInfo.getProjectNo()))
									.opt3(String.valueOf(bidInfo.getBidNo()))
									.refDirPath(fileInfo.get("dirPath"))
									.refFileName(fileInfo.get("fileName"))
									.build());
						}
					} else {
						// 견적
						HashMap<String,String> fileInfo =
								mailService.makeBidEndNotifyForm(MailVO.builder()
										.projectNo(bidInfo.getProjectNo())
										.projectName(bidInfo.getProjectName())
										.bidNo(bidInfo.getBidNo())
										.bidName(bidInfo.getBidTitle())
										.bidBegin(bidInfo.getBidBegin())
										.bidEnd(bidInfo.getBidEnd())
										.createUno(bidInfo.getCreateUno().toString())
										.createEmail(bidInfo.getCreateEmail())
										.mailFormType("BID-02-04")
										.build());
						if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
							String group = UUID.randomUUID().toString();
							mailQueueService.mailQueueIns(MailQueueVO.builder()
									.group(group)
									.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 견적 종료 안내")
									.receiverId(bidInfo.getCreateUno().toString())
									.receiverEmail(bidInfo.getCreateEmail())
									.receiverType("TO")
									.opt1("BID-02-04")
									.opt2(String.valueOf(bidInfo.getProjectNo()))
									.opt3(String.valueOf(bidInfo.getBidNo()))
									.refDirPath(fileInfo.get("dirPath"))
									.refFileName(fileInfo.get("fileName"))
									.build());
						}
					}
				}
				if("FT".equals(yesterday.getBidState())) {
					// 최종견적
					HashMap<String,String> fileInfo =
							mailService.makeBidEndNotifyForm(MailVO.builder()
									.projectNo(bidInfo.getProjectNo())
									.projectName(bidInfo.getProjectName())
									.bidNo(bidInfo.getBidNo())
									.bidName(bidInfo.getBidTitle())
									.bidBegin(bidInfo.getBidBegin())
									.bidEnd(bidInfo.getBidEnd())
									.createUno(bidInfo.getCreateUno().toString())
									.createEmail(bidInfo.getCreateEmail())
									.mailFormType("BID-05-04")
									.build());
					if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
						String group = UUID.randomUUID().toString();
						mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + bidInfo.getProjectName() + " 중 " + bidInfo.getBidTitle() + " 최종견적 종료 안내")
								.receiverId(bidInfo.getCreateUno().toString())
								.receiverEmail(bidInfo.getCreateEmail())
								.receiverType("TO")
								.opt1("BID-05-04")
								.opt2(String.valueOf(bidInfo.getProjectNo()))
								.opt3(String.valueOf(bidInfo.getBidNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
					}
				}
			});
		}

		var yesterdayContractSignedList =
				projectDAO.projectContractSignLst(LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));


		if(!yesterdayContractSignedList.isEmpty()) {
			yesterdayContractSignedList.forEach(yesterday -> {
				if("Y".equals(yesterday.getRevenueStamp()) && "S".equals(yesterday.getContractState())) {
					// 전자수입인지 미구매상태인 경우
					MailVO mailData =
							mailService.mailDataSel(MailVO.builder().projectNo(Integer.parseInt(yesterday.getProjectNo())).contractNo(yesterday.getContractNo()).build());
					HashMap<String, String> fileInfo =
							mailService.makeRevenueStampYetAlertForm(MailVO.builder()
											.projectNo(mailData.getProjectNo())
											.projectName(mailData.getProjectName())
											.bidNo(mailData.getBidNo())
											.bidName(mailData.getBidName())
											.contractNo(mailData.getContractNo())
											.contractName(mailData.getContractName())
											.bidMoneyUnit(mailData.getBidMoneyUnit())
											.bidMoney(mailData.getBidMoney())
											.createName(mailData.getCreateName())
											.createEmail(mailData.getCreateEmail())
											.createTel(mailData.getCreateTel())
											.companyKor(mailData.getCompanyKor())
											.staffName(mailData.getStaffName())
											.staffEmail(mailData.getStaffEmail())
											.build());

					if (fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
						String group = UUID.randomUUID().toString();
						mailQueueService.mailQueueIns(MailQueueVO.builder()
										.group(group)
										.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자수입인지 구매 요청")
										.senderId(mailData.getCreateUno())
										.senderEmail(mailData.getCreateEmail())
										.receiverId(mailData.getUserKey())
										.receiverEmail(mailData.getCompanyEmail())
										.receiverType("TO")
										.opt1("CONT-02-01")
										.opt2(String.valueOf(mailData.getProjectNo()))
										.opt3(String.valueOf(mailData.getBidNo()))
										.refDirPath(fileInfo.get("dirPath"))
										.refFileName(fileInfo.get("fileName"))
										.build());
					}
				}
			});
		}
	}

	@Scheduled(fixedDelay = 120000) // 매일 2분 interval로 실행
	public void sendMailInQueue() {
		boolean isProd = System.getProperty("spring.profiles.active").equals("prod");
		if(isProd) {
			List<MailQueueVO> todayMailLst = mailQueueService.mailQueueLst(MailQueueSearchVO.builder().dateType("today").sendYn("N").build());

			if(!todayMailLst.isEmpty()) {
				var todayMailLstByGroup = todayMailLst.stream().collect(Collectors.groupingBy(MailQueueVO::getGroup));

				todayMailLstByGroup.forEach((key, queueByKey) -> {
					// 메일 트랜잭션 스코프
					List<String> toList = new ArrayList<>();
					List<String> ccList = new ArrayList<>();
					List<String> bccList = new ArrayList<>();

					SmtpVO sendMailParams = new SmtpVO();
					if(queueByKey.size() > 1) {
						queueByKey.forEach(queue -> {
							switch (queue.getReceiverType()) {
								case "TO":
									sendMailParams.setGroup(queue.getGroup());
									sendMailParams.setMailSubject(queue.getSubject());
									sendMailParams.setContent(FileUtil.readFileString(new File(queue.getRefDirPath(), queue.getRefFileName())));
									toList.add(queue.getReceiverEmail());
									break;
								case "CC":
									ccList.add(queue.getReceiverEmail());
									break;
								case "BCC":
									bccList.add(queue.getReceiverEmail());
									break;
							}
						});
						if(!ccList.isEmpty()) {
							sendMailParams.setCcList(ccList);
						}
						if(!bccList.isEmpty()) {
							sendMailParams.setBccList(bccList);
						}
					} else {
						var contentSel = queueByKey.get(0);
						sendMailParams.setGroup(contentSel.getGroup());
						sendMailParams.setMailSubject(contentSel.getSubject());
						sendMailParams.setContent(FileUtil.readFileString(new File(contentSel.getRefDirPath(), contentSel.getRefFileName())));
						toList.add(contentSel.getReceiverEmail());
					}

					sendMailParams.setToList(toList);

					String sendYn = "";
					String failRsn = "";
					try {
						SmtpUtil.sendMail(sendMailParams);
						sendYn = "Y";
					} catch (Exception e) {
						sendYn = "F";
						failRsn = e.getMessage();
						e.printStackTrace();
					} finally {
						mailQueueService.mailQueueUpd(MailQueueVO.builder().group(key).sendYn(sendYn).failRsn(failRsn).build());
					}
				});
			}
		}
	}

}
