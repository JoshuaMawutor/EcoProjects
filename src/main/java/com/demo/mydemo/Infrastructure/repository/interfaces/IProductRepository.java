package com.demo.mydemo.Infrastructure.repository.interfaces;

import com.demo.mydemo.domain.dtos.ProductsDto;
import com.demo.mydemo.domain.entitties.Products;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
@Repository
public interface IProductRepository extends JpaRepository<Products, Long> {

  // @EntityGraph(attributePaths = "category")
  List<Products> findByNameContainingIgnoreCase(String productName);

//   @Query(""" 
//           SELECT p FROM Products p 
//           where p.price between :min and :max 
//           order by p.name
//           """)
//   List<ProductsDto> findProducts(
//           @Param("min") BigDecimal min,
//           @Param("max") BigDecimal max
//   );

}