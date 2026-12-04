package com.inventory.management.system.inventory_management_system.adaptor;

import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.inventory.management.system.inventory_management_system.product.domain.Category;
import com.inventory.management.system.inventory_management_system.product.domain.Product;
import com.inventory.management.system.inventory_management_system.product.infrastucture.persistence.ProductRepositoryAdaptor;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepositoryAdaptor productRepositoryAdaptor;

    @Test
    void insertTestSuccess() {

        Product product = new Product("P03", "PRODUCT 1",
                LocalDate.of(2028, 11, 1),
                30.87, 15.00, Category.OILS);

        Product orElse = productRepositoryAdaptor.insert(product).orElse(null);

        Assertions.assertNotNull(orElse);
        Assertions.assertEquals(Category.OILS, orElse.getCategory());
    }

    @Test
    void insertTestFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Product product = new Product("P11", "GOLDEN SYRUP",
                    LocalDate.of(2098, 11, 10),
                    11.15, -10.00, Category.SYRUPS);

            productRepositoryAdaptor.insert(product).orElse(null);
        });
    }

    @Test
    void findByCategoorrySuccess() {
        Page<Product> result = productRepositoryAdaptor.findAllByCategory(Category.SYRUPS);
        result.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void findByCategoorryFail() {
        // NOT FOUND
        Page<Product> result = productRepositoryAdaptor.findAllByCategory(Category.OILS);
        result.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void updateSuccess() {

        Product test = new Product("P01", "Golden Syrup",
                LocalDate.of(2098, 11, 1),
                25.98, 11, Category.SYRUPS);

        Product update = productRepositoryAdaptor.update(test).orElse(null);

        Assertions.assertNotNull(update);
        Assertions.assertEquals(25.98, update.getSellingPrice());
    }

    @Test
    void updateIdNotFound() {

        Product test = new Product("P11", "Golden Syrup",
                LocalDate.of(2098, 11, 1),
                25.98, 11, Category.SYRUPS);

        Product result = productRepositoryAdaptor.update(test).orElse(null);

        Assertions.assertNull(result);
    }

    @Test
    void updatedataInvalid() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Product test = new Product("P11", "Golden Syrup",
                    LocalDate.of(2098, 11, 1),
                    -25.98, 11, Category.SYRUPS);

            productRepositoryAdaptor.update(test).orElse(null);
        });
    }

    @Test
    void searchByKeywordTestSuccess() {
        Page<Product> result = productRepositoryAdaptor.searchByCodeOrName("P01");
        result.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void searchByKeywordTestEmptyResult() {
        Page<Product> result = productRepositoryAdaptor.searchByCodeOrName("TEST");
        result.getContent().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void findAllTest() {
        productRepositoryAdaptor.findAll().forEach(t -> System.out.println(t.getName()));
    }

    @Test
    void removeTestSuccess() {
        productRepositoryAdaptor.remove("P02");
    }

    @Test
    void removeTestFail() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            productRepositoryAdaptor.remove("P02");
        });
    }
}
