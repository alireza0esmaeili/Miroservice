package com.ir.model.product;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@Setter
@SuperBuilder
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private String id;

    private String name;

    private BigDecimal amount;

    private BigDecimal unitPrice;
}
