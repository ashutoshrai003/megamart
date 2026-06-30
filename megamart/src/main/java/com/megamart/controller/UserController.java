
package com.megamart.controller;

import com.megamart.dto.UserDTO;
import com.megamart.payload.ApiResponse;
import com.megamart.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse>
    getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "User fetched successfully!",
                        true,
                        userService.getUserById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse>
    updateUser(
            @PathVariable Long id,
            @RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "User updated successfully!",
                        true,
                        userService.updateUser(
                                id, userDTO)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    deleteUser(
            @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "User deleted successfully!",
                        true));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse>
    getUserByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "User fetched successfully!",
                        true,
                        userService.getUserByEmail(
                                email)));
    }
}