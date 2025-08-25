package br.org.abramus.ddex.feign;

import feign.Request;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public FeignClientInterceptor feignClientInterceptor() {
        return new FeignClientInterceptor();
    }

    @Bean
    public Request.Options requestOptions() {
        return new Request.Options(
                600000,
                600000
        );
    }


}
