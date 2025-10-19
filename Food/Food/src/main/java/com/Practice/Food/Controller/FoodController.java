package com.Practice.Food.Controller;

import com.Practice.Food.Entity.FoodEntity;
import com.Practice.Food.Feign.CustomerEntityVO;
import com.Practice.Food.Feign.FoodFeign;
import com.Practice.Food.Repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/food")
@CrossOrigin
public class FoodController {
    @Autowired
    FoodRepository foodRepository;

    @Autowired
    FoodFeign foodFeign;

    @GetMapping
    public String greet(@RequestParam(value="name",required = false,defaultValue="Everyone") String name){
        return "Hello "+name+" Welcome to the Food Service";
    }
    @PostMapping
    public FoodEntity createFood(@RequestBody FoodEntity foodEntity){
        return foodRepository.save(foodEntity);
    }
    @GetMapping("/getAll")
    public List<FoodEntity> getAll(){
        return foodRepository.findAll();
    }
//    @GetMapping("getByName/{name}")
//    public Optional<FoodEntity> getByName(@PathVariable("name") String s){
//        return foodRepository.getByName(s);
//    }
    @GetMapping("/getById/{id}")
    public Optional<FoodEntity> getById(@PathVariable("id") String id){
        return foodRepository.findById(id);
    }
    @PutMapping
    public String update(@RequestBody FoodEntity foodEntity){
        foodRepository.save(foodEntity);
        return "Data has been saved for ID="+foodEntity.getFoodId();
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") String id){
        if(foodRepository.existsById(id)){
            foodRepository.deleteById(id);
            return "Your Record has been deleted for ID="+id;
        }
        else{
            return "Your Record is not Found";
        }
    }

    @GetMapping("/getCustomerByFood/{id}")
    public List<CustomerEntityVO> getCustomerByFoodId(@PathVariable("id") String foodId){
        return foodFeign.getByFood(foodId);
    }
}
