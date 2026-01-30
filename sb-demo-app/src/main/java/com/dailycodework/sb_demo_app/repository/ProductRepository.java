package com.dailycodework.sb_demo_app.repository;
import com.dailycodework.sb_demo_app.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long>
{
}
