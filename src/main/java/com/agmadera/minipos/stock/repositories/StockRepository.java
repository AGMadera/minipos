package com.agmadera.minipos.stock.repositories;

import com.agmadera.minipos.stock.entities.Stock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StockRepository extends BaseRepository<Stock> {
    // Stock de una subsidiaria específica
    List<Stock> findBySubsidiaryUuid(UUID subsidiaryId);

    // Stock de un producto específico en todas las subsidiarias
    List<Stock> findByProductUuid(UUID productId);

    // Stock de un producto en una subsidiaria específica (único)
    Optional<Stock> findBySubsidiaryUuidAndProductUuid(UUID subsidiaryId, UUID productId);

    // Productos con bajo stock (unitsInStock < minimumUnits)
    //List<Stock> findByUnitsInStockLessThanMinimumUnits();

    // Si la consulta anterior no es directa, puedes usar @Query
    @Query("SELECT s FROM Stock s WHERE s.unitsInStock < s.minimumUnits")
    List<Stock> findLowStock();

    // Stock por subsidiaria y con bajo stock
    @Query("SELECT s FROM Stock s WHERE s.subsidiary.uuid = :subsidiaryId AND s.unitsInStock < s.minimumUnits")
    List<Stock> findLowStockBySubsidiary(@Param("subsidiaryId") UUID subsidiaryId);




    // Stocks con unidades de la subsidiaria
    /*@Query("SELECT DISTINCT s FROM Stock s " +
            "JOIN s.product p " +
            "LEFT JOIN p.compatibles c " +
            "WHERE s.subsidiary.uuid = :subsidiaryId " +
            "AND (LOWER(p.name) LIKE LOWER(CONCAT('%', :term, '%')) " +
            "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :term, '%')))")
    List<Stock> findStockByProductNameOrCompatibleInSubsidiary(@Param("subsidiaryId") UUID subsidiaryId,
                                                               @Param("term") String term);

     */
    @Query("SELECT s FROM Stock s WHERE s.subsidiary.uuid = :subsidiaryId AND " +
            "(LOWER(s.product.name) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "EXISTS (SELECT c FROM s.product.compatibles c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :term, '%'))))")
    List<Stock> findStocksBySubsidiaryAndProductNameOrCompatible(@Param("subsidiaryId") UUID subsidiaryId,
                                                                 @Param("term") String term);

    //Stock por compañia y con bajo stock
    @Query("SELECT s FROM Stock s " +
            "JOIN FETCH s.product p " +
            "JOIN FETCH s.subsidiary sub " +
            "WHERE sub.company.uuid = :companyId AND s.unitsInStock < s.minimumUnits")
    List<Stock> findLowStockByCompany(@Param("companyId") UUID companyId);
}
