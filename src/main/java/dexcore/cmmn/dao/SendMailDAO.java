package dexcore.cmmn.dao;

import com.google.gson.Gson;
import dexcore.common.dao.DefualtAbstractMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.stereotype.Repository;

import java.sql.Date;

@Repository("sendMailDAO")
@Slf4j
public class SendMailDAO extends DefualtAbstractMapper {

    public Date currentDbTime() {
        return selectOne("SendMailDAO.currentDbTime");
    }

    public Date theDayBeforeDbTime() {
        return selectOne("SendMailDAO.theDayBeforeDbTime");
    }

}
