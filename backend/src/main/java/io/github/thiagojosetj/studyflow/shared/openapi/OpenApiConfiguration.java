package io.github.thiagojosetj.studyflow.shared.openapi;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class OpenApiConfiguration {

    @Bean
    OpenAPI studyFlowOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("StudyFlow API")
                        .version("v1")
                        .description("REST API for collaborative study planning."));
    }
}
