package br.org.abramus.ddex.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi apiV1() {
        return GroupedOpenApi.builder()
                .group("v1")
                .packagesToScan("br.org.abramus.ddex.controller")
                .build();
    }

//    @Bean
//    public GroupedOpenApi apiActuator() {
//        return GroupedOpenApi.builder()
//                .group("actuator")
//                .pathsToMatch("/actuator/**")
//                .build();
//    }

    @Bean
    public GroupedOpenApi apiPublic() {
        return GroupedOpenApi.builder()
                .group("public")
                .packagesToScan("br.org.abramus.core.controller.public")
                .build();
    }


    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .info(new Info().title("DDEX Abramus API").version("25.08")
                .contact(new Contact()
                        .name("Abramus")
                        .email("nodgi.menezes@abramus.org.br")
                        .url("https://www.abramus.org.br"))
                .license(new License()
                        .name("Proprietary")
                        .url("https://www.abramus.org.br")));
    }

}
