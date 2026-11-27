package com.sky.mapper;

import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface OrdersMapper {
    /**
     * 插入订单信息
     *
     * @param orders
     */

    void insert(Orders orders);

}
