package com.example.config;

import com.example.product.ws.Category;
import com.example.product.ws.Product;
import com.example.product.ws.service.ProductPortTypeImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class AppConfig {
    @Bean
    List<Product> products() {
        Product p1 = new Product();
        p1.setId("1A");
        p1.setName("Iphone16");
        p1.setPrice(BigDecimal.valueOf(999.99));
        p1.setDescription("Iphone16Pro");
        p1.setCategory(Category.ELECTRONICS);

        Product p2 = new Product();
        p2.setId("1B");
        p2.setName("Iphone16");
        p2.setPrice(BigDecimal.valueOf(999.99));
        p2.setDescription("Iphone16Pro");
        p2.setCategory(Category.ELECTRONICS);

        return List.of(p1, p2);
    }

    Endpoint productsEndpoint(Bus bus, ProductPortTypeImpl impl) {
        EndpointImpl endpoint = new EndpointImpl(bus, impl);
        endpoint.publish("/product");

        return endpoint;
    };
}
