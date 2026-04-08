/* Photobook backend */
package hk.photobook.photobook_be.common.config.swagger;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Profile({
	"local",
	"stage",
	"docker"
})
@Controller
public class SwaggerController {
	
	@GetMapping("/swagger")
	public String redirect() {
		return "redirect:/swagger-ui/index.html";
	}
}
