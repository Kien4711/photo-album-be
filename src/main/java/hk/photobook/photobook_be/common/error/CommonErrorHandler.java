/* Photobook backend */
package hk.photobook.photobook_be.common.error;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import hk.photobook.photobook_be.common.error.dto.AuthorizationDeniedErrorResponse;
import hk.photobook.photobook_be.common.error.dto.BadRequestErrorResponse;
import hk.photobook.photobook_be.common.error.dto.HttpMethodNotSupportedErrorResponse;
import hk.photobook.photobook_be.common.error.dto.UnknownErrorResponse;

@Slf4j
@Order
@RestControllerAdvice
@RequiredArgsConstructor
public class CommonErrorHandler {
	
	private final ErrorMessageTranslator errorMessageTranslator;
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<BadRequestErrorResponse> handleMethodArgumentNotValidException(
			final MethodArgumentNotValidException ex, final WebRequest request) {
		log.info("MethodArgumentNotValidException happened.", ex);
		final FieldError fieldError = ex.getBindingResult().getFieldError();
		final String message = fieldError != null && fieldError.getDefaultMessage() != null
				? fieldError.getDefaultMessage()
				: this.errorMessageTranslator.getErrorMessage("common.validation.bad-request", request);
		return ResponseEntity.status(ErrorCode.BAD_REQUEST.getHttpStatus())
			.body(new BadRequestErrorResponse(message));
	}
	
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<HttpMethodNotSupportedErrorResponse> handleHttpRequestMethodNotSupportedError(
			final HttpRequestMethodNotSupportedException ex, final WebRequest request) {
		log.info("HttpRequestMethodNotSupportedException happened.", ex);
		return ResponseEntity.status(ErrorCode.METHOD_NOT_SUPPORTED.getHttpStatus())
			.body(new HttpMethodNotSupportedErrorResponse(
					this.errorMessageTranslator.getErrorMessage("common.error.http-method-not-supported", request)));
	}
	
	@ExceptionHandler(AuthorizationDeniedException.class)
	public ResponseEntity<AuthorizationDeniedErrorResponse> handleAuthorizationDeniedException(
			final AuthorizationDeniedException ex, final WebRequest request) {
		log.info("AuthorizationDeniedException happened: {}.", ex.getMessage());
		return ResponseEntity.status(ErrorCode.AUTHORIZATION_DENIED.getHttpStatus())
			.body(new AuthorizationDeniedErrorResponse(
					this.errorMessageTranslator.getErrorMessage("auth.error.denied", request)));
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<UnknownErrorResponse> handleUnknownExceptionError(final Exception ex,
			final WebRequest request) {
		log.error("Unknown error happened.", ex);
		return ResponseEntity.status(ErrorCode.UNKNOWN_ERROR.getHttpStatus())
			.body(new UnknownErrorResponse(
					this.errorMessageTranslator.getErrorMessage("common.error.unknown-error", request)));
	}
}
