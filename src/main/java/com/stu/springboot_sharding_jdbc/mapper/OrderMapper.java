package com.stu.springboot_sharding_jdbc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stu.springboot_sharding_jdbc.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}