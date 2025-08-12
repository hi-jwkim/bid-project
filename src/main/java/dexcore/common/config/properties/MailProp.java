package dexcore.common.config.properties;


import org.springframework.stereotype.Component;

import dexcore.common.config.loader.PropertyLoader;

@Component
public class MailProp {
	
	private String mailFormUrl		= PropertyLoader.getInstance().getProperty("mail.document.url");

	public String getMailFormUrl() {
		return mailFormUrl;
	}

}