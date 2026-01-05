package ma.mundia.msinscription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;

@SpringBootApplication
public class MsInscriptionApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsInscriptionApplication.class, args);
    }

    @Bean
    @LoadBalanced  // indispensable pour Eureka
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

