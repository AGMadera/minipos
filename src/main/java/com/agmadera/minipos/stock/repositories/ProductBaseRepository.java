package com.agmadera.minipos.stock.repositories;

import com.agmadera.minipos.stock.entities.ProductBase;
import com.agmadera.minipos.stock.enums.ProductType;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductBaseRepository extends BaseRepository<ProductBase>{

    // Buscar por SKU (único)
    Optional<ProductBase> findBySku(String sku);

    // Buscar por nombre (contiene)
    List<ProductBase> findByNameContainingIgnoreCase(String name);

    // Buscar por marca
    List<ProductBase> findByBrandIgnoreCase(String brand);

    // Buscar por tipo de producto (usando el campo productType del discriminador)
    List<ProductBase> findByProductType(ProductType productType);

    // Combinación: nombre y marca
    List<ProductBase> findByNameContainingIgnoreCaseAndBrandIgnoreCase(String name, String brand);

    //Buscar por nombre y compatibles
    //List<ProductBase> findByNameContainsIgnoreCaseOrCompatiblesNameContainsIgnoreCase(String name,String compatibleName);

    @Query("SELECT DISTINCT p FROM ProductBase p LEFT JOIN p.compatibles c " +
            "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :term, '%')) " +
            "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<ProductBase> findByNameOrCompatibleNameContaining(@Param("term") String term);
}
