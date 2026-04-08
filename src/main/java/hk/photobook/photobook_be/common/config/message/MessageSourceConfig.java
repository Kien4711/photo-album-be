/* Photobook backend */
package hk.photobook.photobook_be.common.config.message;

import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

@Component
public class MessageSourceConfig {
	
	private static final String DEFAULT_MESSAGE_ENCODING = "UTF-8";
	
	private static final String MESSAGE_SOURCE_BASE_NAME = "messages/messages";
	
	
	@Bean
	public ResourceBundleMessageSource messageSource() {
		final ResourceBundleMessageSource source = new ResourceBundleMessageSource();
		source.setBasenames(MESSAGE_SOURCE_BASE_NAME);
		source.setDefaultEncoding(DEFAULT_MESSAGE_ENCODING);
		source.setFallbackToSystemLocale(false);
		source.setUseCodeAsDefaultMessage(true);
		source.setAlwaysUseMessageFormat(true);
		source.setCacheSeconds(-1);
		return source;
	}
}
