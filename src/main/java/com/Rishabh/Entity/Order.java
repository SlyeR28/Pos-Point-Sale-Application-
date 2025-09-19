package com.Rishabh.Entity;

import com.Rishabh.domain.PaymentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Double totalAmount;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @ManyToOne
    @JoinColumn(name = "cashier_id")
    private User cashier;


    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

     @OneToMany
    private List<OrderItem> itemList;

     private PaymentType paymentType;


     @PrePersist
    protected void onCreate(){
         createdAt = LocalDateTime.now();
     }
}
