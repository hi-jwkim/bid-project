package dexcore.cmmn.service.impl;

import com.google.gson.Gson;
import dexcore.cmmn.dao.MailDAO;
import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.service.MailService;
import dexcore.cmmn.vo.MailVO;
import dexcore.common.config.properties.FileProp;
import dexcore.common.util.FileUtil;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.service.UserService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service("mailService")
@Slf4j
public class MailServiceImpl extends EgovAbstractServiceImpl implements MailService {

    @Autowired MailDAO mailDAO;
    @Autowired FileProp fileProp;
    @Autowired MailQueueService mailQueueService;
    @Autowired UserService userService;
    @Autowired UserAuthService userAuthService;
    @Autowired UserCompanyService userCompanyService;
    @Autowired MailService mailService;

    @Override
    public List<MailVO> mailDataLst(MailVO mailVO) {
        return mailDAO.mailDataLst(mailVO);
    }
    @Override
    public MailVO mailDataSel(MailVO mailVO) {
        return mailDAO.mailDataSel(mailVO);
    }

    /**
     * 견적 / 재견적 / 최종견적 제출 요청 양식 생성
     * [ BID-01-00, BID-04-00, BID-05-00, BID-02-03, BID-04-03, BID-05-03 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeSubmitReqForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String mailFormType = mailVO.getMailFormType();
            String dirPath = makeDirPath();

            String bidType = getBidTypeString(mailFormType);
            String suffix = "";
            if(mailFormType.contains("-03")) {
                suffix = "(재발송)";
            }

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 상기 건과 관련하여 입찰 참여 요청 드립니다.");
            bodyDetail.add("2. 제출기한 내에 " + bidType + "서를 작성 바랍니다.");
            bodyDetail.add("3. 자세한 내용은 전자입찰시스템 내(진행중인 입찰)에서 확인 바랍니다.");
            bodyDetail.add("4. 입찰 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, bidType + "서 제출기한", mailVO.getBidBegin() + " ~ " + mailVO.getBidEnd());
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCompanyEmail())
                    .replaceAll("\\{:bodyTitle\\}", bidType + "서 제출 요청" + suffix)
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 모든 업체가 견적 / 재견적 / 최종견적을 제출하여 견적 종료가 가능함을 알리는 양식 생성
     * [ BID-02-01, BID-04-01, BID-05-01 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeSubmitCompleteNotifyForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String mailFormType = mailVO.getMailFormType();
            String dirPath = makeDirPath();

            String bidType = getBidTypeString(mailFormType);

            // 메일 내용 build
            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. " + bidType + "서 제출이 완료되었습니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(진행중인 입찰)에서 확인 바랍니다.");
            bodyDetail.add("3. 전자입찰시스템 관련 추가 문의는 관리자에게 연락 바랍니다.");

            // 참여업체 리스트
            List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(mailVO.getProjectNo()).bidNo(mailVO.getBidNo()).build());

            List<String> companyList = new ArrayList<>();
            mailDataLst.forEach(bidCno -> {
                StringBuilder companyNameBuilder = new StringBuilder();
                // 견적단계일 경우에만 견적포기 보여주고, 재견적, 최종견적단계에서는 견적제외를 보여줄 필요 없음.
                if(Optional.ofNullable(bidCno.getCnoState()).isEmpty()) {
                    companyNameBuilder.append(bidCno.getCompanyKor());
                } else if("O".equals(bidCno.getCnoState()) && (mailFormType.contains("-01-") || mailFormType.contains("-02-"))) {
                    companyNameBuilder.append("<b>[<span style='color: red'>견적포기</span>] </b>");
                    companyNameBuilder.append("<del style='color: black'>");
                    companyNameBuilder.append(bidCno.getCompanyKor());
                    companyNameBuilder.append("</del>");
                }

                companyList.add(companyNameBuilder.toString());
            });

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, bidType + "서 제출기한", mailVO.getBidBegin() + " ~ " + mailVO.getBidEnd());
            this.appendTableRow(bodyContentBuilder, bidType + " 참여업체", companyList);
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "전자입찰시스템 자동발송")
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCreateName())
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:bodyTitle\\}", bidType + "서 제출 완료 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797;\"><span style=\"font-size: 9pt;\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt;\">문의사항은</span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt;text-decoration-color: #979797;\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt;\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:senderEmail\\}", "")
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail())
                    .replaceAll("class=\"::senderMailBlock\"", "style='display:none !important;'");

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 견적 / 재견적 / 최종견적 미제출 업체가 있을 경우 미제출업체 안내 양식 생성
     * [ BID-02-02, BID-04-02, BID-05-02 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeNotSubmitCompanyNotifyForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        if(Optional.ofNullable(mailVO.getCreateName()).isEmpty()) {
            UserAuthVO authSearchParam = new UserAuthVO();
            authSearchParam.setUno(Integer.parseInt(mailVO.getCreateUno()));
            var auth = userAuthService.userAuthUnoSel(authSearchParam);
            mailVO.setCreateName(auth.getUserName());
        }

        String mailFormType = mailVO.getMailFormType();
        if(mailFormType.startsWith("BID-") && mailFormType.endsWith("-02")) {
            try {
                final String commonMailForm =
                        FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
                String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                String dirPath = makeDirPath();

                String bidType = getBidTypeString(mailFormType);

                // 메일 내용 build
                StringBuilder refUrlBuilder = new StringBuilder();
                refUrlBuilder
                        .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                        .append(mailVO.getProjectNo())
                        .append("&bidNo=")
                        .append(mailVO.getBidNo())
                        .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

                List<String> bodyDetail = new ArrayList<>();
                bodyDetail.add("1. " + bidType + "서 미제출업체가 있습니다. 확인 후 안내 바랍니다.");
                bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(진행중인 입찰)에서 확인 바랍니다.");

                // 참여업체 리스트
                List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(mailVO.getProjectNo()).bidNo(mailVO.getBidNo()).build());

                List<String> companyList = new ArrayList<>();

                mailDataLst.forEach(bidCno -> {

                    StringBuilder companyNameBuilder = new StringBuilder();
                    if("O".equals(bidCno.getCnoState())) {
                        // 견적 포기업체
                        companyNameBuilder.append("<b>[<span style='color: red'>" + ("FE".equals(bidCno.getBidState()) ? "견적제외" : "견적포기") +"</span>] </b>");
                        companyNameBuilder.append("<del>");
                        companyNameBuilder.append(bidCno.getCompanyKor());
                        companyNameBuilder.append("</del>");
                    } else {
                        if("FE".equals(bidCno.getBidState())) {
                            // 최종견적일 경우
                            if(bidCno.getEstimateOrder() ==bidCno.getCompEstimateOrder()) {
                                companyNameBuilder.append("<b>[<span style='color: green'>제출</span>] </b>");
                                companyNameBuilder.append(bidCno.getCompanyKor());
                            } else {
                                companyNameBuilder.append("<b>[<span style='color: red'>미제출</span>] </b>");
                                companyNameBuilder.append(bidCno.getCompanyKor());
                            }
                        } else {
                            // 최종견적이 아닐 경우
                            if(Optional.ofNullable(bidCno.getBidMoney()).isEmpty()) {
                                // 견적 미제출 업체
                                companyNameBuilder.append("<b>[<span style='color: red'>미제출</span>] </b>");
                                companyNameBuilder.append(bidCno.getCompanyKor());
                            } else {
                                // 견적 기제출 업체
                                companyNameBuilder.append("<b>[<span style='color: green'>제출</span>] </b>");
                                companyNameBuilder.append(bidCno.getCompanyKor());
                            }
                        }
                    }

                    companyList.add(companyNameBuilder.toString());

                });

                StringBuilder bodyContentBuilder = new StringBuilder();
                this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
                this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
                this.appendTableRow(bodyContentBuilder, bidType + "서 제출기한", mailVO.getBidBegin() + " ~ " + mailVO.getBidEnd());
                this.appendTableRow(bodyContentBuilder, bidType +" 참여업체", companyList);
                this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
                this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

                String content = commonMailForm
                        .replaceAll("\\{:senderName\\}", "전자입찰시스템 자동발송")
                        .replaceAll("\\{:sendTime\\}", sendTime)
                        .replaceAll("\\{:receiverName\\}", mailVO.getCreateName())
                        .replaceAll("\\{:receiverEmail\\}", mailVO.getCreateEmail())
                        .replaceAll("\\{:bodyTitle\\}", bidType + " 미제출업체 안내")
                        .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                        .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797;\"><span style=\"font-size: 9pt;\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt;\">문의사항은</span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt;text-decoration-color: #979797;\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt;\">에게 연락 바랍니다.</span></span>")
                        .replaceAll("\\{:senderEmail\\}", "")
                        .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail())
                        .replaceAll("class=\"::senderMailBlock\"", "style='display:none !important;'");

                result.put("dirPath", dirPath);
                result.put("fileName", makeContentFile(content, dirPath));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    /**
     * 견적 / 재견적 / 최종견적 종료일에 따라 견적 종료가 될 경우 견적 종료 안내 양식 생성
     * [ BID-02-04, BID-04-04, BID-05-04 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeBidEndNotifyForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String mailFormType = mailVO.getMailFormType();
            String dirPath = makeDirPath();

//            String bidType = "";
            String bidType = getBidTypeString(mailFormType);

            // 메일 내용 build
            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. " + bidType + "이 종료되었습니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(진행중인 입찰)에서 확인 바랍니다.");
            bodyDetail.add("3. 전자입찰시스템 관련 추가 문의는 관리자에게 연락 바랍니다");

            // 참여업체 리스트
            List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(mailVO.getProjectNo()).bidNo(mailVO.getBidNo()).build());

            List<String> companyList = new ArrayList<>();
            mailDataLst.forEach(bidCno -> {
                StringBuilder companyNameBuilder = new StringBuilder();
                if(Optional.ofNullable(bidCno.getCnoState()).isEmpty()) {
                    companyNameBuilder.append(bidCno.getCompanyKor());
                } else {
                    companyNameBuilder.append("<b>[<span style='color: red'>견적포기</span>] </b>");
                    companyNameBuilder.append("<del style='color: black'>");
                    companyNameBuilder.append(bidCno.getCompanyKor());
                    companyNameBuilder.append("</del>");
                }
                companyList.add(companyNameBuilder.toString());
            });

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, bidType + "서 제출기한", mailVO.getBidBegin() + " ~ " + mailVO.getBidEnd());
            this.appendTableRow(bodyContentBuilder, bidType + " 참여업체", companyList);
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "전자입찰시스템 자동발송")
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCreateName())
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:bodyTitle\\}", bidType + " 종료 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797;\"><span style=\"font-size: 9pt;\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt;\">문의사항은</span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt;text-decoration-color: #979797;\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt;\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:senderEmail\\}", "")
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail())
                    .replaceAll("class=\"::senderMailBlock\"", "style='display:none !important;'");

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * TBE 시작 안내 양식 생성
     * [ BID-03-00 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeTbeStartForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 상기 입찰에 대한 TBE 평가를 요청합니다.");
            bodyDetail.add("2. TBE 평가서는 업체별 PDF 파일로 첨부 바랍니다.");
            bodyDetail.add("3. TBE 평가에서 부적합을 받은 업체는 견적제외 처리됩니다.");
            bodyDetail.add("4. 입찰 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(mailVO.getProjectNo()).bidNo(mailVO.getBidNo()).build());

            // 평가 대상 업체 리스트
            List<String> companyList = new ArrayList<>();
            mailDataLst.forEach(bidCno -> {
                if(Optional.ofNullable(bidCno.getCnoState()).isEmpty()) {
                    companyList.add(bidCno.getCompanyKor());
                }
            });

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, "평가 대상 업체", companyList);
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getLeName())
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getLeEmail())
                    .replaceAll("\\{:bodyTitle\\}", "TBE 평가 요청")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * TBE 종료 안내 양식 생성
     * [ BID-03-01 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeTbeEndForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. TBE 평가가 완료 되었습니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(진행중인 입찰)에서 확인 바랍니다.");
            bodyDetail.add("3. TBE 관련 문의는 기술담당자에게 연락 바랍니다.");

            List<MailVO> mailDataLst = mailService.mailDataLst(MailVO.builder().projectNo(mailVO.getProjectNo()).bidNo(mailVO.getBidNo()).build());

            // 평가 대상 업체 리스트
            List<String> companyList = new ArrayList<>();

            mailDataLst.forEach(bidCno -> {
                StringBuilder companyNameBuilder = new StringBuilder();
                if(!"O".equals(bidCno.getCnoState())) {
                    if("Y".equals(bidCno.getInappropriateYn())) {
                        companyNameBuilder.append("<b>[<span style='color: red'>부적합</span>] </b>");
                        companyNameBuilder.append(bidCno.getCompanyKor());
                    } else {
                        companyNameBuilder.append(bidCno.getCompanyKor());
                    }
                }
                companyList.add(companyNameBuilder.toString());
            });

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, "평가 대상 업체", companyList);
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", mailVO.getLeName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCreateName())
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:bodyTitle\\}", "TBE 평가서 제출 완료 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797;\"><span style=\"font-size: 9pt;\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt;\">문의사항은</span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797;\">[기술담당자]</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt;text-decoration-color: #979797;\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt;\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:senderEmail\\}", mailVO.getLeEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 낙찰자 안내 양식 생성
     * [ BID-06-00 ]
     *
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeWinnerForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 낙찰을 진심으로 축하 드립니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(종료된 입찰) 에서 확인 바랍니다.");
            bodyDetail.add("3. 입찰 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, "낙찰금액", NumberFormat.getInstance().format(mailVO.getBidMoney()));
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCompanyEmail())
                    .replaceAll("\\{:bodyTitle\\}", "낙찰 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 미선정 업체 안내 양식 생성
     * [ BID-06-01 ]
     * @param   mailVO
     *
     * @return  생성된 파일의 디렉토리 경로 및 파일명
     */
    @Override
    public HashMap<String, String> makeNotWinnerForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&bidNo=")
                    .append(mailVO.getBidNo())
                    .append("&mnId=cb9476de-8f5a-4714-8210-7b40f803ef52&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 상기 건과 관련하여 최종입찰에 선정되지 않았습니다.");
            bodyDetail.add("2. 당사 입찰에 성실히 참여해 주심에 깊은 감사 드립니다.");
            bodyDetail.add("3. 차후 더 좋은 기회에 함께 할 수 있기를 바랍니다.");
            bodyDetail.add("4. 입찰 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
            this.appendTableRow(bodyContentBuilder, "최종견적금액", NumberFormat.getInstance().format(mailVO.getBidMoney()));
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자입찰 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCompanyEmail())
                    .replaceAll("\\{:bodyTitle\\}", "미선정 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 전자계약 생성 안내 양식 생성
     * [ CONT-01-00 ]
     *
     * @param   mailVO
     *
     * @return  dirPath  // 생성된 파일의 경로
     * @return  fileName // 생성된 파일명
     */
    @Override
    public HashMap<String, String> makeContractCreatedForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&contractNo=")
                    .append(mailVO.getContractNo())
                    .append("&mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 전자계약서 서명을 요청 드립니다.");
            bodyDetail.add("2. 전자계약서 서명은 범용기업인증서를 사용 바랍니다.");
            bodyDetail.add("3. 자세한 내용은 전자입찰시스템 내(진행중인 계약) 에서 확인 바랍니다.");
            bodyDetail.add("4. 입찰 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            if(Optional.ofNullable(mailVO.getBidNo()).isPresent()) {
                if(!mailVO.getBidName().equals(mailVO.getContractName())) {
                    this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
                }
            }
            this.appendTableRow(bodyContentBuilder, "계약제목", mailVO.getContractName());
            this.appendTableRow(bodyContentBuilder, "계약금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(mailVO.getBidMoney()));
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자계약 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " " + mailVO.getStaffName() +" 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getStaffEmail())
                    .replaceAll("\\{:bodyTitle\\}", "전자계약서 서명 요청")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 전자계약 서명 완료 안내 양식 생성
     * [ CONT-02-00 ]
     *
     * @param   mailVO
     *
     * @return  dirPath  // 생성된 파일의 경로
     * @return  fileName // 생성된 파일명
     */
    @Override
    public HashMap<String, String> makeContractSignedForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&contractNo=")
                    .append(mailVO.getContractNo())
                    .append("&mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 전자계약이 완료 되었습니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내("+ ("Y".equals(mailVO.getRevenueStamp()) ? "진행중인 계약" : "종료된 계약") +")에서 확인 바랍니다.");
            bodyDetail.add("3. 전자계약 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            if(Optional.ofNullable(mailVO.getBidNo()).isPresent()) {
                if(!mailVO.getBidName().equals(mailVO.getContractName())) {
                    this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
                }
            }
            this.appendTableRow(bodyContentBuilder, "계약제목", mailVO.getContractName());
            this.appendTableRow(bodyContentBuilder, "계약금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(mailVO.getBidMoney()));
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자계약 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " " + mailVO.getStaffName()  +" 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getStaffEmail())
                    .replaceAll("\\{:bodyTitle\\}", "전자계약 완료")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 전자수입인지 미구매 알림 양식 생성
     * [ CONT-02-01 ]
     *
     * @param   mailVO
     *
     * @return  dirPath  // 생성된 파일의 경로
     * @return  fileName // 생성된 파일명
     */
    @Override
    public HashMap<String, String> makeRevenueStampYetAlertForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&contractNo=")
                    .append(mailVO.getContractNo())
                    .append("&mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 전자수입인지 구매 요청 드립니다.");
            bodyDetail.add("2. 전자수입인지 구매는 범용기업인증서를 사용 바랍니다.");
            bodyDetail.add("3. 수수료는 귀사에서 부담 바랍니다.");
            bodyDetail.add("4. 수입인지 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            if(Optional.ofNullable(mailVO.getBidNo()).isPresent()) {
                if(!mailVO.getBidName().equals(mailVO.getContractName())) {
                    this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
                }
            }
            this.appendTableRow(bodyContentBuilder, "계약제목", mailVO.getContractName());
            this.appendTableRow(bodyContentBuilder, "계약금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(mailVO.getBidMoney()) + " <small>(VAT 별도)</small>");
            this.appendTableRow(bodyContentBuilder, "기재금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(Math.round(mailVO.getBidMoney() * 1.1))  + " <small>(VAT 포함)</small>");

            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자계약 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " " + mailVO.getStaffName()  +" 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getStaffEmail())
                    .replaceAll("\\{:bodyTitle\\}", "전자수입인지 구매 요청")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 전자수입인지 구매완료 알림 양식 생성
     * [ CONT-03-00 ]
     *
     * @param   mailVO
     *
     * @return  dirPath  // 생성된 파일의 경로
     * @return  fileName // 생성된 파일명
     */
    @Override
    public HashMap<String, String> makeRevenueStampDoneNotifyForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            StringBuilder refUrlBuilder = new StringBuilder();
            refUrlBuilder
                    .append("https://bid.htenc.co.kr/project/bidding/sel.do?projectNo=")
                    .append(mailVO.getProjectNo())
                    .append("&contractNo=")
                    .append(mailVO.getContractNo())
                    .append("&mnId=bbda97d2-4fe1-4413-9180-8e94c3cbe8c5&mail=1");

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 전자수입인지 구매가 완료되었습니다.");
            bodyDetail.add("2. 자세한 내용은 전자입찰시스템 내(종료된 계약)에서 확인 바랍니다.");
            bodyDetail.add("3. 입찰/계약 및 수입인지 관련 추가 문의는 구매담당자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "프로젝트", mailVO.getProjectName());
            if(Optional.ofNullable(mailVO.getBidNo()).isPresent()) {
                if(!mailVO.getBidName().equals(mailVO.getContractName())) {
                    this.appendTableRow(bodyContentBuilder, "입찰명", mailVO.getBidName());
                }
            }
            this.appendTableRow(bodyContentBuilder, "계약제목", mailVO.getContractName());
            this.appendTableRow(bodyContentBuilder, "계약금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(mailVO.getBidMoney()) + " <small>(VAT 별도)</small>");
            this.appendTableRow(bodyContentBuilder, "기재금액",  mailVO.getBidMoneyUnit() + " " + NumberFormat.getInstance().format(Math.round(mailVO.getBidMoney() * 1.1))  + " <small>(VAT 포함)</small>");

            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "전자계약 바로가기", refUrlBuilder.toString());
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "구매담당자 " + mailVO.getCreateName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " " + mailVO.getStaffName()  +" 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getStaffEmail())
                    .replaceAll("\\{:bodyTitle\\}", "전자수입인지 구매 완료")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", mailVO.getCreateEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 협력업체 반려 안내 양식 생성
     * [ INFO-01-00 ]
     *
     * @param   mailVO
     *
     * @return  dirPath  // 생성된 파일의 경로
     * @return  fileName // 생성된 파일명
     */
    @Override
    public HashMap<String, String> makeCompanyDenyNotifyForm(MailVO mailVO) {
        HashMap<String, String> result = new HashMap<>();

        try {
            final String commonMailForm =
                    FileUtil.readFileString(new File(fileProp.getMailDocumentRoot(), "common_form.htm") );
            String sendTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String dirPath = makeDirPath();

            UserAuthVO sender = this.getAuthInfo(Integer.parseInt(mailVO.getCreateUno()));

            List<String> bodyDetail = new ArrayList<>();
            bodyDetail.add("1. 상기 내용을 참고하여 업체 정보 수정 요청 드립니다.");
            bodyDetail.add("2. 수정 완료 후 다시 승인 요청 바랍니다.");
            bodyDetail.add("3. 전자입찰시스템 관련 추가 문의는 관리자에게 연락 바랍니다.");

            StringBuilder bodyContentBuilder = new StringBuilder();
            this.appendTableRow(bodyContentBuilder, "업체명", mailVO.getCompanyKor());
            this.appendTableRow(bodyContentBuilder, "보완요청 내용", mailVO.getDenyRsn());
            this.appendTableRow(bodyContentBuilder, "전자입찰시스템 경로", "마이페이지 바로가기", "https://bid.htenc.co.kr/mypage/company/info.do?mnId=09ceda90-41ca-42aa-b656-32110ae08cf6&mail=1");
            this.appendTableRow(bodyContentBuilder, "내용", bodyDetail);

            String content = commonMailForm
                    .replaceAll("\\{:senderName\\}", "담당자 " + sender.getUserName())
                    .replaceAll("\\{:sendTime\\}", sendTime)
                    .replaceAll("\\{:receiverName\\}", mailVO.getCompanyKor() + " 영업담당자님")
                    .replaceAll("\\{:receiverEmail\\}", mailVO.getCompanyEmail())
                    .replaceAll("\\{:bodyTitle\\}", "업체 정보 보완 요청 안내")
                    .replaceAll("\\{:bodyContent\\}", bodyContentBuilder.toString())
                    .replaceAll("\\{:footerContent\\}", "<span style=\"font-size: 0; font-family: '맑은 고딕'; color: #979797; text-decoration-color: #979797\"><span style=\"font-size: 9pt\">본 메일은 자동으로 발송되는 발신전용입니다. </span><br /><span style=\"font-size: 9pt\">문의사항은<a href=\"tel:{:createTel}\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\"> {:createTel} </span></a></span><a href=\"mailto:{:senderEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">(구매담당자)</span></a><span style=\"font-size: 9pt\"> 또는 </span><a href=\"mailto:{:siteAdminEmail}\" target=\"_blank\"><span style=\"color: #979797; font-size: 9pt; text-decoration-color: #979797\">[전자입찰시스템 관리자]</span></a><span style=\"font-size: 9pt\">에게 연락 바랍니다.</span></span>")
                    .replaceAll("\\{:createTel\\}", mailVO.getCreateTel())
                    .replaceAll("\\{:senderEmail\\}", sender.getEmail())
                    .replaceAll("\\{:siteAdminEmail\\}", mailVO.getSiteAdminEmail());

            result.put("dirPath", dirPath);
            result.put("fileName", makeContentFile(content, dirPath));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * bodyContentBuilder 요소에 tr태그 추가 ( 공통 항목 )
     */
    private void appendTableRow(StringBuilder bodyContentBuilder, String key, String value) {

        bodyContentBuilder
                .append("<tr style=\"height: 35pt\"><td width=\"200\" style=\"width: 150pt;border: solid windowtext 1pt;border-top: none;background: #e7e6e6;padding: 0cm 5.4pt 0cm 5.4pt;height: 35pt;\"><p class=\"MsoNormal\" style=\"text-align: justify; text-justify: inter-ideograph\"><b><span style=\"font-family: '맑은 고딕'; color: black\">")
                .append(key)
                .append("</span></b></p></td><td width=\"917\" style=\"width: 687.5pt;border-top: none;border-left: none;border-bottom: solid windowtext 1pt;border-right: solid windowtext 1pt;padding: 0cm 5.4pt 0cm 5.4pt;height: 35pt;\"><p class=\"MsoNormal\" style=\"margin-left: 12pt; mso-para-margin-left: 1gd; text-align: justify; text-justify: inter-ideograph\"><span style=\"font-size: 11pt; font-family: '맑은 고딕'\">")
                .append(value)
                .append("</span></p></td></tr>");
    }

    /**
     * bodyContentBuilder 요소에 tr태그 추가 ( 전자입찰 경로 항목 )
     */
    private void appendTableRow(StringBuilder bodyContentBuilder, String urlTitle, String urlName, String refUrl) {

        bodyContentBuilder
                .append("<tr style=\"height: 35pt\"><td width=\"200\" style=\"width: 150pt;border: solid windowtext 1pt;border-top: none;background: #e7e6e6;padding: 0cm 5.4pt 0cm 5.4pt;height: 35pt;\"><p class=\"MsoNormal\" style=\"text-align: justify; text-justify: inter-ideograph\"><b><span style=\"font-family: '맑은 고딕'; color: black\">")
                .append(urlTitle)
                .append("</span></b></p></td><td width=\"917\" style=\"width: 687.5pt;border-top: none;border-left: none;border-bottom: solid windowtext 1pt;border-right: solid windowtext 1pt;padding: 0cm 5.4pt 0cm 5.4pt;height: 35pt;\"><p class=\"MsoNormal\" style=\"margin-left: 12pt; mso-para-margin-left: 1gd; text-align: justify; text-justify: inter-ideograph\"><span style=\"font-size: 11pt; font-family: '맑은 고딕'\">☞<span style=\"color: black; background: yellow; mso-highlight: yellow\"><a href=\"")
                .append(refUrl)
                .append("\"><span style=\"color: black\">")
                .append(urlName)
                .append("</span></a></span></span></p></td></tr>");
    }

    /**
     * bodyContentBuilder 요소에 tr태그 추가 ( 내용 항목 )
     */
    private void appendTableRow(StringBuilder bodyContentBuilder, String key, List<String> dataList) {
        bodyContentBuilder
                .append("<tr style=\"height: 100pt\"><td width=\"200\" style=\"width: 150pt;border: solid windowtext 1pt;border-top: none;background: #e7e6e6;padding: 0cm 5.4pt 0cm 5.4pt;height: 100pt;\"><p class=\"MsoNormal\" style=\"text-align: justify; text-justify: inter-ideograph\"><b><span style=\"font-family: '맑은 고딕'; color: black\">")
                .append(key)
                .append("</span></b></p></td><td width=\"917\" style=\"width: 687.5pt;border-top: none;border-left: none;border-bottom: solid windowtext 1pt;border-right: solid windowtext 1pt;padding: 0cm 5.4pt 0cm 5.4pt;height: 100pt;\">");

        dataList.forEach(data -> {
            bodyContentBuilder
                    .append("<p class=\"MsoNormal\" style=\"margin: 5px 12pt; mso-para-margin-left: 1gd; text-align: justify; text-justify: inter-ideograph\">")
                    .append("<span style=\"font-size: 11pt; font-family: '맑은 고딕'\">")
                    .append(data)
                    .append("</span>")
                    .append("</p>");
        });

        bodyContentBuilder
                .append("</td>")
                .append("</tr>");
    }

    /**
     * /queue/yyyy/MM/dd/ 상대경로 디렉토리 생성
     *
     * @return 생성된 디렉토리 경로
     */
    private String makeDirPath() {
        LocalDate now = LocalDate.now();
        StringBuilder dirPathBuilder = new StringBuilder();

        String dirPath = dirPathBuilder
                .append(fileProp.getMailDocumentRoot())
                .append("/")
                .append("queue")
                .append("/")
                .append(now.getYear())
                .append("/")
                .append(StringUtils.leftPad(String.valueOf(now.getMonthValue()), 2, "0") )
                .append("/")
                .append(StringUtils.leftPad(String.valueOf(now.getDayOfMonth()), 2, "0"))
                .toString();

        return makeDirectory(dirPath) ? dirPath : "";
    }

    /**
     * 입력된 path 디렉토리 생성
     *
     * @param   dirPath // 디렉토리 경로
     */
    private boolean makeDirectory(String dirPath) {
        try {
            File dir = new File(dirPath);
            if(!dir.exists()) {
                dir.mkdirs();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 입력된 데이터로 메일 content 생성
     *
     * @param   content // 텍스트
     * @param   dirPath // 기준 디렉토리 경로
     *
     * @return  생성된 파일명(*.htm)
     */
    private String makeContentFile(String content, String dirPath) {
        String fileName = UUID.randomUUID() + ".htm";

        try(FileWriter fw = new FileWriter(dirPath + "/" + fileName)) {
            fw.write(content);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    /**
     * 임직원 정보 조회 ( uno )
     *
     * @param uno           // 임직원 uno
     */
    private UserAuthVO getAuthInfo(Integer uno) {
        UserAuthVO authSearchParam = new UserAuthVO();
        authSearchParam.setUno(uno);

        return userAuthService.userAuthUnoSel(authSearchParam);
    }

    /**
     * 협력업체 정보 조회
     *
     * @param userKey       // 협력업체 고유 키값
     */
    private UserCompanyVO getCompanyInfo(String userKey) {

        UserCompanyVO companySearchParam = new UserCompanyVO();
        companySearchParam.setUserKey(userKey);

        return userCompanyService.userCompanySel(companySearchParam);
    }

    private String getBidTypeString(String mailFormType) {

        return mailFormType.contains("-01-") ? "견적"
                : mailFormType.contains("-02-") ? "견적"
                : mailFormType.contains("-04-") ? "재견적"
                : mailFormType.contains("-05-") ? "최종견적"
                : "";
    }
}
