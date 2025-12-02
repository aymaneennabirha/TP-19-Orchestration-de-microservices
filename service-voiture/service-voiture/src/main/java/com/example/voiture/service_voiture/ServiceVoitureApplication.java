package com.example.voiture.service_voiture;

import com.example.voiture.service_voiture.entities.Voiture;
import com.example.voiture.service_voiture.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient      // <<< IMPORTANT : inscription Eureka
@EnableFeignClients         // <<< IMPORTANT : active le Feign ClientService
public class ServiceVoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceVoitureApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository) {
        return args -> {
            Voiture v1 = new Voiture();
            v1.setMarque("Toyota");
            v1.setModel("Corolla");   // <<< Corrigé : setModel (pas setModele)
            v1.setIdClient(1L);
            voitureRepository.save(v1);

            Voiture v2 = new Voiture();
            v2.setMarque("Honda");
            v2.setModel("Civic");     // <<< Corrigé : setModel
            v2.setIdClient(2L);
            voitureRepository.save(v2);

            // Vérification console
            voitureRepository.findByIdClient(1L)
                    .forEach(v -> System.out.println(v.getMarque() + " " + v.getModel()));
        };
    }
}
