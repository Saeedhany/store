package com.saeed.store.service.impl;
import com.saeed.store.dtos.*;import com.saeed.store.exception.*;import com.saeed.store.model.*;import com.saeed.store.repository.*;import com.saeed.store.service.IProductService;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.List;
@Service @RequiredArgsConstructor @Transactional(readOnly=true)
public class ProductServiceImpl implements IProductService {
 private final ProductRepository repository;private final CategoryRepository categories;private final SupplierRepository suppliers;
 public List<ProductDto> findAll(){return repository.findAll().stream().map(this::dto).toList();}
 public ProductDto findById(Long id){return dto(get(id));}
 @Transactional public ProductDto create(CreateProductRequest r){if(repository.existsByNameIgnoreCase(r.name()))throw new DuplicateResourceException("product name already exists");return dto(repository.save(new Product(r.name(),r.price(),r.stock(),category(r.categoryId()),supplier(r.supplierId()))));}
 @Transactional public ProductDto update(Long id,CreateProductRequest r){Product p=get(id);if(repository.existsByNameIgnoreCaseAndIdNot(r.name(),id))throw new DuplicateResourceException("product name already exists");long old=p.getPrice(),next=r.price();if(next*2<old||next>old*2)throw new BusinessRuleException("price cannot increase or decrease by more than 50% in one update");p.setName(r.name());p.setPrice(r.price());p.setStock(r.stock());p.setCategory(category(r.categoryId()));p.setSupplier(supplier(r.supplierId()));return dto(p);}
 @Transactional public void delete(Long id){repository.delete(get(id));}
 @Transactional public ProductDto sell(Long id,QuantityRequest r){Product p=get(id);if(r.quantity()>p.getStock())throw new BusinessRuleException("cannot sell "+r.quantity()+" units; only "+p.getStock()+" are available");p.setStock(p.getStock()-r.quantity());return dto(p);}
 @Transactional public ProductDto restock(Long id,QuantityRequest r){Product p=get(id);p.setStock(Math.addExact(p.getStock(),r.quantity()));return dto(p);}
 private Product get(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("product "+id+" not found"));}
 private Category category(Long id){return categories.findById(id).orElseThrow(()->new ResourceNotFoundException("category "+id+" not found"));}
 private Supplier supplier(Long id){return suppliers.findById(id).orElseThrow(()->new ResourceNotFoundException("supplier "+id+" not found"));}
 private ProductDto dto(Product p){return new ProductDto(p.getId(),p.getName(),p.getPrice(),p.getStock(),p.getCategory().getId(),p.getCategory().getName(),p.getSupplier().getId(),p.getSupplier().getName());}
}