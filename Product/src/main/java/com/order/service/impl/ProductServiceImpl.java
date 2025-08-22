package com.order.service.impl;

import com.order.dto.ProductRequestDto;
import com.order.dto.ProductResponseDto;
import com.order.mapper.ProductMapper;
import com.order.model.Product;
import com.order.model.ProductEvent;
import com.order.model.ProductStatus;
import com.order.repository.ProductRepository;
import com.order.service.IProductService;
import com.order.service.ProductProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final MongoTemplate mongoTemplate;
    private final ProductProducer productProducer;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper, MongoTemplate mongoTemplate, ProductProducer productProducer) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.mongoTemplate = mongoTemplate;
        this.productProducer = productProducer;
    }
    public Long generateLongIdFromUUID() {
        UUID uuid = UUID.randomUUID();
        long id = uuid.getMostSignificantBits();
        return id;
    }
    @Override
    public ProductResponseDto insertProduct(ProductRequestDto productRequestDto) {
        Product product = productMapper.toEntity(productRequestDto);
        product.setProductId(generateLongIdFromUUID());
        productRepository.insert(product);
        productRepository.save(product);

        ProductEvent productEvent = new ProductEvent();
        productEvent.setProductId(product.getProductId());
        productEvent.setQuantity(product.getQuantity());
        if (product.getQuantity() == 0){
            productEvent.setProductStatus(ProductStatus.INACTIVE);
        }
        else {
            productEvent.setProductStatus(ProductStatus.ACTIVE);
        }
        log.info("product Id su geldi", productEvent.getProductId());
        productProducer.sendEventProductToStock(productEvent);
        ProductResponseDto productResponseDto  = productMapper.toDto(product);
        log.info("Bağlandı productResponseDto={} ", productResponseDto);
        return productResponseDto;
    }

    @Override
    public ProductResponseDto findById(String id) {
        Product product = getById(id);
        ProductResponseDto productResponseDto = productMapper.toDto(product);
        return productResponseDto;
    }
    @Override
    public List<ProductResponseDto> findByNameWithTemplate(String name) {
        Query query = new Query();
        query.addCriteria(Criteria.where("name").regex(name,"i"));
        List<Product> product = mongoTemplate.find(query,Product.class);
        return product.stream().map(productMapper::toDto).toList();
    }
    @Override
    public List<ProductResponseDto> findByName(String name) {
        List<Product> product = productRepository.findByName(name);
        return product.stream().map(productMapper::toDto).toList();
    }

    @Override
    public List<ProductResponseDto> findAll() {
        List<Product> products = productRepository.findAll();
        log.info("findAll kısmına bağlandı....");
        return products.stream().map(productMapper::toDto).toList();
    }

    @Override
    public ProductResponseDto updateProduct(String id, ProductRequestDto productRequestDto) {
        Product product = getById(id);
        product.setName(productRequestDto.getName());
        product.setDescription(productRequestDto.getDescription());
        product.setPrice(productRequestDto.getPrice());
        Product newProduct = productRepository.save(product);
        ProductResponseDto productResponseDto = productMapper.toDto(newProduct);
        return productResponseDto;
    }

    @Override
    public void deleteById(String id) {
        getById(id);
        productRepository.deleteById(id);

    }
    private Product getById(String id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product Not Found")
        );
        return product;
    }
}

