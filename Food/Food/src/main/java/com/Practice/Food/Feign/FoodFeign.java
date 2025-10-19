package com.Practice.Food.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient("CUSTOMER-SERVICE")
public interface FoodFeign {

    @GetMapping("/customer/getByFood/{FoodId}")
    List<CustomerEntityVO> getByFood(@PathVariable("FoodId") String foodId);
}
