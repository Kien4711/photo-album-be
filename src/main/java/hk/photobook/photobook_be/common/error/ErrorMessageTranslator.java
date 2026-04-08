/* Photobook backend */
package hk.photobook.photobook_be.common.error;

import java.util.Locale;
import java.util.Optional;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

@Component
@RequiredArgsConstructor
public class ErrorMessageTranslator {
	
	private final MessageSource messageSource;
	
	
	@NonNull
	public String getErrorMessage(@NonNull final String messageCode, @NonNull final WebRequest request) {
		final String language = Optional.ofNullable(request.getHeader("Accept-Language")).orElse("vi");
		final String tag = language.split(",")[0].trim().split(";")[0].trim();
		return this.messageSource.getMessage(messageCode, null, parseLocale(tag));
	}
	
	@NonNull
	public String getErrorMessage(@NonNull final String messageCode, @NonNull final WebRequest request,
			@NonNull final Object... placeHolders) {
		final String language = Optional.ofNullable(request.getHeader("Accept-Language")).orElse("vi");
		final String tag = language.split(",")[0].trim().split(";")[0].trim();
		return this.messageSource.getMessage(messageCode, placeHolders, parseLocale(tag));
	}
	
	private static Locale parseLocale(final String tag) {
		final Locale locale = Locale.forLanguageTag(tag.replace('_', '-'));
		if (locale.getLanguage().isEmpty()) {
			return Locale.ENGLISH;
		}
		return locale;
	}
}
