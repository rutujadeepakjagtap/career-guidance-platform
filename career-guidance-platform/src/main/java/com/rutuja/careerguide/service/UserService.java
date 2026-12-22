package com.rutuja.careerguide.service;

import com.rutuja.careerguide.dto.request.UserLoginRequest;
import com.rutuja.careerguide.dto.request.UserRegistrationRequest;
import com.rutuja.careerguide.dto.response.UserResponse;
import com.rutuja.careerguide.entity.Role;
import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.exception.DuplicateResourceException;
import com.rutuja.careerguide.exception.ResourceNotFoundException;
import com.rutuja.careerguide.exception.ServiceException;
import com.rutuja.careerguide.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(rollbackFor = ServiceException.class)
    public UserResponse registerUser(UserRegistrationRequest request) {

        validateEmail(request.getEmail());

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        return toResponse(userRepository.save(user));
    }

    @Transactional(rollbackFor = ServiceException.class)
    public UserResponse updateUser(Long id, UserRegistrationRequest request) {

        User user = getUserById(id);

        if (StringUtils.hasText(request.getFullName())) {
            user.setFullName(request.getFullName());
        }

        if (StringUtils.hasText(request.getEmail())
                && !request.getEmail().equals(user.getEmail())) {

            validateEmail(request.getEmail());
            user.setEmail(request.getEmail());
        }

        if (StringUtils.hasText(request.getPassword())) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }

        return toResponse(userRepository.save(user));
    }

    @Transactional(rollbackFor =ServiceException.class)
    public void deleteUser(Long id){

        if(!userRepository.existsById(id)){
            throw new ResourceNotFoundException("User not found with id : " + id);
        }

        userRepository.deleteById(id);
    }

    public UserResponse login(UserLoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email : " + request.getEmail()));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new ResourceNotFoundException("Invalid password");
        }

        return toResponse(user);
    }

    public UserResponse findUserByEmail(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email : " + email));

        return toResponse(user);
    }

    public List<UserResponse> getAllUsers(){

        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public long getStudentCount(){
        return userRepository.countByRole(Role.STUDENT);
    }

    public long getCounsellorCount(){
        return userRepository.countByRole(Role.COUNSELLOR);
    }

    public long getAdminCount(){
        return userRepository.countByRole(Role.ADMIN);
    }

    private void validateEmail(String email){

        if(userRepository.existsByEmail(email)){
            throw new DuplicateResourceException(
                    "Email already registered : " + email);
        }
    }

    private User getUserById(Long id){

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + id));
    }

    private UserResponse toResponse(User user){

        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
    // ================= OLD METHODS FOR HOMECONTROLLER =================

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResourceNotFoundException("Invalid password");
        }

        return user;
    }
}
