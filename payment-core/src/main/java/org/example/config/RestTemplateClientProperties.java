package org.example.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;


@Getter
@ConfigurationProperties(prefix = "integration.clients")
public class RestTemplateClientProperties {
    private final RestTemplateProperties productClient;

    @ConstructorBinding
    public RestTemplateClientProperties(RestTemplateProperties productClient) {
        this.productClient = productClient;
    }
}