package com.saeed.store.service;
import com.saeed.store.dtos.*;import java.util.List;
public interface IProductService {List<ProductDto> findAll();ProductDto findById(Long id);ProductDto create(CreateProductRequest r);ProductDto update(Long id,CreateProductRequest r);void delete(Long id);ProductDto sell(Long id,QuantityRequest r);ProductDto restock(Long id,QuantityRequest r);}