package com.fitness.rest;

import com.fitness.dto.UserDataDTO;
import com.fitness.responseobject.ResponseObject;
import com.fitness.service.UserDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserDataController {

    @Autowired
    private UserDataService userDataService;

    // Create or update user
    @PostMapping
    public ResponseObject<UserDataDTO> saveUser(@RequestBody UserDataDTO dto) {
        return new ResponseObject<>("success", "User saved successfully",
                userDataService.saveUser(dto));
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseObject<UserDataDTO> getUserById(@PathVariable Integer id) throws Exception {
        return new ResponseObject<>("success", "User fetched successfully",
                userDataService.getUserById(id));
    }

    // Get all users
    @GetMapping
    public ResponseObject<List<UserDataDTO>> getAllUsers() {
        return new ResponseObject<>("success", "Users fetched successfully",
                userDataService.getAllUsers());
    }

    // Delete user by ID
    @DeleteMapping("/{id}")
    public ResponseObject<String> deleteUser(@PathVariable Integer id) throws Exception {
        userDataService.deleteUser(id);
        return new ResponseObject<>("success", "User deleted successfully", "Deleted ID: " + id);
    }
}
