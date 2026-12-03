package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.GoodsSalesDTO;
import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface OrderMapper {
    /**
     * 插入订单信息
     *
     * @param orders
     */

    void insert(Orders orders);

    /**
     * 分页查询订单数据
     * @param ordersPageQueryDTO
     * @return
     */
    Page<Orders> pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 根据id查询订单
     * @param id
     * @return
     */
    @Select("select * from orders where id = #{id}")
    Orders getById(Long id);

    /**
     * 修改订单信息
     * @param orders
     */
    void update(Orders orders);

    /**
     * 根据状态查询订单数量
     * @param status
     * @return
     */
    @Select("select count(*) from orders where status = #{status}")
    Integer countByStatus(Integer status);

    /**
     * 根据状态和订单时间查询订单
     * @param pendingPayment
     * @param timeoutThreshold
     * @return
     */
    @Select("select * from orders where status = #{pendingPayment} and order_time < #{timeoutThreshold}")
    List<Orders> getByStatusAndOrderTimeLT(Integer pendingPayment, LocalDateTime timeoutThreshold);

    /**
     * 根据条件查询订单的营业额
     * @param map
     * @return
     */
    Double sumTurnover(Map map);


    /**
     * 根据日期范围查询订单数量
     * @param map
     * @return
     */
    Integer countByDateRange(Map map);

    /**
     * 查询Top10商品销售数据
     * @param beginTime
     * @param endTime
     * @return
     */
    List<GoodsSalesDTO> getTop10(LocalDateTime beginTime, LocalDateTime endTime);
}
