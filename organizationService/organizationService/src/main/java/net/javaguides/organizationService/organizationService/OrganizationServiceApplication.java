package net.javaguides.organizationService.organizationService;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@OpenAPIDefinition(
        info = @Info(
                title = "Organization-Service Rest APIS",
                description = "Organization Service Rest APIs Documentation",
                version = "v1.0",
                contact = @Contact(
                        name = "Gaurav",
                        email = "gaurav95464@gmail.com",
                        url ="www.google.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "www.google.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Organization-Service Doc",
                url = "www.google.com"
        )
)
@SpringBootApplication
public class OrganizationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrganizationServiceApplication.class, args);
	}

    @Bean
    public ModelMapper modelMapper()
    {
        return new ModelMapper();
    }



}
