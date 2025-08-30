package com.ir.model.product.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.product.Product;
import com.ir.model.product.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductToProductEntity extends BaseMapper<Product, ProductEntity> {

    @Override
    ProductEntity map(Product source);
}
