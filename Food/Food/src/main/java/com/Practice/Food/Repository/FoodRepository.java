package com.Practice.Food.Repository;

import com.Practice.Food.Entity.FoodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface FoodRepository extends JpaRepository<FoodEntity, String> {
}
