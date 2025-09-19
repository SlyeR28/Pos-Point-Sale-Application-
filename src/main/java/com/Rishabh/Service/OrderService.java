package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.OrderDto;
import com.Rishabh.domain.OrderStatus;
import com.Rishabh.domain.PaymentType;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderDto orderDto) throws Exception;
    OrderDto getOrderById(Long id) throws Exception;
    List<OrderDto> getOrderByBranch(Long branchId ,
                                    Long customerId,
                                    Long cashierId,
                                    PaymentType paymentType,
                                    OrderStatus status)  throws Exception;
    List<OrderDto> getOrderByCashier(Long cashierId) throws Exception;
    void deleteOrder(Long id) throws Exception;
    List<OrderDto> getTodayOrdersByBranch(Long branchId) throws Exception;
    List<OrderDto> getOrderByCustomerId( Long customerId) throws Exception;
    List<OrderDto> getTop5RecentOrdersByBranchId(Long branchId) throws Exception;
}
