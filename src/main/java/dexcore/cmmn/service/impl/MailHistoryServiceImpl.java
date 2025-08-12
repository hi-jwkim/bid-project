package dexcore.cmmn.service.impl;

import com.google.gson.Gson;
import dexcore.cmmn.dao.MailHistoryDAO;
import dexcore.cmmn.service.MailHistoryService;
import dexcore.cmmn.vo.MailHistoryVO;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;
import lombok.extern.slf4j.Slf4j;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Slf4j
@Service("mailHistoryService")
public class MailHistoryServiceImpl extends EgovAbstractServiceImpl implements MailHistoryService {

    @Autowired MailHistoryDAO mailHistoryDAO;

    /**
     * 메일 이력 삽입
     *
     * @param mailHistoryVO : 메일 전송 이력 VO
     */
    @Override
    @Transactional
    public void historyIns(MailHistoryVO mailHistoryVO) {
        mailHistoryDAO.historyIns(mailHistoryVO);
    }

}
