/* Photobook backend */
package hk.photobook.photobook_be.common.error.dto;

import lombok.Getter;

import hk.photobook.photobook_be.common.error.ErrorCode;

@Getter
public class UnknownErrorResponse extends BaseApplicationErrorResponse {
	
	public UnknownErrorResponse(final String message) {
		super(ErrorCode.UNKNOWN_ERROR.getCode(), message);
	}
}
