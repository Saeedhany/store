package com.saeed.store.service;
import com.saeed.store.dtos.*;import java.util.List;
public interface ISupplierService {List<SupplierDto> findAll();SupplierDto findById(Long id);SupplierDto create(CreateSupplierRequest r);SupplierDto update(Long id,CreateSupplierRequest r);void delete(Long id);List<ProductDto> findProducts(Long id);}