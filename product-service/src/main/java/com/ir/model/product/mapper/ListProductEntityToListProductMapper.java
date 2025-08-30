package com.ir.model.product.mapper;

import com.ir.model.product.Product;
import com.ir.model.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ListProductEntityToListProductMapper {

    ProductEntityToProductMapper productEntityToProductMapper = Mappers.getMapper(ProductEntityToProductMapper.class);

    default List<Product> toProductList(List<ProductEntity> productEntities){

        if (productEntities == null) return null;

        return productEntities
                .stream()
                .map(productEntityToProductMapper::map)
                .collect(Collectors.toList());
    }

}
