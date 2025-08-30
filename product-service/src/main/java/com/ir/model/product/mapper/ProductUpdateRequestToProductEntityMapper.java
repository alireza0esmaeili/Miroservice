package com.ir.model.product.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.product.dto.request.ProductUpdateRequest;
import com.ir.model.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductUpdateRequestToProductEntityMapper extends BaseMapper<ProductUpdateRequest, ProductEntity> {


    @Named("mapForUpdating")
    default void mapForUpdating(ProductEntity productEntityToBeUpdate, ProductUpdateRequest request){

        productEntityToBeUpdate.setName(request.getName());
        productEntityToBeUpdate.setAmount(request.getAmount());
        productEntityToBeUpdate.setUnitPrice(request.getUnitPrice());

    }
}
