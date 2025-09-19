package com.Rishabh.Repository;

import com.Rishabh.Entity.Order;
import com.Rishabh.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);
    List<Order> findByBranchId(Long branchId);
    List<Order> findByCashierId(Long cashierId);
    List<Order> findByBranch_IdAndCreatedAtBetween(Long branchId , LocalDateTime from , LocalDateTime end);
    List<Order> findByCashierAndCreatedAtBetween(User cashier , LocalDateTime from , LocalDateTime to);
    List<Order> findTop5ByBranchIdOrderByCreatedAtDesc(Long branchId);
}
