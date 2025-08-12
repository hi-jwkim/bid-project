package dexcore.project.service.impl;

import dexcore.project.dao.ProjectApiDAO;
import dexcore.project.service.ProjectApiService;
import dexcore.project.vo.ProjectApiVO;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service("projectApiService")
public class ProjectApiServiceImpl extends EgovAbstractServiceImpl implements ProjectApiService {

    @Autowired
    ProjectApiDAO projectApiDAO;

    /**
     * logincode로 사용자 정보를 조회합니다.
     *
     * @param code
     * @return
     */
    @Override
    public ProjectApiVO searchSignDataByCode(String code) {
        return projectApiDAO.searchSignDataByCode(code);
    }

    /**
     * ACT_DATE를 업데이트 합니다.
     *
     * @param code
     * @return
     */
    @Override
    public int updateActDate(String code) {
        return projectApiDAO.updateActDate(code);
    }

    /**
     * logincode가 유효한지 검증합니다.
     *
     * @param code
     * @return
     */
    @Override
    public String validateLogincode(String code) {

        ProjectApiVO signData = searchSignDataByCode(code);
        if(Optional.ofNullable(signData).isEmpty()) {
            // 로그인코드를 찾을 수 없을경우
            return "notMatched";
        }

//        LocalDateTime now = LocalDateTime.now();
//        Duration duration = Duration.between(now.withNano(0), signData.getActDate());
//        if(duration.toHours() < 0) {
//            // 현재시간 - ACT_DATE가 1시간 오버일경우
//
//            return "over";
//        }
//
//        updateActDate(code);

        return null;
    }
}
