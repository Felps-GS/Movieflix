package com.movieflix.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI getOpenAPI(){

        Contact contact = new Contact();
        contact.name("Felipe Gonçalves de Souza");
        contact.email("felipeg.desouza4@gmail.com");
        contact.url("https://github.com/Felps-GS");

        Info info = new Info();
        info.title("Movieflix");
        info.version("v1");
        info.description("Aplicação para gerenciamento de filmes com JWT para questões de segurancia");
        info.contact(contact);


        return new OpenAPI().info(info);
    }

}
