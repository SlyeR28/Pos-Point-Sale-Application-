package com.Rishabh.Service.impl;

import com.Rishabh.Entity.*;
import com.Rishabh.Payloads.dto.OrderDto;
import com.Rishabh.Repository.OrderRepo;
import com.Rishabh.Repository.ProductRepo;
import com.Rishabh.Service.OrderService;
import com.Rishabh.Service.UserService;
import com.Rishabh.domain.OrderStatus;
import com.Rishabh.domain.PaymentType;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.OrderMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderRepo orderRepo;
    private UserService userService;
    private ProductRepo productRepo;

    @Override
    public OrderDto createOrder(OrderDto orderDto) throws Exception {
       User cashier = this.userService.getCurrentUser();
        Branch branch = cashier.getBranch();
        if(branch == null){
            throw new  UserException("cashiers Branch not found");
        }
        Order order = Order.builder()
                .branch(branch)
                .cashier(cashier)
                .customer(orderDto.getCustomer())
                .paymentType(orderDto.getPaymentType())
                .build();
        List<OrderItem> orderItems = orderDto.getItems().stream().map(
                itemDto ->{
                    Product product = this.productRepo.findById(itemDto.getProductId())
                            .orElseThrow(()-> new EntityNotFoundException("product not found"));
                    return OrderItem.builder()
                            .product(product)
                            .quantity(itemDto.getQuantity())
                            .price(product.getSellingPrice()*itemDto.getQuantity())
                            .order(order)
                            .build();
                }
        ).toList();
        double total = orderItems.stream().mapToDouble(
                OrderItem::getPrice
        ).sum();
        order.setTotalAmount(total);
        order.setItemList(orderItems);

        Order savedOrder = this.orderRepo.save(order);

        return OrderMapper.toDto(savedOrder);
    }

    @Override
    public OrderDto getOrderById(Long id) throws Exception {
        Order orderId = this.orderRepo.findById(id).orElseThrow(() -> new UserException("order id not found"));
        return OrderMapper.toDto(orderId);
    }

    @Override
    public List<OrderDto> getOrderByBranch(Long branchId,
                                           Long customerId,
                                           Long cashierId,
                                           PaymentType paymentType,
                                           OrderStatus status) throws Exception {
       return this.orderRepo.findByBranchId(branchId).stream().filter(
                 order -> customerId == null || (order.getCustomer()!=null
                         && order.getCustomer().getId().equals(customerId)))
                 .filter(order -> cashierId == null || (order.getCustomer() != null
                         && order.getCashier().getId().equals(cashierId)))
                 .filter(order -> paymentType == null || (order.getPaymentType() != null
                         && order.getPaymentType()==paymentType))
                 .map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByCashier(Long cashierId) throws Exception {
         return this.orderRepo.findByCashierId(cashierId).stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(Long id) throws Exception {
        Order orderId = this.orderRepo.findById(id).orElseThrow(() -> new UserException("order id not found"));
        this.orderRepo.delete(orderId);

    }

    @Override
    public List<OrderDto> getTodayOrdersByBranch(Long branchId) throws Exception {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();
        List<Order> byBranchAndCreatedAtBetween = this.orderRepo.findByBranch_IdAndCreatedAtBetween(branchId, start, end);

        return  byBranchAndCreatedAtBetween.stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByCustomerId(Long customerId) throws Exception {
      return this.orderRepo.findByCustomerId(customerId).stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getTop5RecentOrdersByBranchId(Long branchId) throws Exception {
        return  this.orderRepo.findTop5ByBranchIdOrderByCreatedAtDesc(branchId)
                .stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }
}
