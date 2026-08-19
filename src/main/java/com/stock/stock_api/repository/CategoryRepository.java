package com.stock.stock_api.repository;

import com.stock.stock_api.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository <Category ,Long>{
}
