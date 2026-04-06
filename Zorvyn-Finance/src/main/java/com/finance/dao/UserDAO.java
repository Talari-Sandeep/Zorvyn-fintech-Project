package com.finance.dao;

import com.finance.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserDAO {

    User save(User user);

    List<User> findAll();

    Optional<User> findByEmailIgnoreCase(String email);
}