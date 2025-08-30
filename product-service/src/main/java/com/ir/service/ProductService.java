package com.ir.service;

import com.ir.model.common.CustomPage;
import com.ir.model.product.Product;
import com.ir.model.product.dto.request.ProductCreateRequest;
import com.ir.model.product.dto.request.ProductPagingRequest;
import com.ir.model.product.dto.request.ProductUpdateRequest;

public interface ProductService {

    Product createProduct(ProductCreateRequest request);

    Product updateProductById(String productId, ProductUpdateRequest request);

    void deleteProductById(String productId);

    Product getProductById(String productId);

    CustomPage<Product> getProducts(ProductPagingRequest request);
}
