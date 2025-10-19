package com.sudipta.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient("FOOD-SERVICE")
public interface CustomerFeign {

    @GetMapping("/food/getById/{id}")
    public Optional<FoodEntityVO> getById(@PathVariable("id") String id);

}
