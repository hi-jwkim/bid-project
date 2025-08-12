package dexcore.project.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.Security;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.cmmn.vo.MailVO;
import dexcore.common.config.loader.PropertyLoader;
import dexcore.member.service.UserAuthService;
import dexcore.member.vo.UserAuthVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.objenesis.strategy.StdInstantiatorStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.Kryo.DefaultInstantiatorStrategy;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.ktnet.pdf.document.PdfUtils;
import com.ktnet.pdf.security.PdfPkcs7;
import com.ktnet.pdf.security.Pkcs7Generator;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.TransformMatrix;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.codec.PngImage;

import dexcore.cmmn.dao.FileDAO;
import dexcore.cmmn.vo.FileTempVO;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.store.StorageUtil;
import dexcore.common.util.FileUtil;
import dexcore.common.util.SecurityUtil;
import dexcore.project.dao.ProjectDAO;
import dexcore.project.service.ProjectContractService;
import dexcore.project.vo.ProjectContractSearchVO;
import dexcore.project.vo.ProjectContractVO;
import tradesign.crypto.provider.CaPubs;
import tradesign.crypto.provider.JeTS;
import tradesign.pki.util.JetsUtil;

@Slf4j
@Service("projectContractService")
public class ProjectContractServiceImpl extends EgovAbstractServiceImpl implements ProjectContractService{

	private PropertyLoader pl = PropertyLoader.getInstance();

	@Autowired
	private FileProp fileProp;

	@Autowired private ProjectContractService projectContractService;
	@Autowired private UserAuthService userAuthService;
	@Autowired private MailService mailService;
	@Autowired private MailQueueService mailQueueService;

	@Resource(name="fileDAO")
	private FileDAO fileDAO;

	@Resource(name="projectDAO")
	private ProjectDAO projectDAO;
	
	@Override
	public List<ProjectContractSearchVO> projectContractSearchLst(ProjectContractSearchVO _projectContractSearchVO){
		return projectDAO.projectContractSearchLst(_projectContractSearchVO);
	}
	
	@Override
	public List<ProjectContractSearchVO> projectContractLst(ProjectContractSearchVO _projectContractSearchVO){
		return projectDAO.projectContractLst(_projectContractSearchVO);
	}
	
	@Override
	public List<ProjectContractSearchVO> projectContractSel(ProjectContractSearchVO _projectContractSearchVO){
		return projectDAO.projectContractSel(_projectContractSearchVO);
	}
	
	@Override
	public ProjectContractSearchVO projectContractFinalSel(ProjectContractSearchVO _projectContractSearchVO){
		return projectDAO.projectContractFinalSel(_projectContractSearchVO);
	}
	
	@Override
	public int projectContractSearchCnt(ProjectContractSearchVO _projectContractSearchVO){
		return projectDAO.projectContractSearchCnt(_projectContractSearchVO);
	}

	@Override
	public int projectContractBidNoCnt(ProjectContractVO _projectContractVO){
		return projectDAO.projectContractBidNoCnt(_projectContractVO);
	}

	@Override
	public String projectContractStateCode(ProjectContractSearchVO _vo1) {
		return projectDAO.projectContractStateCode(_vo1);
	}

	@Override
	public int projectContractIns(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO){
		
		int result		= 0;
		int contractNo	= projectDAO.projectContractNo(_projectContractVO); 

		_projectContractVO.setFiles(SecurityUtil.getUuid());
		_projectContractVO.setContractNo(contractNo);
		_projectContractVO.setContractOrder(0);
		_projectContractVO.setFinalOrderYn("Y");
		_projectContractVO.setContractState("I");
		
		/**
		 * 계약 등록
		 */
		result += projectDAO.projectContractIns(_projectContractVO);

		FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _projectContractVO.getFiles());

		if(result > 0) {
			MailVO mailData = mailService.mailDataSel(MailVO.builder().projectNo(Integer.parseInt(_projectContractVO.getProjectNo())).contractNo(contractNo).build());

			HashMap<String, String> fileInfo =
					mailService.makeContractCreatedForm(MailVO.builder()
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
									.companyEmail(mailData.getCompanyEmail())
									.staffName(mailData.getStaffName())
									.staffEmail(mailData.getStaffEmail())
									.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getContractName() + " 전자계약 서명 요청")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getUserKey())
								.receiverType("TO")
								.opt1("CONT-01-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
								.opt4(String.valueOf(mailData.getContractNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}
		}
		
		return result;
	}

	@Override
	public int projectContractChangeIns(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO){
		
		int result		= 0;

		ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();
		projectContractSearchVO.setProjectNo(_projectContractVO.getProjectNo());
		projectContractSearchVO.setContractNo(_projectContractVO.getContractNo());
		
		ProjectContractSearchVO projectContractSel = projectDAO.projectContractFinalSel(projectContractSearchVO);

		if(projectContractSel != null) {
			
			projectDAO.projectContractFinalOrderNoUpd(_projectContractVO);

			_projectContractVO.setFiles(SecurityUtil.getUuid());
			_projectContractVO.setContractNo(projectContractSel.getContractNo());
			_projectContractVO.setContractOrder(projectContractSel.getContractOrder()+1);
			_projectContractVO.setFinalOrderYn("Y");
			_projectContractVO.setContractState("I");
			_projectContractVO.setInputGubun(projectContractSel.getInputGubun());
			_projectContractVO.setPono(projectContractSel.getPono());
			
			/**
			 * 계약 등록
			 */
			result += projectDAO.projectContractIns(_projectContractVO);

			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _projectContractVO.getFiles());
			
		}
		
		return result;
	}

	@Override
	public int projectContractChangeApiIns(ProjectContractVO _projectContractVO, ProjectContractSearchVO _projectContractSel){

		int result		= 0;

		if(_projectContractSel != null) {
			
			projectDAO.projectContractFinalOrderNoUpd(_projectContractVO);

			_projectContractVO.setFiles(SecurityUtil.getUuid());
			_projectContractVO.setContractNo(_projectContractSel.getContractNo());
			_projectContractVO.setContractOrder(_projectContractSel.getContractOrder()+1);
			_projectContractVO.setFinalOrderYn("Y");
			_projectContractVO.setContractState("I");
			_projectContractVO.setInputGubun(_projectContractSel.getInputGubun());
			_projectContractVO.setPono(_projectContractSel.getPono());
			_projectContractVO.setBidNo(_projectContractSel.getBidNo());
			_projectContractVO.setCno(_projectContractSel.getCno());
			
			/**
			 * 계약 등록
			 */
			result += projectDAO.projectContractIns(_projectContractVO);

	        File file		= null;
			File tempFile	= null;
			File realFile	= null;
	        FileVO fileVO	= null;
	        
	        if(_projectContractVO.getContractFiles()!=null) {
	        
	        	/**
	        	 * 파일 처리
	        	 */
	        	file = new File(_projectContractVO.getContractFiles());
	        	fileVO = new FileVO();

				String tempPath = file.getParent();
				String rootPath = fileProp.getDocumentRootAttach();
	
				String realPath = StorageUtil.saveRealPath(fileProp, "01");
				
				fileVO.setFileSn(SecurityUtil.getUuid());
				fileVO.setLinkId(_projectContractVO.getFiles());
				fileVO.setGubun("01");
				fileVO.setInflowType("01");
				fileVO.setUploadType("01");
				fileVO.setUpduser(String.valueOf(_projectContractVO.getReguser()));
				fileVO.setReguser(String.valueOf(_projectContractVO.getReguser()));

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
				 * 파일 이동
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
		
		return result;
	}

	@Override
	public int projectContractApiIns(ProjectContractVO _projectContractVO){

		int result = 0;
		int contractNo	= projectDAO.projectContractNo(_projectContractVO); 
	
		_projectContractVO.setFiles(SecurityUtil.getUuid());
		_projectContractVO.setContractNo(contractNo);
		_projectContractVO.setContractOrder(0);
		_projectContractVO.setFinalOrderYn("Y");
		_projectContractVO.setContractState("I");
		_projectContractVO.setInputGubun("03");

		if(_projectContractVO.getRevenueStamp() != null) {
			_projectContractVO.setRevenueStamp(_projectContractVO.getRevenueStamp());
		}else {
			_projectContractVO.setRevenueStamp("N");
		}

		result += projectDAO.projectContractIns(_projectContractVO);

        File file = null;
		File tempFile = null;
		File realFile = null;
        FileVO fileVO = null;
        if(_projectContractVO.getContractFiles()!=null) {
        	file = new File(_projectContractVO.getContractFiles());
        	fileVO = new FileVO();

			String tempPath = file.getParent();
			String rootPath = fileProp.getDocumentRootAttach();

			String realPath = StorageUtil.saveRealPath(fileProp, "01");
			
			fileVO.setFileSn(SecurityUtil.getUuid());
			fileVO.setLinkId(_projectContractVO.getFiles());
			fileVO.setGubun("01");
			fileVO.setInflowType("01");
			fileVO.setUploadType("01");
			fileVO.setUpduser(String.valueOf(_projectContractVO.getReguser()));
			fileVO.setReguser(String.valueOf(_projectContractVO.getReguser()));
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
			 * 파일 이동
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

		if(result > 0) {
			MailVO mailData = mailService.mailDataSel(MailVO.builder().projectNo(Integer.parseInt(_projectContractVO.getProjectNo())).contractNo(contractNo).build());

			HashMap<String, String> fileInfo =
					mailService.makeContractCreatedForm(MailVO.builder()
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
									.companyEmail(mailData.getCompanyEmail())
									.staffName(mailData.getStaffName())
									.staffEmail(mailData.getStaffEmail())
									.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getContractName() + " 전자계약 서명 요청")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getUserKey())
								.receiverType("TO")
								.opt1("CONT-01-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
								.opt4(String.valueOf(mailData.getContractNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}
		}
		
		return result;
	}
	
	@Override
	public int projectContractUpd(ProjectContractVO _projectContractVO, FileTempVO _fileTempVO, FileVO _fileVO){
		
		int result		= 0;

		ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();
		projectContractSearchVO.setProjectNo(_projectContractVO.getProjectNo());
		projectContractSearchVO.setContractNo(_projectContractVO.getContractNo());
		projectContractSearchVO.setContractOrder(_projectContractVO.getContractOrder());
		
		ProjectContractSearchVO projectContractSel = projectDAO.projectContractFinalSel(projectContractSearchVO);

		if(projectContractSel != null) {

			_projectContractVO.setContractOrder(projectContractSel.getContractOrder());
			result += projectDAO.projectContractUpd(_projectContractVO);

			FileUtil.cmmnFileIns(fileProp, fileDAO, _fileTempVO, _fileVO, projectContractSel.getFiles());
			
		}		
		
		return result;
	}

	/**
	 * 전자계약 계약취소 / 계약 복원 비즈니스
	 *
	 * @param _projectContractVO
	 * @return
	 */
	@Override
	public int projectContractCancelUpd(ProjectContractVO _projectContractVO) {

		int result = 0;
		// 상태 변경

		try {
			// 상태 업데이트
			result += projectDAO.projectContractStateUpd(_projectContractVO);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * 전자계약 계약취소 / 계약 복원 API
	 *
	 * @param _vo1
	 * @return
	 */
	@Override
	public HashMap<String, String> projectContractCancelApiUpd(ProjectContractVO _vo1) {
		HashMap<String, String> rtn = new HashMap<>();

		rtn.put("ResultType", "Error");
		rtn.put("ValueType", "String");

		try {
				ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();
				projectContractSearchVO.setProjectNo(_vo1.getProjectNo());
				projectContractSearchVO.setContractNo(_vo1.getContractNo());

				UserAuthVO userAuthVO = new UserAuthVO();
				userAuthVO.setUno(_vo1.getUpduser());

				// 요청한 전자계약 객체 조회
				ProjectContractSearchVO projectContractSel =
						projectContractService.projectContractFinalSel(projectContractSearchVO);

				// 선택된 전자계약의 현재 상태코드 조회
//				String currentStateCode =
//						projectContractService.projectContractStateCode(projectContractSearchVO);

				// upduser 객체 조회
				UserAuthVO userSel = userAuthService.userAuthUnoSel(userAuthVO);

				if(Optional.ofNullable(projectContractSel).isEmpty()) {
					rtn.put("Value", "전자계약이 유효하지 않습니다.");
				} else if(Optional.ofNullable(userSel).isEmpty()) {
					rtn.put("Value", "사용자가 유효하지 않습니다.");
				}
// FIXME:: F->F 로 가거나 C->C로 가는걸 막아야 할 때 주석 해제

//				else if(currentStateCode.equals(contractState)) {
//					rtn.put("Value", "현재 상태코드를 확인해주세요.");
//				}
				else {
					projectContractService.projectContractCancelUpd(_vo1);
					rtn.put("ResultType", "Success");
					rtn.put("ValueType", "String");
					rtn.put("Value", _vo1.getContractNo().toString());
				}

		} catch (Exception e) {
			e.printStackTrace();
			rtn.put("Value", "알 수 없는 오류가 발생하였습니다.[ " + System.currentTimeMillis() + " ]");
			return rtn;
		}

		return rtn;
	}

	/**
	 * 계약서 파일 업로드 비즈니스
	 *
	 * @param _projectContractVO
	 * @param _request
	 * @return
	 */
	@Override
	public HashMap<String, Object> projectContractFileUpload(ProjectContractVO _projectContractVO, HttpServletRequest _request){

		HashMap<String, Object> dataMap = new HashMap<String, Object>();

		ProjectContractSearchVO projectContractVO = new ProjectContractSearchVO();
		projectContractVO.setProjectNo(_projectContractVO.getProjectNo());
		projectContractVO.setContractNo(_projectContractVO.getContractNo());
		
		ProjectContractSearchVO projectContractSel = projectDAO.projectContractFinalSel(projectContractVO);
		
		if(projectContractSel!=null) {
			
			List<String> linkIdLst = new ArrayList<String>();
			
			String root_path	= fileProp.getDocumentRootAttach();
			String upload_path	= root_path + "/sign/";
			String pdfFileName	= "";

			linkIdLst.add(projectContractSel.getFiles());
			
			if(linkIdLst.size() > 0) {
				
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
				
				FileVO fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileDAO.fileLst(fileVO);
				if(fileLst.size()>0) {
					for(int i=0;i<fileLst.size();i++) {
						fileVO = fileLst.get(i);
						if(fileVO!=null) {
							upload_path = fileVO.getFileRealPath();
							pdfFileName = fileVO.getPfile();
						}
					}
				}
				
			}
			
			File f = new File(root_path+upload_path, pdfFileName);
			
			// 프로퍼티
			String PROP_PATH = root_path + "/data/config/tradesign3280.properties";

			try {
	
				JeTS.installProvider(PROP_PATH);
				
				//@@ TSA 사용시 계정 및 PWD 조정 필수
				String TSA_URL				= "https://tsa.tradesign.net:8093/service/timestamp/issue";
				String TSA_ID				= "test";
				String TSA_PWD				= "testPwd";
				String TST_HASH_ALGORITHM	= "SHA256";
				String HASH_ALGORITHM		= "SHA256";
				
	
				String PDF_PKCS7_SERIALIZE_FILE			= "PdfPkcs7.ser";
				String PKCS7_GENERATOR_SERIALIZE_FILE	= "Pkcs7Generator.ser";
	
				String certStr = _request.getParameter("signCert");	
				certStr = certStr.replace("-----BEGIN CERTIFICATE-----",	"");
				certStr = certStr.replace("-----END CERTIFICATE-----",		"");
	
				byte[] signCert = JetsUtil.base64ToBytes(certStr);
	
				//@@ 옵션 조정 필수
				boolean includeTST	= false;	// TimeStamp 포함여부
				boolean withText	= false; 	// 인장 위 Text 사용여부
				boolean append		= false; 	// 추가 서명 여부
	
				// PDF 파일 읽기 (Client 에서 업로드된 파일, 서버에 있는 파일)
				FileInputStream fis	= new FileInputStream(f);
				PdfPkcs7 pdfPkcs7	= new PdfPkcs7(new PdfReader(fis), append);
	
				// LTV 사용시 필수. 
				pdfPkcs7.setSigner(signCert); //for external ltv signature : client(web) must send the signerCert first
	
				//@@ 인장위치 좌표 : 페이지 왼쪽 아래 코너 좌표 : (0,0)
				Rectangle imgRect = new Rectangle(400, 700, 500, 800);
	
				//@@ 이미지 파일 폴더 위치 수정 필수
				String tsaImgPath = root_path + "/data/resources/ktnet_tsa.png";
				FileInputStream fisImg = new FileInputStream(tsaImgPath);
				Image img = null; //나중에 null 처리로 이미지 삭제 -tsjang
	
				pdfPkcs7.setVisibleSignature(img, 1, imgRect);
	
				//@@ layer1 : adobe 검증성공 이미지 크기/사이즈 설정.
				TransformMatrix layer1TransMatrix = new TransformMatrix();
				layer1TransMatrix.setXTrans(20);
				layer1TransMatrix.setYTrans(20);
				layer1TransMatrix.setXScale((float) 0.5);
				layer1TransMatrix.setYScale((float) 0.5);
				pdfPkcs7.setLayer1TransMatrix(layer1TransMatrix);
				
				// 모두 0 으로 넣으면 보이지 않게 된다.  (체크 박스 안보이도록 설정)
				pdfPkcs7 = com.ktnet.pdf.document.PdfUtils.setValidityMark(pdfPkcs7, 0, 0, 0.0f, 0.0f); 
	
				if (withText) {
					//@@ Text 지정시 위치 및 문구 수정
					Rectangle textRect = new Rectangle(405, 660, 540, 680);
					SimpleDateFormat sd = new SimpleDateFormat("날짜 : yyyy.MM.dd HH:mm:ss z");
					String text = sd.format(new Date());
	
					//@@ 리소스 파일 폴더 위치 수정 필수
					String fontPath = root_path + "/openweb/pkiwithpdfjava/resources/gulim.ttc";
					BaseFont objBaseFont = BaseFont.createFont(fontPath + ",0", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
					Font font = new Font(objBaseFont, 12);
	
					pdfPkcs7.setVisibleText(text, font, textRect);
				}
	
				if (includeTST) {
					pdfPkcs7.setTSAInfo(TSA_URL, TSA_ID, TSA_PWD, TST_HASH_ALGORITHM);
				}
	
				if (includeTST) {
					pdfPkcs7.setTSAInfo(TSA_URL, TSA_ID, TSA_PWD, TST_HASH_ALGORITHM);
				}
	
				Pkcs7Generator pkcs7Gen = new Pkcs7Generator(pdfPkcs7.getAdobeLtvCrls(), pdfPkcs7.getSignerCertChain(), pdfPkcs7.getTSAClient());
	
				ByteArrayOutputStream bout		= new ByteArrayOutputStream();
				byte[] contentHash				= null;
				
				try {
					contentHash				= pdfPkcs7.getContentHash(bout, projectContractSel.getCompanyKor(), HASH_ALGORITHM);
				}catch(Exception e) {
					e.printStackTrace();
				}
				
				byte[] authAttr					= pkcs7Gen.getPkcs7AuthAttr(contentHash, HASH_ALGORITHM);
				java.security.MessageDigest md	= java.security.MessageDigest.getInstance(HASH_ALGORITHM);
	
				//PDF HASH 추출
				byte[] authAttrHash = md.digest(authAttr);
				
				fisImg.close();
				
				//@@ seq 는 생성 방식 수정 필수
				//String seq = Long.toString(Calendar.getInstance().getTime().getTime());
				String seq = f.getName();
	
				//객체직렬화	
				serialize(pdfPkcs7, root_path + upload_path + "/" + seq + PDF_PKCS7_SERIALIZE_FILE);
				serialize(pkcs7Gen, root_path + upload_path + "/" + seq + PKCS7_GENERATOR_SERIALIZE_FILE);
	
				fis.close();
				
				// Client 전달되는 값들
				String hashVal			= JetsUtil.toBase64String(authAttrHash);
				String contentHashStr	= JetsUtil.toBase64String(contentHash);
				String authAttrStr		= JetsUtil.toBase64String(authAttr);
				
				dataMap.put("hashVal", hashVal);
				dataMap.put("contentHashStr", contentHashStr);
				dataMap.put("authAttrStr", authAttrStr);
				dataMap.put("seq", seq);
	
			} catch(Exception e) {
			    e.printStackTrace();
			}

		}
		
		return dataMap;
	}

	/**
	 * 전자계약서 서명 비즈니스
	 *
	 * @param _projectContractVO
	 * @param _request
	 * @return
	 */
	@Override
	public HashMap<String, Object> projectContractDigitalSign(ProjectContractVO _projectContractVO, HttpServletRequest _request){


		HashMap<String, Object> dataMap = new HashMap<String, Object>();

		ProjectContractSearchVO projectContractVO = new ProjectContractSearchVO();
		projectContractVO.setProjectNo(_projectContractVO.getProjectNo());
		projectContractVO.setContractNo(_projectContractVO.getContractNo());
		
		ProjectContractSearchVO projectContractSel = projectDAO.projectContractFinalSel(projectContractVO);
		
		if(projectContractSel!=null) {
	
			FileVO fileVO = null;
			List<String> linkIdLst = new ArrayList<String>();
			
			String upload_path	= "";
			String pdfFileName	= "";
			String root_path	= fileProp.getDocumentRootAttach();

			linkIdLst.add(projectContractSel.getFiles());
			
			if(linkIdLst.size() > 0) {
				
				String[] linkId = linkIdLst.toArray(new String[linkIdLst.size()]);
				
				fileVO = new FileVO();
				fileVO.setArrLinkId(linkId);
				List<FileVO> fileLst = fileDAO.fileLst(fileVO);
				if(fileLst.size()>0) {
					for(int i=0;i<fileLst.size();i++) {
						fileVO = fileLst.get(i);
						if(fileVO!=null) {
							if(fileVO.getGubun().equals("01")) {
								upload_path = fileVO.getFileRealPath();
								pdfFileName = fileVO.getPfile();
								File originalFile	= new File(root_path+upload_path, pdfFileName);
								File copyFile		= new File(root_path+upload_path, FilenameUtils.getBaseName(pdfFileName).concat("_1signed.pdf"));
								try {
									FileUtils.copyFile(originalFile, copyFile);
								} catch (IOException e) {
									e.printStackTrace();
								}
							}
						}
					}
				}
			}
			
			String pdfFileName1 = FilenameUtils.getBaseName(pdfFileName).concat("_1signed").concat(".pdf");
			String pdfFileName2 = FilenameUtils.getBaseName(pdfFileName).concat("_2signed").concat(".pdf");
			
			String ORIGINAL		= root_path + upload_path + pdfFileName1;
			String SIGNED		= root_path + upload_path + pdfFileName2;
	
			//signature
			String sigName		= "hitecheng";
	
			//algorithms
			String HASH_ALGORITHM = "SHA256";
	
			String PROP_PATH = root_path + "/data/config/tradesign3280.properties";

			try {
				JeTS.installProvider(PROP_PATH);
				
				String PDF_PKCS7_SERIALIZE_FILE			= "PdfPkcs7.ser";
				String PKCS7_GENERATOR_SERIALIZE_FILE	= "Pkcs7Generator.ser";
				String DIGEST_ENC_ALG					= "RSA";
	
				String seq 				= _request.getParameter("seq");
				String signatureStr		= _request.getParameter("signatureStr");
				String contentHashStr	= _request.getParameter("contentHashStr");
				String authAttrStr		= _request.getParameter("authAttrStr");
	
				byte[] rsaSig		= JetsUtil.base64ToBytes(signatureStr);
				byte[] contentHash	= JetsUtil.base64ToBytes(contentHashStr);
				byte[] authAttr		= JetsUtil.base64ToBytes(authAttrStr);
	
				String fileSavePath = root_path + upload_path;
	
				//deSerialize
				PdfPkcs7 pdfPkcs7		= (PdfPkcs7)deSerialize(fileSavePath + "/" + seq + PDF_PKCS7_SERIALIZE_FILE, PdfPkcs7.class);	
				Pkcs7Generator pkcs7Gen	= (Pkcs7Generator)deSerialize(fileSavePath + "/" + seq + PKCS7_GENERATOR_SERIALIZE_FILE, Pkcs7Generator.class);	
				
				byte[] pkcs7SignedData	= pkcs7Gen.getPkcs7BySignature(contentHash, authAttr, rsaSig, DIGEST_ENC_ALG);
	
				pdfPkcs7.makeByPkcs7(pkcs7SignedData);
	
				//File resultPdfFile = new File(fileSavePath + "/" + seq + "result.pdf");
				File resultPdfFile		= new File(fileSavePath, pdfFileName1);
				
				FileOutputStream fos	= new FileOutputStream(resultPdfFile);
	
				ByteArrayOutputStream baout = (ByteArrayOutputStream) pdfPkcs7.getOriginalout();
				IOUtils.write(baout.toByteArray(), fos);
	
				baout.close();
				fos.close();
	
				
				JeTS.installProvider(PROP_PATH);
				JeTS.setCapubs(CaPubs.all);
				Security.addProvider(new BouncyCastleProvider());

				//cert
				String CERT_PATH		= root_path + pl.getProperty("cert.cert.path");
				String PRIV_PATH		= root_path + pl.getProperty("cert.priv.path");
				final String PRIV_PWD	= pl.getProperty("cert.priv.pwd");

				byte[] encPrivateKey;
				byte[] signerCert;
				char[] signerCertPassword;
	
				encPrivateKey		= IOUtils.toByteArray(new FileInputStream(PRIV_PATH));
				signerCert			= IOUtils.toByteArray(new FileInputStream(CERT_PATH));
				signerCertPassword	= PRIV_PWD.toCharArray();
				
				//make
				//signPdf(ORIGINAL, SIGNED, false, true, true, sigName);
				
				FileInputStream fin	= new FileInputStream(ORIGINAL);
				PdfReader reader	= new PdfReader(fin, "!2qwsaqwsa".getBytes());
				
				PdfPkcs7 pdfPkcs7Gen = new PdfPkcs7(reader, true);
				//	pdfPkcs7Gen.setContentEstimated(contentEstimated);
				
				pdfPkcs7Gen.setSigner(signerCert, encPrivateKey, signerCertPassword);

				// 페이지 왼쪽 아래 코너 좌표 : (0,0)
				int x = 40;
				int y = 26;
				Rectangle imgRect = new Rectangle(x, y, 550, y+43);

				
				FileInputStream fisImg = new FileInputStream(root_path + "/data/img/bg.png"); //이미지 숨김
				byte[] imgBytes = IOUtils.toByteArray(fisImg);
				Image img = PngImage.getImage(imgBytes);
			
				pdfPkcs7Gen.setVisibleSignature(img, 1, imgRect);
				
				// layer1 : adobe 검증성공 이미지 크기/사이즈 설정.
				TransformMatrix layer1TransMatrix = new TransformMatrix();
				layer1TransMatrix.setXTrans(20);
				layer1TransMatrix.setYTrans(20);
				layer1TransMatrix.setXScale((float) 0.5);
				layer1TransMatrix.setYScale((float) 0.5);
				pdfPkcs7Gen.setLayer1TransMatrix(layer1TransMatrix);

				// layer3 : adobe 검증실패 이미지 크기/사이즈 설정.
				TransformMatrix layer3TransMatrix = new TransformMatrix();
				layer3TransMatrix.setXTrans(20);
				layer3TransMatrix.setYTrans(20);
				layer3TransMatrix.setXScale((float) 0.5);
				layer3TransMatrix.setYScale((float) 0.5);
				pdfPkcs7Gen.setLayer3TransMatrix(layer3TransMatrix);
				
				// 모두 0 으로 넣으면 보이지 않게 된다.  (체크 박스 안보이도록 설정)
				pdfPkcs7Gen = PdfUtils.setValidityMark(pdfPkcs7Gen, 0, 0, 0.0f, 0.0f);   
			
				if (true) {
					Rectangle textRect = new Rectangle(20, 20, 580, 65);
					SimpleDateFormat sd = new SimpleDateFormat("날짜 : yyyy.MM.dd HH:mm:ss z");
					String text = sd.format(new Date());
					
					text = "본 계약서는 전자서명법 및 전자문서법에 따라 전자서명으로 체결된 전자계약서 입니다.";
			
					BaseFont objBaseFont = BaseFont.createFont(root_path + "/data/font/gulim.ttc,0", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
					Font font = new Font(objBaseFont, 10);
			
					pdfPkcs7Gen.setVisibleText(text, font, textRect);
				}

				//unsigned attribute
			    ASN1EncodableVector unauthAttributes = new ASN1EncodableVector();
			    unauthAttributes.add(new DERSequence(getUnsignedAttr()));
				pdfPkcs7Gen.setUnsignedAttrs(unauthAttributes);
			
				//make
				FileOutputStream fout = new FileOutputStream(SIGNED);
				try {
					pdfPkcs7Gen.make(fout, sigName, HASH_ALGORITHM);
				}catch(IllegalArgumentException e) {
					e.printStackTrace();
					dataMap.put("result","error");
					dataMap.put("message","DigitalSignedException");
					throw new Exception("DigitalSignedException");
				}

				reader.close();
				fin.close();
	
				File fileSigned = new File(SIGNED);
				
				if(fileVO!=null) {
					fileVO.setFileSn(SecurityUtil.getUuid());
					fileVO.setGubun("02");
					fileVO.setPfile(FilenameUtils.getBaseName(fileSigned.getName()).concat(".").concat(FilenameUtils.getExtension(fileSigned.getName())));
					fileVO.setLfile(FilenameUtils.getBaseName(fileVO.getLfile()).concat("_signed.").concat(FilenameUtils.getExtension(fileSigned.getName())));
					
					fileVO.setFileSize(fileSigned.length());
					fileDAO.fileIns(fileVO);
				}

				/**
				 * Sign 상태 값으로 변경
				 */
				_projectContractVO.setContractState("S");
				if(StringUtils.defaultString(projectContractSel.getRevenueStamp()).equals("N")) {
					_projectContractVO.setContractState("F");
				}

				_projectContractVO.setIsSignProcess("Y");

				if(projectDAO.projectContractStateUpd(_projectContractVO) > 0) {
					MailVO mailData = mailService.mailDataSel(MailVO.builder().projectNo(Integer.parseInt(_projectContractVO.getProjectNo())).contractNo(_projectContractVO.getContractNo()).build());

					HashMap<String, String> fileInfo =
							mailService.makeContractSignedForm(MailVO.builder()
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
											.companyEmail(mailData.getCompanyEmail())
											.staffName(mailData.getStaffName())
											.staffEmail(mailData.getStaffEmail())
											.build());

					if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
						String group = UUID.randomUUID().toString();
						mailQueueService.mailQueueIns(MailQueueVO.builder()
										.group(group)
										.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getContractName() +
												("Y".equals(mailData.getRevenueStamp()) ? " 전자계약 서명 완료 안내" : " 전자계약 완료 안내"))
										.senderId(mailData.getCreateUno())
										.senderEmail(mailData.getCreateEmail())
										.receiverId(mailData.getUserKey())
										.receiverType("TO")
										.opt1("CONT-02-00")
										.opt2(String.valueOf(mailData.getProjectNo()))
										.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
										.opt4(String.valueOf(mailData.getContractNo()))
										.refDirPath(fileInfo.get("dirPath"))
										.refFileName(fileInfo.get("fileName"))
										.build());

						mailQueueService.mailQueueIns(MailQueueVO.builder()
										.group(group)
										.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getContractName() +
												("Y".equals(mailData.getRevenueStamp()) ? " 전자계약 서명 완료 안내" : " 전자계약 완료 안내"))
										.senderId(mailData.getCreateUno())
										.senderEmail(mailData.getCreateEmail())
										.receiverId(mailData.getCreateUno())
										.receiverEmail(mailData.getCreateEmail())
										.receiverType("BCC")
										.opt1("CONT-02-00")
										.opt2(String.valueOf(mailData.getProjectNo()))
										.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
										.opt4(String.valueOf(mailData.getContractNo()))
										.refDirPath(fileInfo.get("dirPath"))
										.refFileName(fileInfo.get("fileName"))
										.build());
					}
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		
		}		
		
		return dataMap;
	}

	/**
	 * 전자계약서 서명 오류파일생성 비즈니스
	 *
	 * @param code			: 오류코드
	 * @param msg			: 오류 메시지
	 * @param userId		: 사용자 ID
	 * @param projectNo		: 프로젝트 번호
	 * @param contractNo	: 전자계약 번호
	 */
	@Override
	public void projectContractDigitalError(String code, String msg, String userId, String projectNo, String contractNo) {
		String ERR_ENV_PATH = pl.getProperty("cert.err.path");
		SimpleDateFormat sdf = new SimpleDateFormat();
		Calendar c1 = Calendar.getInstance();

		File errDir = new File(ERR_ENV_PATH);
		if(!errDir.exists()) {
			// 디렉토리 없으면 생성
			try {
				errDir.mkdir();
			} catch (Exception e) {
				log.error("오류 디렉토리 생성 오류");
				e.printStackTrace();
			}
		}

		sdf.applyPattern("yyyy-MM-dd");
		String fileName = sdf.format(c1.getTime());
		File errFile = new File(errDir, fileName + ".log");
		if(!errFile.exists()) {
			// 파일 없으면 생성
			try {
				errFile.createNewFile();
			} catch (Exception e) {
				log.error("오류 파일 생성 오류");
				e.printStackTrace();
			}
		}

		try {
			FileOutputStream fos = new FileOutputStream(errFile, true);
			sdf.applyPattern("yyyy-MM-dd HH:mm:ss");
			String strToday = sdf.format(c1.getTime());

			fos.write(("[ " + strToday + " ]" + " : " + userId + " : " + code + " : " + msg + " : PRJTNO > " + projectNo + ", CTRTNO > " + contractNo + "\n").getBytes());
			fos.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int projectContractStateUpd(ProjectContractVO _projectContractVO){
		if("Y".equals(_projectContractVO.getRevenueStamp()) && "F".equals(_projectContractVO.getContractState())) {
			MailVO mailData = mailService.mailDataSel(MailVO.builder()
							.projectNo(Integer.parseInt(_projectContractVO.getProjectNo()))
							.contractNo(_projectContractVO.getContractNo()).build());

			HashMap<String, String> fileInfo =
					mailService.makeRevenueStampDoneNotifyForm(MailVO.builder()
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
									.companyEmail(mailData.getCompanyEmail())
									.build());

			if(fileInfo.containsKey("dirPath") && fileInfo.containsKey("fileName")) {
				String group = UUID.randomUUID().toString();
				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자수입인지 구매 완료 안내")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getUserKey())
								.receiverType("TO")
								.opt1("CONT-03-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
								.opt4(String.valueOf(mailData.getContractNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());

				mailQueueService.mailQueueIns(MailQueueVO.builder()
								.group(group)
								.subject("[ HTE ] " + mailData.getProjectName() + " 중 " + mailData.getBidName() + " 전자수입인지 구매 완료 안내")
								.senderId(mailData.getCreateUno())
								.senderEmail(mailData.getCreateEmail())
								.receiverId(mailData.getCreateUno())
								.receiverEmail(mailData.getCreateEmail())
								.receiverType("BCC")
								.opt1("CONT-03-00")
								.opt2(String.valueOf(mailData.getProjectNo()))
								.opt3(Optional.ofNullable(mailData.getBidNo()).map(String::valueOf).orElse(null))
								.opt4(String.valueOf(mailData.getContractNo()))
								.refDirPath(fileInfo.get("dirPath"))
								.refFileName(fileInfo.get("fileName"))
								.build());
			}

		}
		return projectDAO.projectContractStateUpd(_projectContractVO);
	}
	
	private void serialize(Object obj, String serFileName) throws Exception {
        //kryo serialization
        Kryo kryo = new Kryo();
        kryo.setInstantiatorStrategy(new DefaultInstantiatorStrategy(new StdInstantiatorStrategy()));
 
        //용량이 커서 파일저장 후 파일명을 jsp에 toss 해주는 방법을 추천.
        FileOutputStream foutKryo = new FileOutputStream(new File(serFileName));
        Output output = new Output(foutKryo);
        kryo.writeObject(output, obj);
        output.close();
        foutKryo.close();
	}

    private Object deSerialize(String fileName, Class clazz) throws Exception {
        Kryo kryo = new Kryo();
        kryo.setInstantiatorStrategy(new DefaultInstantiatorStrategy(new StdInstantiatorStrategy()));
        FileInputStream fis = new FileInputStream(new File(fileName));
        Input input = new Input(fis);
        Object obj = kryo.readObject(input, clazz);
        input.close();
        fis.close();
        return obj;
    }

	private ASN1EncodableVector getUnsignedAttr() throws IOException {
		String UNSIGNED_ATTR_OID =  "1.2.410.200012.1.3.1.1";   //시큐센 생체 정보
		DEROctetString o = new DEROctetString("bio info".getBytes());
        ASN1EncodableVector v = new ASN1EncodableVector();
        v.add(new ASN1ObjectIdentifier(UNSIGNED_ATTR_OID));
        v.add(new DERSet(o.toASN1Primitive()));
        return v;
	}

}
