package hn.com.tigo.nexus.crm.core.swagger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;

/**
 * RestConfiguration.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see 
 * @since 10-02-2019 09:49:24 AM 2019
 */
@Configuration
public class RestConfiguration {

	/**
	 * Rest operations.
	 *
	 * @return the rest operations
	 */
	@Bean
	public RestOperations restOperations() {
		return new RestTemplate();
	}

}
