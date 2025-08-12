package dexcore.erp.dao;

import dexcore.common.dao.DefualtAbstractMapper;
import dexcore.erp.vo.ErpVO;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Repository("erpDAO")
public class ErpDAO extends DefualtAbstractMapper {

    // 미사용
    public ErpVO getErpRegisterData(int cno) {
        return selectOne("ErpDAO.getErpRegisterData", cno);
    }

    // 미사용
    public List<String> getCompTypeList(String userId) {
        return selectList("ErpDAO.getCompTypeList", userId);
    }
}
