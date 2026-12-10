package tn.esprit.backend;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Désactivé : ce test démarre toute l'application et a besoin de MySQL,
// qui n'est pas disponible pendant le build Jenkins.
@Disabled("Nécessite une base MySQL : désactivé pour le pipeline CI")
@SpringBootTest
class BackendApplicationTests {

    @Test
    void contextLoads() {
    }

}
