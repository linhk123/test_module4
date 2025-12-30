package com.test_modul4.service;

import com.test_modul4.entity.Product;
import com.test_modul4.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService implements IProductService {

    @Autowired
    private IProductRepository repo;
    @Override
    public Page<Product> findAll(String name, Double price, Integer typeId, Pageable pageable) {
        return repo.search(name, price, typeId, (org.springframework.data.domain.Pageable) pageable);
    }

    @Override
    public void save(Product product) {
        repo.save(product);
    }

    @Override
    public void deleteIds(List<Integer> ids) {
        repo.deleteAllById(ids);
    }
}
