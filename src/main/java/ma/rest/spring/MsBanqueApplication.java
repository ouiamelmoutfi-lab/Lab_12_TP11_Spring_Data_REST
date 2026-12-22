package ma.rest.spring;

import java.time.LocalDate;
import java.util.List;
import ma.rest.spring.entities.Client;
import ma.rest.spring.entities.Compte;
import ma.rest.spring.entities.TypeCompte;
import ma.rest.spring.repositories.ClientRepository;
import ma.rest.spring.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

@SpringBootApplication
public class MsBanqueApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    RepositoryRestConfigurer exposeCompteIds() {
        return RepositoryRestConfigurer.withConfig(config -> config.exposeIdsFor(Compte.class));
    }

    @Bean
    CommandLineRunner initialize(ClientRepository clients, CompteRepository comptes) {
        return args -> {
            Client amal = clients.save(new Client("Amal", "amal@example.test"));
            Client ali = clients.save(new Client("Ali", "ali@example.test"));
            LocalDate date = LocalDate.now();
            comptes.saveAll(List.of(
                    new Compte(2800, date, TypeCompte.EPARGNE, amal),
                    new Compte(1500, date, TypeCompte.COURANT, amal),
                    new Compte(5200, date, TypeCompte.EPARGNE, ali)));
        };
    }
}
