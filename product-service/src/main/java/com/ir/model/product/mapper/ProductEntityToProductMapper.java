package com.ir.model.product.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.product.Product;
import com.ir.model.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductEntityToProductMapper extends BaseMapper<ProductEntity, Product> {

    @Override
    Product map(ProductEntity source);

}
