/* Photobook backend */
package hk.photobook.photobook_be.common.error.dto;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class BaseApplicationErrorResponse {
	
	private final int status;
	
	@NonNull
	private final String message;
}
