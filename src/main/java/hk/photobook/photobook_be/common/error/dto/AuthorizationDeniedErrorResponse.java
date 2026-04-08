/* Photobook backend */
package hk.photobook.photobook_be.common.error.dto;

import hk.photobook.photobook_be.common.error.ErrorCode;

public class AuthorizationDeniedErrorResponse extends BaseApplicationErrorResponse {
	
	public AuthorizationDeniedErrorResponse(final String message) {
		super(ErrorCode.AUTHORIZATION_DENIED.getCode(), message);
	}
}
