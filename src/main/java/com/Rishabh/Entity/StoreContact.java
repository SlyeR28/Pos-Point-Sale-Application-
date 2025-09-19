package com.Rishabh.Entity;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
import lombok.*;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreContact {
    private String address;
    private String phone;
    @Email(message = "email should be valid")
    private String email;
}
