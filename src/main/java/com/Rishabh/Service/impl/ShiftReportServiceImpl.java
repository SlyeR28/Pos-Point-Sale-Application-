package com.Rishabh.Service.impl;

import com.Rishabh.Entity.*;
import com.Rishabh.Payloads.dto.ShiftReportDto;
import com.Rishabh.Repository.OrderRepo;
import com.Rishabh.Repository.RefundRepo;
import com.Rishabh.Repository.ShiftReportRepo;
import com.Rishabh.Repository.UserRepo;
import com.Rishabh.Service.ShiftReportService;
import com.Rishabh.Service.UserService;
import com.Rishabh.domain.PaymentType;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.ShiftReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShiftReportServiceImpl implements ShiftReportService {

    private final ShiftReportRepo shiftReportRepo;
    private final UserService userService;
    private final UserRepo userRepo;
    private final RefundRepo refundRepo;
    private final OrderRepo orderRepo;



    @Override
    public ShiftReportDto startShift() throws Exception {
        User cashier = this.userService.getCurrentUser();
        LocalDateTime start = LocalDateTime.now();
        LocalDateTime startOfDay = start.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime endOfDay = start.withHour(23).withMinute(59).withSecond(59);
        Optional<ShiftReport> existing = this.shiftReportRepo.findByCashierAndShiftStartBetween(cashier, startOfDay, endOfDay);

        if(existing.isPresent()){
            throw  new Exception("shift already started today");
        }
        Branch branch = cashier.getBranch();
        ShiftReport shiftReport = ShiftReport.builder()
                .cashier(cashier)
                .shiftStart(start)
                .branch(branch)
                .build();

        ShiftReport save = this.shiftReportRepo.save(shiftReport);
        return ShiftReportMapper.toDto(save);
    }

    @Override
    public ShiftReportDto endShift(Long shiftReportId, LocalDateTime end) throws Exception {
       User currentUser = this.userService.getCurrentUser();
       ShiftReport shiftReport = this.shiftReportRepo.
               findTopByCashierAndShiftEndIsNullOrderByShiftStartDesc(currentUser)
               .orElseThrow(()-> new Exception("shiftReport not found"));
       shiftReport.setShiftEnd(end);
    List<Refund> refunds = this.refundRepo.findByCashierIdAndCreatedAtBetween(
            currentUser.getId() , shiftReport.getShiftStart() , shiftReport.getShiftEnd()
    );

    double totalRefund = refunds.stream().mapToDouble(refund -> refund.getAmount()!= null?
            refund.getAmount():0.0).sum();
    List<Order>order = this.orderRepo.findByCashierAndCreatedAtBetween(currentUser, shiftReport.getShiftStart() , shiftReport.getShiftEnd());

    double totalSells = order.stream().mapToDouble(Order::getTotalAmount).sum();
    int totalOrders = order.size();
    double netSales = totalOrders - totalRefund;
    shiftReport.setTotalRefunds(totalRefund);
     shiftReport.setTotalSales(totalSells);
     shiftReport.setTotalOrders(totalOrders);
     shiftReport.setNetSale(netSales);
     shiftReport.setRecentOrder(getRecentOrders(order));
     shiftReport.setTopSellingProduct(getTopSellingProducts(order));
     shiftReport.setPaymentSummaries(getPaymentSummaries(order , totalSells));
      shiftReport.setRefunds(refunds);

      ShiftReport savedreport = this.shiftReportRepo.save(shiftReport);
      return ShiftReportMapper.toDto(savedreport);
    }


    @Override
    public ShiftReportDto getShiftReportById(Long id) throws Exception {
        ShiftReport shiftReport = this.shiftReportRepo.findById(id).orElseThrow(()-> new Exception("shiftReport not found"));
        return ShiftReportMapper.toDto(shiftReport);

    }

    @Override
    public List<ShiftReportDto> getAllShiftReport() {
        List<ShiftReport> all = this.shiftReportRepo.findAll();
        return all.stream().map(ShiftReportMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<ShiftReportDto> getShiftReportsByCashierId(Long cashierId) throws UserException {
        List<ShiftReport> byCashierId = this.shiftReportRepo.findByCashierId(cashierId);
        return byCashierId.stream().map(ShiftReportMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ShiftReportDto getCurrentShiftProgress(Long cashierId) throws Exception {
        User cashier = this.userService.getCurrentUser();
        ShiftReport shiftReport = this.shiftReportRepo.
                findTopByCashierAndShiftEndIsNullOrderByShiftStartDesc(cashier).orElseThrow(() -> new Exception("no active shift found for cashier"));
        LocalDateTime now = LocalDateTime.now();
        List<Order> orders = this.orderRepo.findByCashierAndCreatedAtBetween(cashier , shiftReport.getShiftStart() , now);
        List<Refund> refunds = this.refundRepo.findByCashierIdAndCreatedAtBetween(
                cashier.getId() , shiftReport.getShiftStart() , shiftReport.getShiftEnd()
        );

        double totalRefund = refunds.stream().mapToDouble(refund -> refund.getAmount()!= null?
                refund.getAmount():0.0).sum();
        List<Order>order = this.orderRepo.findByCashierAndCreatedAtBetween(cashier, shiftReport.getShiftStart() , shiftReport.getShiftEnd());

        double totalSells = order.stream().mapToDouble(Order::getTotalAmount).sum();
        int totalOrders = order.size();
        double netSales = totalOrders - totalRefund;
        shiftReport.setTotalRefunds(totalRefund);
        shiftReport.setTotalSales(totalSells);
        shiftReport.setTotalOrders(totalOrders);
        shiftReport.setNetSale(netSales);
        shiftReport.setRecentOrder(getRecentOrders(order));
        shiftReport.setTopSellingProduct(getTopSellingProducts(order));
        shiftReport.setPaymentSummaries(getPaymentSummaries(order , totalSells));
        shiftReport.setRefunds(refunds);

        ShiftReport savedReport = this.shiftReportRepo.save(shiftReport);
        return ShiftReportMapper.toDto(savedReport);
    }



    @Override
    public ShiftReportDto getShiftByCashierAndDate(Long cashierId , LocalDateTime date) throws Exception {
        User cashier = this.userRepo.findById(cashierId).orElseThrow(() -> new Exception("cashier not found"));
        LocalDateTime start = date.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = date.withHour(23).withMinute(59).withSecond(59);

        ShiftReport shiftReport = this.shiftReportRepo.findByCashierAndShiftStartBetween(cashier , start ,end)
                .orElseThrow(() -> new Exception("shift report not found by givn id" +cashierId));

        return ShiftReportMapper.toDto(shiftReport);
    }

    private List<PaymentSummary> getPaymentSummaries(List<Order> order, double totalSells) {
           Map<PaymentType , List<Order>> grouped = order.stream()
                   .collect(Collectors.groupingBy(order1 -> order1.getPaymentType()!= null?
                           order1.getPaymentType(): PaymentType.CASH));
           List<PaymentSummary> summaries= new ArrayList<>();
           for(Map.Entry<PaymentType , List<Order>> entry : grouped.entrySet()){
               double amount = entry.getValue().stream()
                       .mapToDouble(Order :: getTotalAmount).sum();
               int transaction = entry.getValue().size();
               double percent = (amount/totalSells)*100;

               PaymentSummary ps = new PaymentSummary();
               ps.setPaymentType(entry.getKey());
               ps.setTotalAmount(amount);
               ps.setTransactionCount(transaction);
               ps.setPercentage(percent);
               summaries.add(ps);
           }
           return summaries;
    }

    private List<Product> getTopSellingProducts(List<Order> order) {
        Map<Product ,Integer>productSalesMap = new HashMap<>();
        for(Order order1 :order){
            for(OrderItem item : order1.getItemList()){
                Product product = item.getProduct();
                productSalesMap.put(product , productSalesMap.getOrDefault(product,0)+item.getQuantity());
            }
        }
        return productSalesMap.entrySet().stream().sorted(
                (a,b)->b.getValue().compareTo(a.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private List<Order> getRecentOrders(List<Order> order) {
        return order.stream()
                .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
                .limit(5).collect(Collectors.toList());
    }
}
