package dexcore.cmmn.service.impl;

import dexcore.cmmn.dao.MailQueueDAO;
import dexcore.cmmn.service.MailQueueService;
import dexcore.cmmn.vo.MailQueueSearchVO;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("mailQueueService")
public class MailQueueServiceImpl extends EgovAbstractServiceImpl implements MailQueueService {

    @Autowired MailQueueDAO mailQueueDAO;
    @Autowired UserAuthService userAuthService;
    @Autowired UserCompanyService userCompanyService;
    @Autowired UserCompanyManagerService userCompanyManagerService;

    @Override
    public int mailQueueIns(MailQueueVO mailQueueVO) {
        if(System.getProperty("spring.profiles.active").equals("prod")) { // 실서버에서만 queue에 insert

            try {
                String senderId = mailQueueVO.getSenderId();
                String senderEmail = mailQueueVO.getSenderEmail();
                String receiverId = mailQueueVO.getReceiverId();
                String receiverEmail = mailQueueVO.getReceiverEmail();

                // sender id가 있지만 sender email이 null일 경우
                Optional.ofNullable(senderId).ifPresent(sender -> {
                    if(Optional.ofNullable(senderEmail).isEmpty()) {
                        if(sender.matches("\\d+")) {
                            // 임직원 이메일로 발신자 세팅
                            Integer uno = Integer.parseInt(sender);
                            UserAuthVO authSearchParam = new UserAuthVO();
                            authSearchParam.setUno(uno);
                            UserAuthVO authInfo = userAuthService.userAuthUnoSel(authSearchParam);

                            mailQueueVO.setSenderEmail(authInfo.getEmail());
                        } else {
                            // 협력업체 이메일로 발신자 세팅
                            UserCompanyVO companySearchParam = new UserCompanyVO();
                            companySearchParam.setUserKey(sender);
                            UserCompanyVO companyInfo = userCompanyService.userCompanySel(companySearchParam);

                            Optional.ofNullable(companyInfo).ifPresentOrElse(company -> {
                                mailQueueVO.setSenderEmail(company.getEmail());
                            }, () -> {
                                // 협력업체 담당자 이메일로 발신자 세팅
                                UserCompanyManagerVO managerSearchParam = new UserCompanyManagerVO();
                                managerSearchParam.setCode(sender);
                                UserCompanyManagerVO managerInfo = userCompanyManagerService.userCompanyManagerSel(managerSearchParam);

                                mailQueueVO.setSenderEmail(managerInfo.getEmail());
                            });
                        }
                    }
                });

                // receiver email은 필수값, receiver email이 null일 경우
                if(Optional.ofNullable(receiverEmail).isEmpty()) {
                    if(receiverId.matches("\\d+")) {
                        // 임직원 수신자
                        Integer uno = Integer.parseInt(receiverId);
                        UserAuthVO authSearchParam = new UserAuthVO();
                        authSearchParam.setUno(uno);
                        UserAuthVO authInfo = userAuthService.userAuthUnoSel(authSearchParam);

                        mailQueueVO.setReceiverEmail(authInfo.getEmail());
                    } else {
                        // 협력업체 수신자
                        UserCompanyVO companySearchParam = new UserCompanyVO();
                        companySearchParam.setUserKey(receiverId);
                        UserCompanyVO companyInfo = userCompanyService.userCompanySel(companySearchParam);

                        Optional.ofNullable(companyInfo).ifPresentOrElse(company -> {
                            mailQueueVO.setReceiverEmail(company.getEmail());
                        }, () -> {
                            // 협력업체 담당자 수신자
                            UserCompanyManagerVO managerSearchParam = new UserCompanyManagerVO();
                            managerSearchParam.setCode(receiverId);
                            UserCompanyManagerVO managerInfo = userCompanyManagerService.userCompanyManagerSel(managerSearchParam);

                            mailQueueVO.setReceiverEmail(managerInfo.getEmail());
                        });
                    }

                }

            } catch (Exception e) {
                e.printStackTrace();
                mailQueueVO.setFailRsn(e.getMessage());
                mailQueueVO.setSendYn("F");
            }
            return mailQueueDAO.mailQueueIns(mailQueueVO);
        }
        return 0;
    }
    @Override
    public MailQueueVO mailQueueSel(MailQueueSearchVO mailQueueSearchVO) {
        return mailQueueDAO.mailQueueSel(mailQueueSearchVO);
    }
    @Override
    public List<MailQueueVO> mailQueueLst(MailQueueSearchVO mailQueueSearchVO) {
        return mailQueueDAO.mailQueueLst(mailQueueSearchVO);
    }

    /**
     * 메일 큐 업데이트
     *
     * @param   mailQueueVO
     * @return  업데이트된 idx
     */
    @Override
    public Integer mailQueueUpd(MailQueueVO mailQueueVO) {
        return mailQueueDAO.mailQueueUpd(mailQueueVO);
    }

}
