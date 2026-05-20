package in.co.srdt.mga_academicstructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.TimeZone;


@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaRepositories(basePackages = "in.co.srdt")
@EntityScan(basePackages = "in.co.srdt.mgacommonsv1.entity")
@ComponentScan(basePackages = "in.co.srdt")
public class MgaAcademicStructureApplication {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        SpringApplication.run(MgaAcademicStructureApplication.class, args);
    }

}
