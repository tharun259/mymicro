package com.example.auth_service.service;

import com.example.auth_service.config.PasswordConfig;
import com.example.auth_service.dto.request.AdminRegisterRequestDTO;
import com.example.auth_service.dto.request.LoginRequestDTO;
import com.example.auth_service.dto.request.UserRegisterRequestDTO;
import com.example.auth_service.dto.response.AuthResponseDTO;
import com.example.auth_service.entity.AuthAdmin;
import com.example.auth_service.entity.AuthUser;
import com.example.auth_service.exception.InvalidCredentialsException;
import com.example.auth_service.respositories.AuthAdminRepository;
import com.example.auth_service.respositories.AuthUserRepository;
import com.example.auth_service.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthUserRepository authUserRepository;
    private final AuthAdminRepository authAdminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    AuthServiceImpl(AuthUserRepository authUserRepository,AuthAdminRepository authAdminRepository,PasswordEncoder passwordEncoder,JwtUtil jwtUtil){
        this.authAdminRepository=authAdminRepository;
        this.authUserRepository=authUserRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil=jwtUtil;
    }
    @Override
    public AuthResponseDTO login(LoginRequestDTO dto) {

        if("USER".equalsIgnoreCase(dto.getLoginType())){
            AuthUser user=authUserRepository.findByUsername(dto.getUsername()).orElseThrow(()->
                    new InvalidCredentialsException("Invalid user credentials"));
            if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
                throw new InvalidCredentialsException("Invalid user credentails");
            }
            String token=jwtUtil.generateToken(user.getUsername(),"USER");
            return new AuthResponseDTO(token,"USER");
        }

        if ("ADMIN".equalsIgnoreCase(dto.getLoginType())) {

            AuthAdmin admin = authAdminRepository.findByUsername(dto.getUsername())
                    .orElseThrow(() -> new InvalidCredentialsException("Invalid admin credentials"));

            if (!passwordEncoder.matches(dto.getPassword(), admin.getPassword())) {
                throw new InvalidCredentialsException("Invalid admin credentials");
            }

            String token = jwtUtil.generateToken(admin.getUsername(), "ADMIN");
            return new AuthResponseDTO(token, "ADMIN");
        }

        return null;
    }

    @Override
    public void registerUser(UserRegisterRequestDTO dto) {
        if (authUserRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        AuthUser user = new AuthUser();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        authUserRepository.save(user);
    }

    @Override
    public void registerAdmin(AdminRegisterRequestDTO dto) {

        if (authAdminRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Admin already exists");
        }

        AuthAdmin admin = new AuthAdmin();
        admin.setUsername(dto.getUsername());
        admin.setPassword(passwordEncoder.encode(dto.getPassword()));

        authAdminRepository.save(admin);
    }
}
