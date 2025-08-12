package dexcore.common.store;


import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import dexcore.cmmn.vo.FileTempVO;

public interface StorageService {

    List<FileTempVO> store(MultipartHttpServletRequest _req, String _rootPath, String _tempPath, String _realPath);

    Resource loadAsResource(String path, String filename);

}
