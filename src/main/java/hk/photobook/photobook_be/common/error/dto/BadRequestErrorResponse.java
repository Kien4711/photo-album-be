/* Photobook backend */
package hk.photobook.photobook_be.common.error.dto;

import hk.photobook.photobook_be.common.error.ErrorCode;

public class BadRequestErrorResponse extends BaseApplicationErrorResponse {
	
	public BadRequestErrorResponse(final String message) {
		super(ErrorCode.BAD_REQUEST.getCode(), message);
	}
}
