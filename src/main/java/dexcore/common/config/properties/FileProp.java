package dexcore.common.config.properties;


import org.springframework.stereotype.Component;

import dexcore.common.config.loader.PropertyLoader;

@Component
public class FileProp {
	
	private String imagesTemp			= PropertyLoader.getInstance().getProperty("file.images.temp");
	private String imagesReal			= PropertyLoader.getInstance().getProperty("file.images.real");
	
	private String attachTemp			= PropertyLoader.getInstance().getProperty("file.attach.temp");
	private String attachReal			= PropertyLoader.getInstance().getProperty("file.attach.real");

	private String shareTemp			= PropertyLoader.getInstance().getProperty("file.share.temp");
	private String shareReal			= PropertyLoader.getInstance().getProperty("file.share.real");

	private String editorTemp			= PropertyLoader.getInstance().getProperty("file.editor.temp");
	private String editorReal			= PropertyLoader.getInstance().getProperty("file.editor.real");
	
	private String documentRootImages	= PropertyLoader.getInstance().getProperty("file.documentRoot.images");
	private String documentRootAttach	= PropertyLoader.getInstance().getProperty("file.documentRoot.attach");
	private String documentRootShare	= PropertyLoader.getInstance().getProperty("file.documentRoot.share");

	private String fileUploadExts		= PropertyLoader.getInstance().getProperty("file.upload.exts");
	private String fileUploadSize		= PropertyLoader.getInstance().getProperty("file.upload.size");

	private String mailDocumentRoot		= PropertyLoader.getInstance().getProperty("mail.document.root");

	
	public String getDocumentRootImages() {
		return documentRootImages;
	}

	
	public String getDocumentRootAttach() {
		return documentRootAttach;
	}


	public String getDocumentRootShare() {
		return documentRootShare;
	}
	
	
	public String getImagesTemp() {
		return imagesTemp;
	}
	
	
	public String getImagesReal() {
		return imagesReal;
	}

	
	public String getAttachTemp() {
		return attachTemp;
	}
	
	
	public String getAttachReal() {
		return attachReal;
	}
	
	
	public String getShareTemp() {
		return shareTemp;
	}

	
	public String getShareReal() {
		return shareReal;
	}

	
	public String getEditorTemp() {
		return editorTemp;
	}
	public String getEditorReal() {
		return editorReal;
	}
	
	
	public String getFileUploadExts() {
		return fileUploadExts;
	}

	
	public String getFileUploadSize() {
		return fileUploadSize;
	}


	public String getMailDocumentRoot() {
		return mailDocumentRoot;
	}

}