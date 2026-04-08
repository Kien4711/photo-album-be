/* Photobook backend */
package hk.photobook.photobook_be.common.error;

import lombok.Getter;

import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
	
	METHOD_NOT_SUPPORTED(100001, HttpStatus.METHOD_NOT_ALLOWED),
	BAD_REQUEST(100004, HttpStatus.BAD_REQUEST),
	UNKNOWN_ERROR(100005, HttpStatus.INTERNAL_SERVER_ERROR),
	AUTHORIZATION_DENIED(100007, HttpStatus.FORBIDDEN),
	;
	
	
	private final int code;
	
	private final HttpStatus httpStatus;
	
	
	ErrorCode(final int code, final HttpStatus httpStatus) {
		this.code = code;
		this.httpStatus = httpStatus;
	}
}
