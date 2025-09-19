package com.Rishabh.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Ref;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ShiftReport {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

     private LocalDateTime shiftStart;
     private LocalDateTime shiftEnd;
     private Double totalSales;
     private Double totalRefunds;
     private Double netSale;
     private int totalOrders;

     @ManyToOne
     private User cashier;

     @ManyToOne
     @JoinColumn(name = "branch_id")
     private Branch branch;

     @Transient
     private List<PaymentSummary> paymentSummaries;

     @OneToMany(cascade = CascadeType.ALL)
     private List<Product>topSellingProduct;


     @OneToMany(cascade = CascadeType.ALL)
     private List<Order> recentOrder;

     @OneToMany(mappedBy = "shiftReport" , cascade = CascadeType.ALL)
     private List<Refund>refunds;
}
