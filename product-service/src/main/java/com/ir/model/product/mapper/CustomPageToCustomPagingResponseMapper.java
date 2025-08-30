package com.ir.model.product.mapper;

import com.ir.model.common.CustomPage;
import com.ir.model.common.dto.response.CustomPagingResponse;
import com.ir.model.product.Product;
import com.ir.model.product.dto.response.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CustomPageToCustomPagingResponseMapper {

    ProductToProductResponseMapper productToProductResponseMapper = Mappers.getMapper(ProductToProductResponseMapper.class);


    default CustomPagingResponse<ProductResponse> toPagingResponse(CustomPage<Product> productPage){

        if(productPage == null) return null;

        return CustomPagingResponse.<ProductResponse>builder()
                .content(toProductResponseList(productPage.getContent()))
                .totalElementCount(productPage.getTotalElementCount())
                .totalPageCount(productPage.getTotalPageCount())
                .pageNumber(productPage.getPageNumber())
                .pageSize(productPage.getPageSize())
                .build();
    }

    default List<ProductResponse> toProductResponseList(List<Product> products){

        if(products == null) return null;

        return products.stream()
                .map(productToProductResponseMapper::map)
                .collect(Collectors.toList());
    }

}
