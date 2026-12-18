package org.soroth.procuctapi.features.auth;

import org.soroth.procuctapi.features.auth.dto.RegisterRequest;
import org.soroth.procuctapi.features.auth.dto.RegisterResponse;
import org.soroth.procuctapi.features.user.dto.UserResponse;
import org.soroth.procuctapi.features.auth.dto.UserUpdateRequest;

public interface AuthService {
    // register the new user
    RegisterResponse register(RegisterRequest request);
    UserResponse updateUser(String keycloakId, UserUpdateRequest request);
    void forgotPassword(String email);

}
