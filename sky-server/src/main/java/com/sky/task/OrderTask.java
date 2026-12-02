package com.sky.task;

import com.sky.entity.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import com.sky.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class OrderTask {
    @Autowired
    private OrderMapper orderMapper;

    /**
     * 定时处理超时订单
     */
    @Scheduled(cron = "0 0/1 * * * ?")   // 每分钟执行一次
    public void processTimeoutOrders() {
        log.info("订单超时取消任务执行...");
        LocalDateTime timeoutThreshold = LocalDateTime.now().plusMinutes(-15);

        List<Orders> timeoutOrders = orderMapper.getByStatusAndOrderTimeLT(Orders.PENDING_PAYMENT, timeoutThreshold);

        if (timeoutOrders != null && timeoutOrders.size() > 0) {
            for (Orders orders : timeoutOrders) {
                orders.setStatus(Orders.CANCELLED);
                orders.setCancelTime(LocalDateTime.now());
                orders.setCancelReason("订单超时取消");
                orderMapper.update(orders);
            }
        }
    }

    /**
     * 定时处理一直处于派送中的订单
     */
    @Scheduled(cron = "0 0 1 * * ?")   // 每天凌晨一点触发一次
    public void processDeliveryingOrders() {
        log.info("订单派送中任务执行...");
        LocalDateTime timeoutThreshold = LocalDateTime.now().plusMinutes(-60);

        List<Orders> timeoutOrders = orderMapper.getByStatusAndOrderTimeLT(Orders.DELIVERY_IN_PROGRESS, timeoutThreshold);

        if (timeoutOrders != null && timeoutOrders.size() > 0) {
            for (Orders orders : timeoutOrders) {
                orders.setStatus(Orders.COMPLETED);
                orderMapper.update(orders);
            }
        }
    }
}
