package com.food.order.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.food.order.exception.FoodOrderNotFoundException;
import com.food.order.model.FoodOrder;

@Service
public class FoodOrderService{
    List<FoodOrder> foodOrders = new ArrayList<>(List.of(
            new FoodOrder(101, "Suresh", "Chicken Biryani", 2, 500.0),
            new FoodOrder(102, "Ravi", "Pizza", 1, 350.0),
            new FoodOrder(103, "Kumar", "Burger", 3, 450.0)
    ));

    public List<FoodOrder> getAllOrders(){
        if (foodOrders.isEmpty()){
            throw new FoodOrderNotFoundException("No Food Orders Available");
        }
        return foodOrders;
    }

    public FoodOrder getOrderById(int orderId){
        return foodOrders.stream()
                .filter(foodOrder -> foodOrder.getOrderId() == orderId)
                .findFirst()
                .orElseThrow(() ->new FoodOrderNotFoundException("Food Order ID Not Found : " + orderId));
    }

    public FoodOrder addOrder(FoodOrder foodOrder){
        boolean orderExists = foodOrders.stream()
                .anyMatch(order -> order.getOrderId().equals(foodOrder.getOrderId()));
        if (orderExists){
            throw new IllegalArgumentException("Food Order ID Already Exists : " + foodOrder.getOrderId());
        }
        foodOrders.add(foodOrder);
        return foodOrder;
    }

    public FoodOrder updateOrder(int orderId, FoodOrder updatedFoodOrder){
        FoodOrder existingFoodOrder = getOrderById(orderId);
        existingFoodOrder.setCustomerName(updatedFoodOrder.getCustomerName());
        existingFoodOrder.setFoodItem(updatedFoodOrder.getFoodItem());
        existingFoodOrder.setQuantity(updatedFoodOrder.getQuantity());
        existingFoodOrder.setPrice(updatedFoodOrder.getPrice());
        return existingFoodOrder;
    }

    public FoodOrder patchOrder(int orderId, FoodOrder updatedFoodOrder){
        FoodOrder existingFoodOrder = getOrderById(orderId);
        if (updatedFoodOrder.getCustomerName() != null){
            existingFoodOrder.setCustomerName(updatedFoodOrder.getCustomerName());
        }
        if (updatedFoodOrder.getFoodItem() != null){
            existingFoodOrder.setFoodItem(updatedFoodOrder.getFoodItem());
        }
        if (updatedFoodOrder.getQuantity() != null){
            existingFoodOrder.setQuantity(updatedFoodOrder.getQuantity());
        }
        if (updatedFoodOrder.getPrice() != null){
            existingFoodOrder.setPrice(updatedFoodOrder.getPrice());
        }
        return existingFoodOrder;
    }

    public String deleteOrder(int orderId){
        FoodOrder existingFoodOrder = getOrderById(orderId);
        foodOrders.remove(existingFoodOrder);
        return "Food Order Deleted Successfully";
    }

}