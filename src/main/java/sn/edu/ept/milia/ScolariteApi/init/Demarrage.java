package sn.edu.ept.milia.ScolariteApi.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(Integer.MIN_VALUE)
public class Demarrage implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Démarrage du server");
        System.out.println("MIN_VALUE = "+ Integer.MIN_VALUE);
    }
}
