package com.stu.springboot_sharding_jdbc.controller;

import com.stu.springboot_sharding_jdbc.entity.Order;
import com.stu.springboot_sharding_jdbc.mapper.OrderMapper;

import javax.annotation.Resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Resource
    private OrderMapper orderMapper;

    @GetMapping("/add")
    public String addOrder(Long orderId, Integer userId) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setUserId(userId);
        order.setStatus("SUCCESS");
        System.out.println(order.toString());
        orderMapper.insert(order);
        return "插入成功，OrderID: " + orderId;
    }
}