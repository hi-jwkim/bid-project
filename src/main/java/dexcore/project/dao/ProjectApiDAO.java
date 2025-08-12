package dexcore.project.dao;

import dexcore.common.dao.DefualtAbstractMapper;
import dexcore.project.vo.ProjectApiVO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("projectApiDAO")
public class ProjectApiDAO extends DefualtAbstractMapper {

    public ProjectApiVO searchSignDataByCode(String code) {
        return selectOne("ProjectApiDAO.searchSignDataByCode", code);
    }

    public int updateActDate(String code) {
        return update("ProjectApiDAO.updateActDate", code);
    }

}
