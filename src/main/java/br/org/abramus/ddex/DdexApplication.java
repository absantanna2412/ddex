package br.org.abramus.ddex;

import br.org.abramus.lib.authorization.LibAuthorization;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@Slf4j
@SpringBootApplication
@EnableFeignClients
@ComponentScan({"br.org.abramus.*"})
@Import({LibAuthorization.class})
public class DdexApplication {

	public static void main(String[] args) {
		SpringApplication.run(DdexApplication.class, args);
	}

}
