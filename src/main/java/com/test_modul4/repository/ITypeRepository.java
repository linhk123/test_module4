package com.test_modul4.repository;

import com.test_modul4.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITypeRepository extends JpaRepository<Type, Integer> {
    // JpaRepository đã cung cấp sẵn findAll(), save(), delete()...
}
