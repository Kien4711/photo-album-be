/* Photobook backend */
package hk.photobook.photobook_be.common.config.message;

import java.util.List;
import java.util.Locale;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

public class LocaleInterceptorConfig implements HandlerInterceptor {
	
	private static final String ACCEPT_LANGUAGE_HEADER = "Accept-Language";
	
	private static final List<String> ACCEPTED_LANGUAGE = List.of("en", "vi");
	
	
	@Override
	public boolean preHandle(final HttpServletRequest request, final HttpServletResponse response,
			final Object handler) {
		final String acceptLanguage = request.getHeader(ACCEPT_LANGUAGE_HEADER);
		if (StringUtils.hasText(acceptLanguage)) {
			final String primary = acceptLanguage.split(",")[0].trim().split(";")[0].trim();
			final String lang = primary.contains("-") ? primary.substring(0, primary.indexOf('-')) : primary;
			if (ACCEPTED_LANGUAGE.contains(lang)) {
				LocaleContextHolder.setLocale(Locale.forLanguageTag(primary));
				return true;
			}
		}
		LocaleContextHolder.setLocale(Locale.ENGLISH);
		return true;
	}
}
