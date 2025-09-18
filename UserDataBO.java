package com.fitness.bo;

import com.fitness.dto.UserDataDTO;
import com.fitness.entity.UserData;
import org.springframework.stereotype.Component;

@Component
public class UserDataBO {

    // Convert Entity → DTO
    public UserDataDTO convertToDTO(UserData user) {
        UserDataDTO dto = new UserDataDTO();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setAge(user.getAge());
        dto.setContact(user.getContact());
        dto.setGenderId(user.getGenderId());
        dto.setHeightCm(user.getHeightCm());
        dto.setWeightKg(user.getWeightKg());
        return dto;
    }

    // Convert DTO → Entity
    public UserData convertToEntity(UserDataDTO dto) {
        UserData user = new UserData();
        user.setUserId(dto.getUserId());
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setContact(dto.getContact());
        user.setGenderId(dto.getGenderId());
        user.setHeightCm(dto.getHeightCm());
        user.setWeightKg(dto.getWeightKg());
        return user;
    }
}
