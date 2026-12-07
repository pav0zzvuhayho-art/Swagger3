package vn.iotstar.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.ProductRepository;

@Service
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override public List<Product> findAll() { return productRepository.findAll(); }
    @Override public Page<Product> findAll(Pageable pageable) { return productRepository.findAll(pageable); }
    @Override public Optional<Product> findById(Long id) { return productRepository.findById(id); }
    @Override public Optional<Product> findByProductName(String name) { return productRepository.findByProductName(name); }
    @Override public Optional<Product> findByCreateDate(Date createDate) { return productRepository.findByCreateDate(createDate); }
    @Override public <S extends Product> S save(S entity) { return productRepository.save(entity); }
    @Override public void delete(Product entity) { productRepository.delete(entity); }
    @Override public void deleteById(Long id) { productRepository.deleteById(id); }
}