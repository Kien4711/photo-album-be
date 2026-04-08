/* Photobook backend */
package hk.photobook.photobook_be.common.config.web;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import hk.photobook.photobook_be.common.config.message.LocaleInterceptorConfig;

@Configuration
public class SpringWebConfig implements WebMvcConfigurer {
	
	private static final String DOMAIN_DELIMITER = ",";
	
	@Value("${photobook.allowed-origins:http://localhost:3000,http://localhost:5173,http://127.0.0.1:3000}")
	private String allowedOrigins;
	
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		final CorsConfiguration configuration = new CorsConfiguration();
		final List<String> origins = Arrays.stream(this.allowedOrigins.split(DOMAIN_DELIMITER))
			.map(String::trim)
			.filter(s -> !s.isEmpty())
			.toList();
		configuration.setAllowedOrigins(origins);
		configuration.setAllowedMethods(Collections.singletonList("*"));
		configuration.setAllowedHeaders(Collections.singletonList("*"));
		configuration.setAllowCredentials(true);
		final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}
	
	@Override
	public void addInterceptors(final InterceptorRegistry registry) {
		registry.addInterceptor(this.localeInterceptor());
	}
	
	@Bean
	public LocaleInterceptorConfig localeInterceptor() {
		return new LocaleInterceptorConfig();
	}
}
