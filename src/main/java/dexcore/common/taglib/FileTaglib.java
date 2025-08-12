package dexcore.common.taglib;

import java.io.File;

import org.apache.commons.io.FilenameUtils;

import dexcore.common.util.FileUtil;

public class FileTaglib{


	public static boolean isExist(String _rootPath, String _realPath, String _fileName){
		return new File(_rootPath.concat(_realPath), _fileName).exists();
	}

	public static boolean isAnalysisExist(String _rootPath, String _realPath, String _fileName){
		String fileName = FilenameUtils.getBaseName(_fileName);
		String fileExt = FilenameUtils.getExtension(_fileName);
		return new File(_rootPath.concat(_realPath), fileName.concat("_analysis.").concat(fileExt)).exists();
	}

	public static String fileBaseNm(String _fileName) {
		return FilenameUtils.getBaseName(_fileName);
	}

	public static String fileExtension(String _fileName) {
		return FilenameUtils.getExtension(_fileName);
	}


	public static String fileExts(String _fileExts, String _delim) {

		String[] fileExts = _fileExts.split(_delim);
		StringBuffer extsList = new StringBuffer();

		if(fileExts!=null) {
			for(int i=0;i<fileExts.length;i++) {
				extsList.append(fileExts[i].replace(".", ""));
				if(i!=(fileExts.length-1)) {
					extsList.append(", ");
				}
			}
		}

		return extsList.toString();
	}

	public static String readableByteCount(long _bytes) {
		return FileUtil.readableByteCount(_bytes);
	}
	
}