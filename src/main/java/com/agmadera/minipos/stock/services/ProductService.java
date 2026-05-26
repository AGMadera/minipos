package com.agmadera.minipos.stock.services;

import com.agmadera.minipos.stock.entities.ProductBase;
import com.agmadera.minipos.stock.enums.ProductType;

import java.util.List;
import java.util.UUID;

public interface ProductService {



    public ProductBase createProduct(ProductBase product);

    ProductBase getProduct(UUID uuid);

    List<ProductBase> getAllProducts();

    ProductBase updateProduct(ProductBase updated) ;

    void deleteProduct(UUID uuid);

    // Métodos de búsqueda
    List<ProductBase> searchByName(String name);


    List<ProductBase> searchByType(ProductType type);

    // Búsqueda combinada: nombre o compatible
    List<ProductBase> searchByNameOrCompatible(String term);


}
