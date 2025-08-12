package dexcore.cmmn.dao;

import dexcore.cmmn.vo.MailVO;
import dexcore.common.dao.DefualtAbstractMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("mailDAO")
public class MailDAO extends DefualtAbstractMapper {
    public List<MailVO> mailDataLst(MailVO _vo1) {
        return selectList("MailDAO.mailDataLst", _vo1);
    }

    public MailVO mailDataSel(MailVO _vo1) {
        return selectOne("MailDAO.mailDataSel", _vo1);
    }
}
