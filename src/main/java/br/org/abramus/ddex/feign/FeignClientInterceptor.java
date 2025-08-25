package br.org.abramus.ddex.feign;

import br.org.abramus.lib.authorization.authentication.ClientAuthentication;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class FeignClientInterceptor implements RequestInterceptor {

    @Autowired
    private  ClientAuthentication clientAuthentication;
    
    @Override
    public void apply(RequestTemplate template) {
        try {
            String accessToken =  clientAuthentication.getToken();
            template.header("Authorization", "Bearer " + accessToken);
        } catch (Exception e) {
            log.info("Interceptador de requisições Feign não conseguiu recuperar o token de acesso.");
        }
    }


}