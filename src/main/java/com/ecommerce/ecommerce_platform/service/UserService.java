package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.UserException;
import com.ecommerce.ecommerce_platform.model.User;

public interface UserService {

    public User findUserById(Long userId) throws UserException;

    public User findUserProfileByJwt(String jwt) throws UserException;
}
