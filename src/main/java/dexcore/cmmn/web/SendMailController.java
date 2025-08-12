package dexcore.cmmn.web;

import dexcore.cmmn.vo.SendMailVO;
import dexcore.common.util.ValidatorUtil;
import dexcore.project.service.ProjectBidCnoService;
import dexcore.project.vo.ProjectBidCnoMailVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@Slf4j
public class SendMailController {

    @Autowired ProjectBidCnoService projectBidCnoService;

    /**
     * 전자입찰 참여 요청 재발송
     *
     * @param projectNo     // 프로젝트 번호
     * @param bidNo         // 입찰 번호
     * @param cno           // 구매cs상 협력업체 고유 번호
     */
    @PostMapping("/cmmn/send/mail/BID0203.do")
    public HashMap<String, Object> sendMailBid0203AJAX(Integer projectNo, Integer bidNo, Integer cno) {

        return ValidatorUtil.resultSuccess(1);
    }

    /**
     * 전자입찰 참여 요청 일괄 재발송
     *
     * @param projectNo     // 프로젝트 번호
     * @param bidNo         // 입찰 번호
     */
    @PostMapping("/cmmn/send/mail/batch/BID0203.do")
    public HashMap<String, Object> sendMailBatchBid0203AJAX(Integer projectNo, Integer bidNo) {

        return ValidatorUtil.resultSuccess(1);
    }
}

