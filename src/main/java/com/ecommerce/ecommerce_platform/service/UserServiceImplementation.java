package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.config.JwtProvider;
import com.ecommerce.ecommerce_platform.exception.UserException;
import com.ecommerce.ecommerce_platform.model.User;
import com.ecommerce.ecommerce_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService{

    private UserRepository userRepository;
    private JwtProvider jwtProvider;

    @Override
    public User findUserById(Long userId) throws UserException {
        Optional<User> user = userRepository.findById(userId);
        if(user.isPresent()){
            return user.get();
        }
        throw new UserException("User not found with id "+userId);
    }

    @Override
    public User findUserProfileByJwt(String jwt) throws UserException {
        String email = jwtProvider.getEmailFromToken(jwt);
        User user = userRepository.findByEmail(email);
        if(user==null){
            throw new UserException("user not found email "+email);
        }
        return user;
    }
}
