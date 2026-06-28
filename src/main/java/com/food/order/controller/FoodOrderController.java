package com.food.order.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import com.food.order.model.FoodOrder;
import com.food.order.service.FoodOrderService;

@RestController
@RequestMapping("/orders")
@Validated
public class FoodOrderController{
    private final FoodOrderService foodOrderService;

    public FoodOrderController(FoodOrderService foodOrderService){
        this.foodOrderService = foodOrderService;
    }

    @GetMapping
    public List<FoodOrder> getAllOrders(){
        return foodOrderService.getAllOrders();
    }

    @GetMapping("/{orderId}")
    public FoodOrder getOrderById(@PathVariable int orderId){
        return foodOrderService.getOrderById(orderId);
    }

    @PostMapping
    public FoodOrder addOrder(@Valid @RequestBody FoodOrder foodOrder){
        return foodOrderService.addOrder(foodOrder);
    }

    @PutMapping("/{orderId}")
    public FoodOrder updateOrder(@PathVariable int orderId, @Valid @RequestBody FoodOrder updatedFoodOrder){
        return foodOrderService.updateOrder(orderId, updatedFoodOrder);
    }

    @PatchMapping("/{orderId}")
    public FoodOrder patchOrder(@PathVariable int orderId,@RequestBody FoodOrder updatedFoodOrder){
        return foodOrderService.patchOrder(orderId, updatedFoodOrder);
    }

    @DeleteMapping("/{orderId}")
    public String deleteOrder(@PathVariable int orderId){
        return foodOrderService.deleteOrder(orderId);
    }

}