package org.soroth.procuctapi.features.user;

import org.soroth.procuctapi.features.user.dto.CreateUserRequest;
import org.soroth.procuctapi.features.user.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(CreateUserRequest createUserRequest);
    List<UserResponse> getAllUser();
    UserResponse getUserByKeycloakId(String keycloakId);
}
