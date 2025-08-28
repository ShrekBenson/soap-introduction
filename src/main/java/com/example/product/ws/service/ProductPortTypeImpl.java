package com.example.product.ws.service;

import com.example.product.ws.*;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@WebService(serviceName = "ProductService",
        portName = "ProductPort",
        targetNamespace = "http://example.com/product/ws",
        endpointInterface = "com.example.product.ws.ProductPortType")
public class ProductPortTypeImpl implements ProductPortType {
    private List<Product> products;

    public ProductPortTypeImpl(List<Product> products) {
        this.products = products;
    }

    @Override
    public SearchProductsResponse searchProducts(SearchProductsRequest parameters) {
        SearchCriteria searchCriteria = parameters.getCriteria();
        List<Product> results = products.stream()
                .filter(p -> searchCriteria.getQuery() == null
                        || searchCriteria.getQuery().isBlank()
                        || p.getName().toLowerCase().contains(searchCriteria.getQuery().toLowerCase()))
                .filter(p -> searchCriteria.getCategory() == null
                        || p.getCategory().value().equals(searchCriteria.getCategory().value()))
                .filter(product -> searchCriteria.getMinPrice() == null
                        || product.getPrice().compareTo(searchCriteria.getMinPrice()) >= 0)
                .filter(product -> searchCriteria.getMaxPrice() == null
                        || product.getPrice().compareTo(searchCriteria.getMaxPrice()) <= 0)
                .collect(Collectors.toList());

        SearchProductsResponse response = new SearchProductsResponse();
        response.getProducts().addAll(results);

        return response;
    }
}
