package dexcore.cmmn.dao;

import dexcore.cmmn.vo.MailQueueSearchVO;
import dexcore.cmmn.vo.MailQueueVO;
import dexcore.common.dao.DefualtAbstractMapper;
import dexcore.member.service.UserAuthService;
import dexcore.member.service.UserCompanyManagerService;
import dexcore.member.service.UserCompanyService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserCompanyManagerVO;
import dexcore.member.vo.UserCompanyVO;
import dexcore.project.vo.ProjectBidVO;
import dexcore.project.vo.ProjectContractVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("mailQueueDAO")
public class MailQueueDAO extends DefualtAbstractMapper {
    public int mailQueueIns(MailQueueVO _vo1) {
        return insert("MailQueueDAO.mailQueueIns", _vo1);
    }
    public MailQueueVO mailQueueSel(MailQueueSearchVO _vo1) {
        return selectOne("MailQueueDAO.mailQueueSel", _vo1);
    }
    public List<MailQueueVO> mailQueueLst(MailQueueSearchVO _vo1) {
        return selectList("MailQueueDAO.mailQueueLst", _vo1);
    }
    public Integer mailQueueUpd(MailQueueVO _vo1) {
        update("MailQueueDAO.mailQueueUpd", _vo1);
        return _vo1.getIdx();
    }
    public List<ProjectBidVO> projectBidLst(ProjectBidVO _vo1) {
        return selectList("MailQueueDAO.projectBidLst", _vo1);
    }
    public List<ProjectContractVO> projectContractLst(ProjectContractVO _vo1) {
        return  selectList("MailQueueDAO.projectContractLst", _vo1);
    }
}
