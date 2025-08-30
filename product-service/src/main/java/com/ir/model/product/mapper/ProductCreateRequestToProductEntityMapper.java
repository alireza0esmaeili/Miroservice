package com.ir.model.product.mapper;


import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.product.Product;
import com.ir.model.product.dto.request.ProductCreateRequest;
import com.ir.model.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductCreateRequestToProductEntityMapper extends BaseMapper<ProductCreateRequest, ProductEntity> {


    @Named("mapForSaving")
    default ProductEntity mapForSaving(ProductCreateRequest request){

        return ProductEntity.builder()
                .name(request.getName())
                .amount(request.getAmount())
                .unitPrice(request.getUnitPrice())
                .build();
    }

}
