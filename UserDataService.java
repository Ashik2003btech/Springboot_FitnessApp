package com.fitness.service;

import com.fitness.bo.UserDataBO;
import com.fitness.dto.UserDataDTO;
import com.fitness.entity.UserData;
import com.fitness.repository.UserDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDataService {

    @Autowired
    private UserDataRepository userDataRepository;

    @Autowired
    private UserDataBO userDataBO;

    // Create or update a user
    public UserDataDTO saveUser(UserDataDTO dto) {
        UserData user = userDataBO.convertToEntity(dto);
        UserData saved = userDataRepository.save(user);
        return userDataBO.convertToDTO(saved);
    }

    // Get user by ID
    public UserDataDTO getUserById(Integer id) throws Exception {
        UserData user = userDataRepository.findById(id)
                .orElseThrow(() -> new Exception("User not found with id: " + id));
        return userDataBO.convertToDTO(user);
    }

    // Get all users
    public List<UserDataDTO> getAllUsers() {
        return userDataRepository.findAll()
                .stream()
                .map(userDataBO::convertToDTO)
                .collect(Collectors.toList());
    }

    // Delete user by ID
    public void deleteUser(Integer id) throws Exception {
        UserData user = userDataRepository.findById(id)
                .orElseThrow(() -> new Exception("User not found with id: " + id));
        userDataRepository.delete(user);
    }
}
