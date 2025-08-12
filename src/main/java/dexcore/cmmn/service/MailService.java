package dexcore.cmmn.service;

import dexcore.cmmn.vo.MailVO;

import java.util.HashMap;
import java.util.List;

public interface MailService {
    List<MailVO> mailDataLst(MailVO mailVO);

    MailVO mailDataSel(MailVO mailVO);

    HashMap<String, String> makeSubmitReqForm(MailVO mailVO);

    HashMap<String, String> makeSubmitCompleteNotifyForm(MailVO mailVO);

    HashMap<String, String> makeNotSubmitCompanyNotifyForm(MailVO mailVO);

    HashMap<String, String> makeBidEndNotifyForm(MailVO mailVO);

    HashMap<String, String> makeTbeStartForm(MailVO mailVO);

    HashMap<String, String> makeTbeEndForm(MailVO mailVO);

    HashMap<String, String> makeWinnerForm(MailVO mailVO);

    HashMap<String, String> makeNotWinnerForm(MailVO mailVO);

    HashMap<String, String> makeContractCreatedForm(MailVO mailVO);

    HashMap<String, String> makeContractSignedForm(MailVO mailVO);

    HashMap<String, String> makeRevenueStampYetAlertForm(MailVO mailVO);

    HashMap<String, String> makeRevenueStampDoneNotifyForm(MailVO mailVO);

    HashMap<String, String> makeCompanyDenyNotifyForm(MailVO mailVO);
}
