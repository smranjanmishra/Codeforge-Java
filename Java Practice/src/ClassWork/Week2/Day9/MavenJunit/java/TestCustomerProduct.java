import ClassWork.Week2.Day9.MavenJunit.test.Customer;
import ClassWork.Week2.Day9.MavenJunit.test.Product;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestCustomerProduct {

    Customer customer;
    Product product;

    @BeforeEach
    void setup() {
        customer = new Customer(1,"Alice", "alice@example.com");
        product = new Product(101, "Laptop", 1200.0);
        System.out.println("Setup complete");
    }

    @AfterEach
    void tearDown() {
        customer = null;
        product = null;
        System.out.println("Tear down complete");
    }

    @Test
    void testValidCustomerCreation() {
        assertEquals("Alice", customer.getName());
        assertEquals("alice@example.com", customer.getEmail());
    }

    @Test
    void testInvalidCustomerIdThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(0,"Lasya", "lasya@example.com"));
    }

    @Test
    void testSetInvalidEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> customer.setEmail("Invalid email"));
    }


    // -----Product Test Cases-----
    @Test
    void testValidProductCreation() {
        assertEquals("Laptop", product.getName());
        assertEquals(1200.0, product.getPrice());
    }

    @Test
    void testNegativePriceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Product(102, "Phone", -50.0));
    }

    @Test
    void testUpdatePrice() {
        product.setPrice(1500.0);
        assertEquals(1500.0, product.getPrice());
    }

    @Test
    void testSetNegativePriceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-100.0));
    }
}
