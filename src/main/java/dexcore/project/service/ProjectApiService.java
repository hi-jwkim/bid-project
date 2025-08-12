package dexcore.project.service;

import dexcore.project.vo.ProjectApiVO;

public interface ProjectApiService {

    ProjectApiVO searchSignDataByCode(String code);

    int updateActDate(String code);

    String validateLogincode(String code);
}
