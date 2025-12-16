package jp.co.aerosense.platform.u20231f412.eb7344u20231e795;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main application class for AeroSense Monitoring & Fleet Assignments API.
 * 
 * @author [Your Name]
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class Pc2Application {

    public static void main(String[] args) {
        SpringApplication.run(Pc2Application.class, args);
    }

}
