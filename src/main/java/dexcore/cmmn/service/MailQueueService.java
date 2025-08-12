package dexcore.cmmn.service;

import dexcore.cmmn.vo.MailQueueSearchVO;
import dexcore.cmmn.vo.MailQueueVO;

import java.util.List;

public interface MailQueueService {

    int mailQueueIns(MailQueueVO mailQueueVO);

    MailQueueVO mailQueueSel(MailQueueSearchVO mailQueueSearchVO);

    List<MailQueueVO> mailQueueLst(MailQueueSearchVO mailQueueSearchVO);

    Integer mailQueueUpd(MailQueueVO mailQueueVO);
}
