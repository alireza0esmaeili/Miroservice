package com.ir.controller;

import com.ir.model.common.CustomPage;
import com.ir.model.common.dto.response.CustomPagingResponse;
import com.ir.model.common.dto.response.CustomResponse;
import com.ir.model.product.Product;
import com.ir.model.product.dto.request.ProductCreateRequest;
import com.ir.model.product.dto.request.ProductPagingRequest;
import com.ir.model.product.dto.request.ProductUpdateRequest;
import com.ir.model.product.dto.response.ProductResponse;
import com.ir.model.product.mapper.CustomPageToCustomPagingResponseMapper;
import com.ir.model.product.mapper.ProductToProductResponseMapper;
import com.ir.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Validated
public class ProductController {


    private final ProductService productService;

    private final ProductToProductResponseMapper productToProductResponseMapper;

    private final CustomPageToCustomPagingResponseMapper customPageToCustomPagingResponseMapper;


    @PostMapping("/create")
    @PreAuthorize("hasAuthority('ADMIN')")
    public CustomResponse<Product> create(@RequestBody ProductCreateRequest request){

        Product product = productService.createProduct(request);
        return CustomResponse.successOf(product);
    }

    @PutMapping("/update/{id}")
    public CustomResponse<Product> update(@PathVariable String id, @RequestBody ProductUpdateRequest request){

        Product product = productService.updateProductById(id, request);
        return CustomResponse.successOf(product);
    }


    @GetMapping("/{id}")
    public CustomResponse<Product> getProductById(@PathVariable String id){

        Product product = productService.getProductById(id);
        return CustomResponse.successOf(product);
    }

    @GetMapping("/delete/{id}")
    public CustomResponse<String> deleteProductById(@PathVariable String id){

        productService.deleteProductById(id);
        return CustomResponse.successOf("product deleted successfully");
    }


    @GetMapping
    public CustomResponse<CustomPagingResponse<ProductResponse>> getProducts(@RequestBody ProductPagingRequest request){

        CustomPage<Product> productPage = productService.getProducts(request);
        CustomPagingResponse<ProductResponse> productPagingResponse = customPageToCustomPagingResponseMapper.toPagingResponse(productPage);
        return CustomResponse.successOf(productPagingResponse);
    }


}
