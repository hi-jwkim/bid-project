package dexcore.cmmn.dao;

import dexcore.common.dao.DefualtAbstractMapper;
import dexcore.cmmn.vo.MailHistoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("mailHistoryDAO")
@Slf4j
public class MailHistoryDAO extends DefualtAbstractMapper {

    /**
     * 히스토리 삽입
     *
     * @param   mailHistoryVO: 메일 전송 이력 VO
     * @return  int
     */
    public int historyIns(MailHistoryVO mailHistoryVO) {
        return insert("MailHistoryDAO.historyIns", mailHistoryVO);
    }

}
