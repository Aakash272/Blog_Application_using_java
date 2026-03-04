package com.codewithAakash.blog;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
@SpringBootApplication(scanBasePackages = "com.codewithAakash") // scans controllers/services
@EntityScan("com.codewithAakash.entites") // scan entities
@EnableJpaRepositories("com.codewithAakash.repositories")

public class BlogAppApisApplication {

    public static void main(String[] args) {
        SpringApplication.run(BlogAppApisApplication.class, args);
    }
    @Bean
    public ModelMapper modelMapper() {
    	return new ModelMapper();
    }
    
}