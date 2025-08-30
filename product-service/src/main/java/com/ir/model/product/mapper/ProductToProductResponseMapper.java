package com.ir.model.product.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.product.Product;
import com.ir.model.product.dto.response.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductToProductResponseMapper extends BaseMapper<Product, ProductResponse> {

    @Override
    ProductResponse map(Product source);
}
