package com.intrasupport.service;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.dto.user.UserCreateRequest;
import com.intrasupport.dto.user.UserResponse;
import com.intrasupport.dto.user.UserUpdateRequest;
import com.intrasupport.entity.User;
import com.intrasupport.exception.BadRequestException;
import com.intrasupport.exception.ResourceNotFoundException;
import com.intrasupport.mapper.UserMapper;
import com.intrasupport.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/** FR/EN: Contient la logique metier. / Contains business logic. */
@Service
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(userMapper::toResponse).toList();
    }

    public UserResponse findById(Long id) { return userMapper.toResponse(getUserEntity(id)); }

    public UserResponse create(UserCreateRequest request) {
        if (userRepository.existsByEmail(request.email())) throw new BadRequestException("Email already exists");
        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        return userMapper.toResponse(userRepository.save(user));
    }

    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = getUserEntity(id);
        if (!user.getEmail().equals(request.email()) && userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setRole(request.role());
        return userMapper.toResponse(userRepository.save(user));
    }

    public void delete(Long id) { userRepository.delete(getUserEntity(id)); }

    public User getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id=" + id));
    }
}
