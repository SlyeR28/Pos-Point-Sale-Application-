package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.OrderDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.OrderService;
import com.Rishabh.domain.OrderStatus;
import com.Rishabh.domain.PaymentType;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order")
public class OrderController {


    private final OrderService orderService;


    @PostMapping("/add")
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto) throws Exception {
        OrderDto order = this.orderService.createOrder(orderDto);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrderById(@PathVariable Long id) throws Exception {
        OrderDto order = this.orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<OrderDto>> getOrderByBranchId(@PathVariable Long branchId,
                                                       @RequestParam(required = false)Long customerId,
                                                       @RequestParam(required = false) Long cashierId,
                                                       @RequestParam(required = false)PaymentType paymentType,
                                                       @RequestParam(required = false)OrderStatus status) throws Exception {
        List<OrderDto> orderByBranch = this.orderService.getOrderByBranch(branchId, customerId, cashierId, paymentType, status);
        return ResponseEntity.ok(orderByBranch);
    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<List<OrderDto>> getOrderByCashierId(@PathVariable Long cashierId) throws Exception {
        List<OrderDto> orderByCashier = this.orderService.getOrderByCashier(cashierId);
        return ResponseEntity.ok(orderByCashier);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteOrder(@PathVariable Long id) throws Exception {
        ApiResponse response = new ApiResponse();
        response.setMessage("order deleted successfully");
        this.orderService.deleteOrder(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/today/{branchId}")
    public ResponseEntity<List<OrderDto>> getTodayOrderBranch(@PathVariable Long branchId) throws Exception {
        List<OrderDto> todayOrdersByBranch = this.orderService.getTodayOrdersByBranch(branchId);
        return ResponseEntity.ok(todayOrdersByBranch);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderDto>> getOrderByCustomerId(@PathVariable Long customerId) throws Exception{
        List<OrderDto> orderByCustomerId = this.orderService.getOrderByCustomerId(customerId);
        return ResponseEntity.ok(orderByCustomerId);
    }
    @GetMapping("top5/{branchId}")
    public ResponseEntity<List<OrderDto>> getTop5RecentOrder(@PathVariable Long branchId) throws Exception {
        List<OrderDto> top5RecentOrdersByBranchId = this.orderService.getTop5RecentOrdersByBranchId(branchId);
        return ResponseEntity.ok(top5RecentOrdersByBranchId);
    }


}
