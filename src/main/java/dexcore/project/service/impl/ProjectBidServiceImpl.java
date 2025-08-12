package dexcore.project.service.impl;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.annotation.Resource;

import dexcore.cmmn.dao.SendMailDAO;
import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.*;
import dexcore.project.service.ProjectBidCnoService;
import dexcore.project.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dexcore.cmmn.dao.FileDAO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.store.StorageUtil;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.member.dao.UserDAO;
import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.ProjectBidService;

@Service("projectBidService")
@Slf4j
public class ProjectBidServiceImpl extends EgovAbstractServiceImpl implements ProjectBidService{

	@Autowired
	private FileProp fileProp;

	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;

	@Resource(name="sendMailDAO")
	private SendMailDAO sendMailDAO;

	@Autowired private MailService mailService;
	@Autowired private MailQueueService mailQueueService;
	
	@Override
	public List<ProjectBidSearchVO> projectBidSearchLst(ProjectBidSearchVO _projectBidSearchVO){
		return projectDAO.projectBidSearchLst(_projectBidSearchVO);
	}
	
	@Override
	public ProjectBidVO projectBidSel(ProjectBidVO _projectBidVO){
		return projectDAO.projectBidSel(_projectBidVO);
	}
	
	@Override
	public int projectBidSearchCnt(ProjectBidSearchVO _projectBidSearchVO){
		return projectDAO.projectBidSearchCnt(_projectBidSearchVO);
	}

	/**
	 * api를 통한 입찰 생성
	 *
	 * @param _projectBidVO
	 */
	@Override
	public int projectBidApiIns(ProjectBidVO _projectBidVO){

		int result = 0;
		int projectNo = _projectBidVO.getProjectNo();
		int bidNo	= projectDAO.projectBidNo(_projectBidVO);

		_projectBidVO.setFiles(SecurityUtil.getUuid());
		_projectBidVO.setBidNo(bidNo);
		_projectBidVO.setBidOrder(0);
		_projectBidVO.setBidState("BI");
		_projectBidVO.setLoginCode(_projectBidVO.getLogincode());

		if(StringUtils.isEmpty(_projectBidVO.getBidTbeYn())) {
			_projectBidVO.setBidTbeYn("N");
		}

		if(StringUtils.isEmpty(_projectBidVO.getShowCnoManager())) {
			_projectBidVO.setShowCnoManager("N");
		}
		
		ProjectBidPeriodVO projectBidPeriodVO = new ProjectBidPeriodVO();
		projectBidPeriodVO.setProjectNo(projectNo);
		projectBidPeriodVO.setBidNo(_projectBidVO.getBidNo());
		projectBidPeriodVO.setBidBegin(_projectBidVO.getBidBegin());
		projectBidPeriodVO.setBidEnd(_projectBidVO.getBidEnd());
		
		// 입찰 등록
		result += projectDAO.projectBidIns(_projectBidVO);

		// 입찰 기간 등록
		projectDAO.projectBidPeriodIns(projectBidPeriodVO);

		// 지명 입찰 업체 등록
		if(_projectBidVO.getBidType().equals("02")) {
			if(_projectBidVO.getVendors()!=null) {
				ProjectBidCnoVO projectBidCnoVO = null;
		        for(int i=0;i<_projectBidVO.getVendors().length;i++) {
					projectBidCnoVO = new ProjectBidCnoVO();
					projectBidCnoVO.setProjectNo(projectNo);
					projectBidCnoVO.setBidNo(bidNo);
					projectBidCnoVO.setCno(Integer.parseInt(_projectBidVO.getVendors()[i]));
					projectDAO.projectBidCnoIns(projectBidCnoVO);
		        }
			}
		}

        File file		= null;
		File tempFile	= null;
		File realFile	= null;
        FileVO fileVO	= null;

        /**
         * 파일 처리
         */
        if(_projectBidVO.getBidFiles() != null) {
        	for(int i=0;i<_projectBidVO.getBidFiles().length;i++) {
	        	file = new File(_projectBidVO.getBidFiles()[i]);
	        	fileVO = new FileVO();
	
				String tempPath = file.getParent();
				String rootPath = fileProp.getDocumentRootAttach();
	
				String realPath = StorageUtil.saveRealPath(fileProp, "01");
				
				fileVO.setFileSn(SecurityUtil.getUuid());
				fileVO.setLinkId(_projectBidVO.getFiles());
				fileVO.setGubun("01");
				fileVO.setInflowType("01");
				fileVO.setUploadType("01");
				fileVO.setUpduser(_projectBidVO.getReguser());// 누구로 할 것인지?
				fileVO.setReguser(_projectBidVO.getReguser());// 누구로 할 것인지?
	
				fileVO.setFileRootPath(rootPath);
				fileVO.setFileTempPath(tempPath);
				fileVO.setFileRealPath(realPath);
				
				fileVO.setLfile(file.getName());
				fileVO.setFileExt(FilenameUtils.getExtension(file.getName()));
				fileVO.setPfile(SecurityUtil.getUuid().concat(".").concat(FilenameUtils.getExtension(file.getName())));
				fileVO.setFileSize(file.length());
	
	
				tempFile = new File(fileVO.getFileTempPath(), fileVO.getLfile());
				realFile = new File(new File(fileVO.getFileRootPath(), fileVO.getFileRealPath()), fileVO.getPfile());
				
				fileDAO.fileIns(fileVO);
				
				/**
				 * 임시파일(CMMN_FILE_TEMP) -> 실제 파일(CMMN_FILE) 이동
				 */
				if(tempFile.exists()) {
					try {
						FileUtils.copyFile(tempFile, realFile);
						realFile.setReadable(true, false);
						realFile.setWritable(false, false);
						realFile.setExecutable(false, false);		    		
						tempFile.delete();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
	
	        }
        }
        
        if(result > 0) {
			// 정상등록 되었을 때
			if("02".equals(_projectBidVO.getBidType())) {
				// 지명입찰인 경우
				Date currentDbTime = sendMailDAO.currentDbTime();
				if(_projectBidVO.getBidBegin().equals(new SimpleDateFormat("yyyy-MM-dd").format(currentDbTime))) {
					// 입찰생성일과 견적시작일이 같을 때 입찰참여 요청 메일 큐 삽입
					List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(projectNo).bidNo(bidNo).build());

					mailDataLst.forEach(mailData -> {
						HashMap<String, String> fileInfo =
								mailService.makeSubmitReqForm(MailVO.builder()
												.mailFormType("BID-01-00")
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
											.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자입찰 참여 요청")
											.senderId(mailData.getCreateUno())
											.senderEmail(mailData.getCreateEmail())
											.receiverId(mailData.getUserKey())
											.receiverType("TO")
											.opt1("BID-01-00")
											.opt2(String.valueOf(mailData.getProjectNo()))
											.opt3(String.valueOf(mailData.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
						}
					});
				}
			}
        }
        
		return result;
	}

	/**
	 * 전자입찰시스템을 통한 입찰 생성
	 *
	 * @param _projectBidVO
	 * @param _projectBidCnoVO
	 * @param _fileTempVO
	 */
	@Override
	public int projectBidIns(ProjectBidVO _projectBidVO, ProjectBidCnoVO _projectBidCnoVO, FileTempVO _fileTempVO){

		int result	= 0;
		int projectNo = _projectBidVO.getProjectNo();
		int bidNo	= projectDAO.projectBidNo(_projectBidVO);

		_projectBidVO.setFiles(SecurityUtil.getUuid());
		_projectBidVO.setBidNo(bidNo);
		_projectBidVO.setBidOrder(0);
		_projectBidVO.setBidState("BI");

		if(StringUtils.isEmpty(_projectBidVO.getBidTbeYn())) {
			_projectBidVO.setBidTbeYn("N");
		}

		if(StringUtils.isEmpty(_projectBidVO.getShowCnoManager())) {
			_projectBidVO.setShowCnoManager("N");
		}

		ProjectBidPeriodVO projectBidPeriodVO = new ProjectBidPeriodVO();
		projectBidPeriodVO.setProjectNo(projectNo);
		projectBidPeriodVO.setBidNo(_projectBidVO.getBidNo());
		projectBidPeriodVO.setBidBegin(_projectBidVO.getBidBegin());
		projectBidPeriodVO.setBidEnd(_projectBidVO.getBidEnd());

		// 입찰 게시글 추가
		result += projectDAO.projectBidIns(_projectBidVO);
		// 견적 시작일, 견적 종료일 추가
		projectDAO.projectBidPeriodIns(projectBidPeriodVO);

		if(result > 0) {
			if("02".equals(_projectBidVO.getBidType())) {
				// 지명입찰일경우 참여가능한 협력업체 세팅
				Optional.ofNullable(_projectBidCnoVO.getArrCno()).ifPresent(arrCno -> {
					for(Integer cno : arrCno) {
						ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
						projectBidCnoVO.setProjectNo(projectNo);
						projectBidCnoVO.setBidNo(bidNo);
						projectBidCnoVO.setCno(cno);
						projectBidCnoVO.setUpduser(_projectBidVO.getUpduser());
						projectBidCnoVO.setReguser(_projectBidVO.getReguser());
						projectDAO.projectBidCnoIns(projectBidCnoVO);
					}
				});

				Date currentDbTime = sendMailDAO.currentDbTime();
				if(_projectBidVO.getBidBegin().equals(new SimpleDateFormat("yyyy-MM-dd").format(currentDbTime))) {
					// 입찰생성일과 견적시작일이 같을 때 입찰참여 요청 메일 큐 삽입
					List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(projectNo).bidNo(bidNo).build());

					mailDataLst.forEach(mailData -> {
						HashMap<String, String> fileInfo =
								mailService.makeSubmitReqForm(MailVO.builder()
												.mailFormType("BID-01-00")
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
											.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자입찰 참여 요청")
											.senderId(mailData.getCreateUno())
											.senderEmail(mailData.getCreateEmail())
											.receiverId(mailData.getUserKey())
											.receiverType("TO")
											.opt1("BID-01-00")
											.opt2(String.valueOf(mailData.getProjectNo()))
											.opt3(String.valueOf(mailData.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
						}
					});
				}
			}

			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _projectBidVO.getFiles());
		}

		return result;
	}

	/**
	 * 전자입찰 게시글 수정(견적 시작 전)
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidUpd(ProjectBidVO _projectBidVO){

		if(StringUtils.isEmpty(_projectBidVO.getBidTbeYn())) {
			_projectBidVO.setBidTbeYn("N");
		}

		if(StringUtils.isEmpty(_projectBidVO.getShowCnoManager())) {
			_projectBidVO.setShowCnoManager("N");
		}

		return projectDAO.projectBidSummaryUpd(_projectBidVO);
	}

	/**
	 * 전자입찰 게시글 수정(견적 시작 후)
	 *
	 * @param _projectBidVO
	 * @param _projectBidCnoVO
	 * @param _fileTempVO
	 * @param _fileVO
	 * @return
	 */
	@Override
	public int projectBidUpd(ProjectBidVO _projectBidVO, ProjectBidCnoVO _projectBidCnoVO, FileTempVO _fileTempVO, FileVO _fileVO){

		if(StringUtils.isEmpty(_projectBidVO.getBidTbeYn())) {
			// TBE Y/N FIXME: DB상에서 default 값을 N으로 수정
			_projectBidVO.setBidTbeYn("N");
		}

		if(StringUtils.isEmpty(_projectBidVO.getShowCnoManager())) {
			// 영업담당자에게 공개여부 FIXME: DB상에서 default 값을 N으로 수정
			_projectBidVO.setShowCnoManager("N");
		}

		int result = 0;
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(_projectBidVO);
		
		if(projectBidSel != null) {
			result = projectDAO.projectBidUpd(_projectBidVO);
			if(projectBidSel.getBidType().equals("02")) {
				// 지명입찰인 경우
				Optional.ofNullable(_projectBidCnoVO.getArrCno()).ifPresent(arrCno -> {
					projectDAO.projectBidCnoDel(_projectBidCnoVO);
					for(Integer cno : arrCno) {
						// 지명된 협력업체 리스트 제거 후 다시 추가
						projectDAO.projectBidCnoIns(
								ProjectBidCnoVO.builder()
										.projectNo(_projectBidVO.getProjectNo())
										.bidNo(projectBidSel.getBidNo())
										.cno(cno)
										.cnoState("N")
										.upduser(_projectBidVO.getUpduser())
										.reguser(_projectBidVO.getReguser())
										.build());
					}

					// 입찰생성일과 견적시작일이 다르고, 견적시작일이 오늘로 바뀐 경우
					if(!projectBidSel.getBidBegin().equals(new SimpleDateFormat("yyyy-MM-dd").format(projectBidSel.getRegdate()))) {
						if(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")).equals(_projectBidVO.getBidBegin())) {
							// 입찰 참여 요청 메일 전송 ( BID-01-00 )
							List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(_projectBidVO.getProjectNo()).bidNo(_projectBidVO.getBidNo()).build());

							mailDataLst.forEach(mailData -> {
								HashMap<String, String> fileInfo =
										mailService.makeSubmitReqForm(MailVO.builder()
														.mailFormType("BID-01-00")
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
											.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자입찰 참여 요청")
											.senderId(mailData.getCreateUno())
											.senderEmail(mailData.getCreateEmail())
											.receiverId(mailData.getUserKey())
											.receiverType("TO")
											.opt1("BID-01-00")
											.opt2(String.valueOf(mailData.getProjectNo()))
											.opt3(String.valueOf(mailData.getBidNo()))
											.refDirPath(fileInfo.get("dirPath"))
											.refFileName(fileInfo.get("fileName"))
											.build());
								}
							});
						}
					}

				});
			}

			// projectBidSel의 날짜가 오늘이 아니고, _projectBidVO날짜가 오늘일 때 견적요청 메일 전송
			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, projectBidSel.getFiles());
		}
		
		return result;
	}


	/**
	 * 공고 유찰 상태로 업데이트
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidReservedTickerUpd(ProjectBidVO _projectBidVO){
		_projectBidVO.setBidState("RT");
		return projectDAO.projectBidStateUpd(_projectBidVO);
	}

	/**
	 * 공고 견적종료 상태로 업데이트
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidEstimateTerminationUpd(ProjectBidVO _projectBidVO){
		
		int result = 0;

		/**
		 * 1. 공개 입찰은 상태 값만 변경
		 * 2. 지명 입찰은 업체가 참여 하지 않았을 경우, 참여하지 않은 업체 탈락 처리 한다.
		 */
		
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(_projectBidVO);

		if(projectBidSel!=null) {
			
			_projectBidVO.setBidState("ET");
			result += projectDAO.projectBidStateUpd(_projectBidVO);
			
			if(projectBidSel.getBidType().equals("02")) {

				/**
				 * 지명 입찰, 참여하지 않은 업체 탈락 처리
				 * 견적서를 제출한 업체 정보 조회
				 */
				ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
				projectBidCnoVO.setProjectNo(_projectBidVO.getProjectNo());
				projectBidCnoVO.setBidNo(_projectBidVO.getBidNo());
				/**
				 * 지명 업체 조회
				 */
				List<ProjectBidCnoVO> projectBidCnoLst = projectDAO.projectBidCnoLst(projectBidCnoVO);

				/**
				 * 견적서를 제출한 업체 조회
				 */
				ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
				projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
				projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimateLst(projectBidCnoEstimateVO);
				
				boolean cnoCheck = false;
				if(projectBidCnoLst.size() > 0) {
					ProjectBidCnoVO projectBidCnoTempVO = null; 
					for(int i=0;i<projectBidCnoLst.size();i++) {
						projectBidCnoTempVO = projectBidCnoLst.get(i);
						if(projectBidCnoTempVO.getCno()!=null) {
							cnoCheck = false;
							if(projectBidCnoEstimateLst.size() > 0) {
								ProjectBidCnoEstimateVO projectBidCnoEstimateTempVO = null;
								for(int j=0;j<projectBidCnoEstimateLst.size();j++) {
									projectBidCnoEstimateTempVO = projectBidCnoEstimateLst.get(j);
									if(projectBidCnoEstimateTempVO.getBidOrder() == _projectBidVO.getBidOrder() && projectBidCnoEstimateTempVO.getEstimateOrder() == null) {
										if(projectBidCnoEstimateTempVO.getCno()!=null) {
											if(projectBidCnoTempVO.getCno().equals(projectBidCnoEstimateTempVO.getCno())) {
												cnoCheck = true;
											}
										}
									}
								}
							}
							
							if(!cnoCheck) {
								/**
								 * 제출을 하지 않았을 경우, 지명 업체 견적 제외 처리
								 */
								projectBidCnoVO.setCno(projectBidCnoTempVO.getCno());
								projectBidCnoVO.setCnoState("O");
								projectBidCnoVO.setUpduser(_projectBidVO.getUpduser());
								projectDAO.projectBidCnoStateUpd(projectBidCnoVO);
							}
						}
					}
				}
				
			}
		}
			
		return result;
	}

	/**
	 * 공고 최종견적 종료 상태로 변경
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidFinalEstimateTerminationUpd(ProjectBidVO _projectBidVO){
		int result = 0;
		
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(_projectBidVO);

		if(projectBidSel!=null) {

			/**
			 * 최종견적 종료 상태로 변경
			 */
			_projectBidVO.setBidState("FT");
			result += projectDAO.projectBidStateUpd(_projectBidVO);
			
		}		
		
		return result;
	}

	/**
	 * 공고 재견적 상태로 변경
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidReestimateUpd(ProjectBidVO _projectBidVO){
		int result = 0;
		
		/**
		 * 재견적을 할 경우
		 * BID_BEGIN 현재 시간, BID_END 날짜 수정(입력받은)
		 */
		
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(_projectBidVO); 
		
		if(projectBidSel != null) {
			
			projectBidSel.setBidEnd(_projectBidVO.getBidEnd());
			projectBidSel.setBidState("RE");
			projectBidSel.setUpduser(_projectBidVO.getUpduser());
			
			ProjectBidPeriodVO projectBidPeriodVO = new ProjectBidPeriodVO();
			projectBidPeriodVO.setProjectNo(projectBidSel.getProjectNo());
			projectBidPeriodVO.setBidNo(projectBidSel.getBidNo());
			projectBidPeriodVO.setBidBegin(projectBidSel.getBidBegin());
			projectBidPeriodVO.setBidEnd(_projectBidVO.getBidEnd());

			result += projectDAO.projectBidOrderUpd(projectBidSel);
			result += projectDAO.projectBidPeriodIns(projectBidPeriodVO);

			if(result > 0) {
				List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(projectBidSel.getProjectNo()).bidNo(projectBidSel.getBidNo()).build());

				mailDataLst.forEach(mailData -> {
					if(Optional.ofNullable(mailData.getCnoState()).isEmpty()) {
						// 견적제외되지 않은 업체에게 재견적 요청 메일 전송
						HashMap<String, String> fileInfo =
								mailService.makeSubmitReqForm(MailVO.builder()
												.mailFormType("BID-04-00")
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
									.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 재견적 요청")
									.senderId(mailData.getCreateUno())
									.senderEmail(mailData.getCreateEmail())
									.receiverId(mailData.getUserKey())
									.receiverType("TO")
									.opt1("BID-04-00")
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
		
		return result;
	}


	/**
	 * 공고 TBE 시작 상태로 변경
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidLeStartUpd(ProjectBidVO _projectBidVO){

		/**
		 * TBE 시작
		 * 차수 증가
		 * 이전 차수 업체 복사, 업체 정보만 복사
		 * 상태값 LB로 변경
		 */

		ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
		projectBidCnoEstimateVO.setProjectNo(_projectBidVO.getProjectNo());
		projectBidCnoEstimateVO.setBidNo(_projectBidVO.getBidNo());
		projectBidCnoEstimateVO.setBidOrder(_projectBidVO.getBidOrder());

		List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimatePrevOrderLst(projectBidCnoEstimateVO);
		if(projectBidCnoEstimateLst!=null) {
			ProjectBidCnoEstimateVO projectBidCnoEstimateTempVO = null;
			for(int i=0;i<projectBidCnoEstimateLst.size();i++) {
				projectBidCnoEstimateTempVO = projectBidCnoEstimateLst.get(i);
				if(projectBidCnoEstimateTempVO!=null) {
					
					projectBidCnoEstimateTempVO.setBidOrder(projectBidCnoEstimateTempVO.getBidOrder()+1);
					projectBidCnoEstimateTempVO.setUpduser(_projectBidVO.getReguser());
					projectBidCnoEstimateTempVO.setReguser(_projectBidVO.getReguser());
					
					projectDAO.projectBidCnoEstimateIns(projectBidCnoEstimateTempVO);
				}
			}
		}
		
		_projectBidVO.setBidOrder(_projectBidVO.getBidOrder()+1);
		_projectBidVO.setBidState("LB");
		int result = projectDAO.projectBidStateOrderUpd(_projectBidVO);
		

		// TBE 시작 시 마다 LE에게 안내 메일 전송
		if(result > 0 ) {
			MailVO mailData = mailService.mailDataSel(MailVO.builder()
					.projectNo(_projectBidVO.getProjectNo())
					.bidNo(_projectBidVO.getBidNo())
					.build());

			HashMap<String, String> fileInfo = mailService.makeTbeStartForm(MailVO.builder()
							.projectNo(mailData.getProjectNo())
							.projectName(mailData.getProjectName())
							.bidNo(mailData.getBidNo())
							.bidName(mailData.getBidName())
							.leEmail(mailData.getLeEmail())
							.leName(mailData.getLeName())
							.createEmail(mailData.getCreateEmail())
							.createName(mailData.getCreateName())
							.createTel(mailData.getCreateTel())
							.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " TBE 평가 요청")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getLeUno())
								.receiverEmail(mailData.getLeEmail())
								.receiverType("TO")
								.opt1("BID-03-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(String.valueOf(mailData.getBidNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}
		}

		return result;
	}

	/**
	 * 공고 TBE 종료 상태로 변경
	 *
	 * @param _projectBidVO
	 * @return
	 */
	@Override
	public int projectBidLeEndUpd(ProjectBidVO _projectBidVO){
		
		int result = 0;
		ProjectBidVO projectBidSel = projectDAO.projectBidSel(_projectBidVO);
		if(projectBidSel != null) {
			if(projectBidSel.getBidState().equals("LB")) {

				/**
				 * 현재 TBE 시작 일 경우에만 종료 처리 가능
				 */
				
				ProjectBidCnoEstimateVO projectBidCnoEstimateVO = new ProjectBidCnoEstimateVO();
				projectBidCnoEstimateVO.setProjectNo(projectBidSel.getProjectNo());
				projectBidCnoEstimateVO.setBidNo(projectBidSel.getBidNo());
				
				List<ProjectBidCnoEstimateVO> projectBidCnoEstimateLst = projectDAO.projectBidCnoEstimateLst(projectBidCnoEstimateVO);

				if(projectBidCnoEstimateLst.size() > 0) {
					ProjectBidCnoEstimateVO projectBidCnoEstimateTempVO = null;
					for(int i=0;i<projectBidCnoEstimateLst.size();i++) {
						projectBidCnoEstimateTempVO = projectBidCnoEstimateLst.get(i);
						
						if(
							projectBidSel.getProjectNo().equals(projectBidCnoEstimateTempVO.getProjectNo()) && 
							projectBidSel.getBidNo().equals(projectBidCnoEstimateTempVO.getBidNo())			&&
							projectBidSel.getBidOrder().equals(projectBidCnoEstimateTempVO.getBidOrder())	&&
							projectBidSel.getEstimateOrder() == null										&&
							projectBidCnoEstimateTempVO.getEstimateOrder() == null
						) {

							if(StringUtils.defaultString(projectBidCnoEstimateTempVO.getTempCnoState()).equals("O")) {

								ProjectBidCnoVO projectBidCnoVO = new ProjectBidCnoVO();
								projectBidCnoVO.setProjectNo(projectBidSel.getProjectNo());
								projectBidCnoVO.setBidNo(projectBidSel.getBidNo());
								projectBidCnoVO.setCnoState("O");
								projectBidCnoVO.setCno(projectBidCnoEstimateTempVO.getCno());
								projectBidCnoVO.setUpduser(_projectBidVO.getUpduser());
								
								ProjectBidCnoEstimateVO projectBidCnoEstimateEstimateVO = new ProjectBidCnoEstimateVO();
								projectBidCnoEstimateEstimateVO.setProjectNo(projectBidSel.getProjectNo());
								projectBidCnoEstimateEstimateVO.setBidNo(projectBidSel.getBidNo());
								projectBidCnoEstimateEstimateVO.setBidOrder(projectBidSel.getBidOrder());
								projectBidCnoEstimateEstimateVO.setCnoState("O");
								projectBidCnoEstimateEstimateVO.setCno(projectBidCnoEstimateTempVO.getCno());
								projectBidCnoEstimateEstimateVO.setUpduser(_projectBidVO.getUpduser());
								
								result += projectDAO.projectBidCnoStateUpd(projectBidCnoVO); 	// 지명 업체 탈락 처리
								result += projectDAO.projectBidCnoEstimateStateUpd(projectBidCnoEstimateEstimateVO);	// 견적서에 업체 탈락 처리
								
							}

							_projectBidVO.setBidState("LE");	// TBE 종료 상태 변경

							result += projectDAO.projectBidStateUpd(_projectBidVO);
						}
					}
				}
			}
		}
		
		return result;
	}
	
}
