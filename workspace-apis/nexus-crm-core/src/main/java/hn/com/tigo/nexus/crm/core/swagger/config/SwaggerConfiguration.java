package hn.com.tigo.nexus.crm.core.swagger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * SwaggerConfiguration.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 09:51:03 AM 2019
 */
@Configuration
@EnableSwagger2
public class SwaggerConfiguration {

	/**
	 * Auth api.
	 *
	 * @return the docket
	 */
	@Bean
	public Docket authApi() {
		return new Docket(DocumentationType.SWAGGER_2).apiInfo(apiInfo()).select()
				.apis(RequestHandlerSelectors.basePackage("hn.com.tigo.nexus.crm.core.controller"))
				.paths(PathSelectors.any()).build();

	}

	/**
	 * Api info.
	 *
	 * @return the api info
	 */
	private ApiInfo apiInfo() {
		return new ApiInfoBuilder().title("CRM CORE Microservice").description("CRM Core API for NEXUS")
				.license(CommonConstants.LICENSE_TEXT).version(CommonConstants.SWAGGER_API_VERSION).build();
	}

	/**
	 * Adds the resource handlers.
	 *
	 * @param registry the registry
	 */
	protected void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler(CommonConstants.SWAGGER_UI)
				.addResourceLocations(CommonConstants.SWAGGER_CLASSPATH_RESOURCES);
		registry.addResourceHandler(CommonConstants.SWAGGER_WEBJARS)
				.addResourceLocations(CommonConstants.SWAGGER_CLASSPATH_WEBJARS);
	}

}
