package dexcore.common.store;


import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import dexcore.cmmn.vo.FileTempVO;
import dexcore.common.util.SecurityUtil;

@Service
public class FileSystemStorageService implements StorageService {

    @Autowired
    public FileSystemStorageService() {
	}

    @Override
    public List<FileTempVO> store(MultipartHttpServletRequest _req, String _rootPath, String _tempPath, String _realPath){


    	File file					= null;
    	FileTempVO fileTempVO		= null;
    	List<FileTempVO> fileList	= new ArrayList<FileTempVO>();
    	
    	// file명은 files로 지정, 다른 이름으로 변경할 경우 같이 변경 필요
    	List<MultipartFile> mf = _req.getFiles("files");
    	
    	for(int i=0;i<mf.size();i++) {
    		
    		if(StringUtils.isNotEmpty(mf.get(i).getOriginalFilename())) {

				fileTempVO = new FileTempVO();
				fileTempVO.setFileSn(SecurityUtil.getUuid());
				fileTempVO.setFileRootPath(_rootPath);
				fileTempVO.setFileTempPath(_tempPath);
				fileTempVO.setFileRealPath(_realPath);
				fileTempVO.setLfile(mf.get(i).getOriginalFilename());
				fileTempVO.setFileExt(FilenameUtils.getExtension(mf.get(i).getOriginalFilename()));
				fileTempVO.setPfile(SecurityUtil.getUuid().concat(".").concat(FilenameUtils.getExtension(mf.get(i).getOriginalFilename())));
				fileTempVO.setFileSize(mf.get(i).getSize());

	    		file = new File(_rootPath+_tempPath, fileTempVO.getPfile());
	    		
	    		try {
					mf.get(i).transferTo(file);
					file.setReadable(true, false);
				} catch (IllegalStateException | IOException e) {
					e.printStackTrace();
				}

	    		fileList.add(fileTempVO);
    			
    		}
    	}
    	
    	return fileList;
    }

    @Override
    public Resource loadAsResource(String _path, String _file) {
    	try {
    		
    		Path filePath = Paths.get(_path);
            Path file = filePath.resolve(_file);
            
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            }else {
                throw new StorageFileNotFoundException("Could not read file: " + _file);
            }
            
        }catch (MalformedURLException e) {
            throw new StorageFileNotFoundException("Could not read file: " + _file, e);
        }
    }

}
