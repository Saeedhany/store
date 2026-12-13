package com.saeed.store.service;
import com.saeed.store.dtos.*;import java.util.List;
public interface ICategoryService {List<CategoryDto> findAll();CategoryDto findById(Long id);CategoryDto create(CreateCategoryRequest r);CategoryDto update(Long id,CreateCategoryRequest r);void delete(Long id);List<ProductDto> findProducts(Long id);}