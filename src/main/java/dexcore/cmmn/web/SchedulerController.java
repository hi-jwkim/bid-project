package dexcore.cmmn.web;

import dexcore.common.scheduled.SchedulingTask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@Slf4j
public class SchedulerController {

    @Autowired private SchedulingTask schedulingTask;

    /**
     * 입찰상태 변경 스케줄러 수동 실행
     *
     * @param code
     */
    @GetMapping("/run/scheduler/manually.do")
    public void runSchedulerManually(String code) {
        Optional.ofNullable(code).ifPresent(key -> {
            log.info("<========== 스케쥴링 수동 실행 ==========> {}, {}", code, key);
            if(key.equals("0616901530")) {
                schedulingTask.execute();
                log.info("<========== 스케쥴링 수동 실행 완료 ==========>");
            }
        });
    }
}
