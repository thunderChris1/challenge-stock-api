package cl.challenge.stock.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.challenge.stock.entities.Product;
import cl.challenge.stock.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {

        if (productRepository.count() == 0) {
            List<Product> products = List.of(
                    new Product("Parlante Bluetooth", "PAR-BT-01", 10, 10000),
                    new Product("Audífonos Inalámbricos", "AUD-IN-02", 25, 15000),
                    new Product("Mouse Gamer RGB", "MOU-GAM-03", 15, 12000),
                    new Product("Teclado Mecánico", "TEC-MEC-04", 8, 35000),
                    new Product("Monitor 24 pulgadas", "MON-24-05", 5, 120000),
                    new Product("Silla Gamer", "SIL-GAM-06", 3, 90000),
                    new Product("Webcam HD", "WEB-HD-07", 12, 22000),
                    new Product("Disco SSD 1TB", "SSD-1TB-08", 20, 75000),
                    new Product("Memoria RAM 16GB", "RAM-16-09", 18, 60000),
                    new Product("Laptop i7 16GB RAM", "LAP-I7-10", 4, 850000),
                    new Product("Tablet 10 pulgadas", "TAB-10-11", 7, 180000),
                    new Product("Smartwatch Deportivo", "SMA-DEP-12", 14, 50000));

            productRepository.saveAll(products);
        }

    }

}
