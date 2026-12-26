package com.talvix.userservice.controller;

import com.talvix.userservice.dto.UserResponse;
import com.talvix.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /*
    * Get user profile
    * X-user-Id - requesting user (from gateway)
    * userId in path (requested user)
    */
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserProfile(
            @PathVariable String userId,
            @RequestHeader("X-User-Id") String requestingUserId) {

        log.info("Get profile: {} requested by : {}", userId, requestingUserId);
        return ResponseEntity.ok(
                userService.getUserProfile(userId));
    }

    /**
     * Update own profile
     * User can only update there own profile
     * @param userId
     * @param requestingUserId
     * @return
     */
    @PutMapping("/{userId}/profile")
    public ResponseEntity<UserResponse> updateProfile(
            @PathVariable String userId,
            @RequestHeader("X-User-Id") String requestingUserId) {

        if(!userId.equals(requestingUserId)) {
            return ResponseEntity.status(403).build();
        }

        return ResponseEntity.ok(
                userService.updateProfile(userId, requestingUserId));
    }

    /**
     * Send connection request
     * Requester Id comes from X-User-Id header - already validated
     * @param targetUserId
     * @param requestingUserId
     * @return
     */
    @PostMapping("/{targetUserId}/connect")
    public ResponseEntity<String> sendConnectionRequest(
            @PathVariable String targetUserId,
            @RequestHeader("X-User-Id") String requestingUserId) {
        return ResponseEntity.ok(
                userService.sendConnectionRequest(targetUserId, requestingUserId));
    }

    // Pending - pending connections endpoint

    @PutMapping("/connection/{connectionId}/accept")
    public ResponseEntity<String> acceptConnection(
            @PathVariable String connectionId,
            @RequestHeader("X-User-Id") String requestingUserId) {

        return ResponseEntity.ok(
                userService.acceptConnectionRequest(connectionId));
    }

    @GetMapping("/{userId}/connections")
    public ResponseEntity<List<UserResponse>> getConnection(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                userService.getConnections(userId));
    }

}
