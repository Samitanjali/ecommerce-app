package com.online.ecommerce_app.repository;

import com.online.ecommerce_app.entity.User;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {
    @Override
    @NullMarked
    List<User> findAll();
}
