package com.codewithlei.vendora.common.validation;

import com.codewithlei.vendora.seller.exception.InvalidSellerStatusException;
import com.codewithlei.vendora.users.UserEntity;
import com.codewithlei.vendora.users.UserRepository;
import com.codewithlei.vendora.users.enums.Role;
import com.codewithlei.vendora.users.exception.UserAlreadyExistException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserValidation {
    private final UserRepository userRepository;


    public void validateUser(String email){
        if(userRepository.existsByEmail(email)){
            throw new UserAlreadyExistException();
        }
    }
    public void validateRole(UserEntity user , Role role){
        if(user.getRole() != role){
            throw new InvalidSellerStatusException("Only approved seller can view seller products.");
        }
    }
}
