package com.test_modul4.service;

import com.test_modul4.entity.Product;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface IProductService   {
    Page<Product> findAll(String name, Double price, Integer typeId, Pageable pageable);
    void save(Product product);
    void deleteIds(List<Integer> ids);
}
