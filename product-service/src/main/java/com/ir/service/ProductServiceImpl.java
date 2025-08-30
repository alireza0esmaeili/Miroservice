package com.ir.service;

import com.ir.exception.ProductAlreadyExistException;
import com.ir.exception.ProductNotFoundException;
import com.ir.model.common.CustomPage;
import com.ir.model.product.Product;
import com.ir.model.product.dto.request.ProductCreateRequest;
import com.ir.model.product.dto.request.ProductPagingRequest;
import com.ir.model.product.dto.request.ProductUpdateRequest;
import com.ir.model.product.entity.ProductEntity;
import com.ir.model.product.mapper.ListProductEntityToListProductMapper;
import com.ir.model.product.mapper.ProductCreateRequestToProductEntityMapper;
import com.ir.model.product.mapper.ProductEntityToProductMapper;
import com.ir.model.product.mapper.ProductUpdateRequestToProductEntityMapper;
import com.ir.repository.ProductRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{


    private final ProductRepository productRepository;

    private final ProductCreateRequestToProductEntityMapper productCreateRequestToProductEntityMapper;

    private final ProductEntityToProductMapper productEntityToProductMapper;

    private final ProductUpdateRequestToProductEntityMapper productUpdateRequestToProductEntityMapper;

    private final ListProductEntityToListProductMapper listProductEntityToListProductMapper;


    @Override
    public Product createProduct(ProductCreateRequest request) {

        checkProductNameUniqueness(request.getName());
        ProductEntity productEntity = productCreateRequestToProductEntityMapper.mapForSaving(request);
        productRepository.save(productEntity);
        Product product = productEntityToProductMapper.map(productEntity);
        return product;
    }

    @Override
    public Product updateProductById(String productId, ProductUpdateRequest request) {

        ProductEntity productEntity = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(""));

        checkProductNameUniqueness(request.getName());
        productUpdateRequestToProductEntityMapper.mapForUpdating(productEntity, request);
        productRepository.save(productEntity);

        Product product = productEntityToProductMapper.map(productEntity);
        return product;
    }

    @Override
    public void deleteProductById(String productId) {

        ProductEntity productEntity = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(""));
        productRepository.delete(productEntity);
    }

    @Override
    public Product getProductById(String productId) {

        ProductEntity productEntity = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(""));
        return productEntityToProductMapper.map(productEntity);
    }

    @Override
    public CustomPage<Product> getProducts(ProductPagingRequest request) {


        Specification<ProductEntity> spec = (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (request.getMinUnitPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("unitPrice"), request.getMinUnitPrice()));
            }

            if (request.getMaxUnitPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("unitPrice"), request.getMaxUnitPrice()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<ProductEntity> productEntityPage = productRepository.findAll(spec, request.toPageable());

        if (productEntityPage.getContent().isEmpty()) throw new ProductNotFoundException("Couldn't find any product");

        List<Product> productDomainModels = listProductEntityToListProductMapper.toProductList(productEntityPage.getContent());

        return CustomPage.of(productDomainModels, productEntityPage);
    }


    private void checkProductNameUniqueness(String name){

        if (productRepository.existsByName(name)) throw new ProductAlreadyExistException("There is another product with given name: " + name);
    }

}
