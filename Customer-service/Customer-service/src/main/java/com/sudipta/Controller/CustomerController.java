package com.sudipta.Controller;

import com.sudipta.Entity.CustomerEntity;
import com.sudipta.Feign.CustomerFeign;
import com.sudipta.Feign.FoodEntityVO;
import com.sudipta.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@RestController
@RequestMapping("/customer")
@CrossOrigin
public class CustomerController {

    private static final Logger log = Logger.getLogger(CustomerController.class.getName());
    @Autowired
    CustomerRepository repository;

    @Autowired
    CustomerFeign customerFeign;
    @GetMapping
    public String greet(@RequestParam("name") String name){
        return "Welcome to Customer Service "+ name;
    }
    @PostMapping
    public String addCustomer(@RequestBody CustomerEntity customerEntity){
        repository.save(customerEntity);
        log.info("Your Data has been saved "+ customerEntity.getName());
        return "Your Data has been saved "+ customerEntity.getName();
    }
    @GetMapping("/getAll")
    public List<CustomerEntity> getAll(){
        return repository.findAll();
    }
    @GetMapping("/getById/{id}")
    public Optional<CustomerEntity> getById(@PathVariable("id")  Integer id){
        if(!repository.existsById(id)){
            log.info("No Records Found for this ID: "+id);
        }
        return repository.findById(id);
    }
    @GetMapping("/getByFood/{FoodId}")
    public List<CustomerEntity> getByFood(@PathVariable("FoodId") String foodId){
        return repository.getCustomerByFoodId(foodId);
    }
    @GetMapping("/getByName/{name}")
    public List<CustomerEntity> getByName(@PathVariable("name") String name){
        return repository.getCustomerByName(name);
    }
    @PutMapping
    public String UpdateDetails(@RequestBody CustomerEntity entity){
        repository.save(entity);
        log.info("Record has been updated !!");
        return "Record has been updated !!";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Integer id){

        if(repository.existsById(id)){
            repository.deleteById(id);
            log.info("Record has been deleted for ID= "+ id);
            return "Record has been deleted for ID= "+ id;
        }
        else{
            log.info("Record not Found for ID= "+id);
            return "Record not Found for ID= "+id;
        }
    }

    @GetMapping("/getCustomerWithFood/byFoodId/{foodId}")
    public List<Object> getCustomerWithFoodByFoodId(@PathVariable("foodId") String id) {
        List<Object> response = new ArrayList<>();
        List<CustomerEntity> customers = repository.getCustomerByFoodId(id);
        Optional<FoodEntityVO> food = customerFeign.getById(id);

        response.add(customers);

        if (food.isPresent()) {
            response.add(food.get());
        } else {
            response.add("Food not found for ID: " + id);
            log.info("Food not found for ID: " + id);
        }

        return response;
    }

    @GetMapping("/getCustomerWithFood/byCustomerId/{customerId}")
    public List<Object> getCustomerWithFoodByCustomerId(@PathVariable("customerId") Integer id){

        List<Object> response=new ArrayList<>();
        Optional<CustomerEntity> customerEntity=repository.findById(id);
        if(customerEntity.isPresent()){
            String foodId=customerEntity.get().getFoodId();
            Optional<FoodEntityVO> food = customerFeign.getById(foodId);
            if(food.isPresent()){
                response.add(customerEntity);
                response.add(food);
            }
        }
        return response;
    }



}
