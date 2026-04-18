package no.student.vaerapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Konfigurasjonsklass for applikasjonen.
 * Definerer beans som Spring ikke oppretter automatisk.
 */
@Configuration
public class AppConfig {

    /**
     * Oppretter en delt {@link RestTemplate}-instans som brukes til HTTP-kall.
     * RestTemplate er ikke en Spring-bean som standard, så vi registrerer den manuelt.
     *
     * @return En ny RestTemplate
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}