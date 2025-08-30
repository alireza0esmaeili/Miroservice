package com.ir.model.product.dto.response;

import jakarta.persistence.Column;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private String id;

    private String name;

    private BigDecimal amount;

    private BigDecimal unitPrice;

}
