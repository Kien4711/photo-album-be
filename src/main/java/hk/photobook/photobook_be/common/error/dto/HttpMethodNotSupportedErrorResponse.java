/* Photobook backend */
package hk.photobook.photobook_be.common.error.dto;

import hk.photobook.photobook_be.common.error.ErrorCode;

public class HttpMethodNotSupportedErrorResponse extends BaseApplicationErrorResponse {
	
	public HttpMethodNotSupportedErrorResponse(final String message) {
		super(ErrorCode.METHOD_NOT_SUPPORTED.getCode(), message);
	}
}
