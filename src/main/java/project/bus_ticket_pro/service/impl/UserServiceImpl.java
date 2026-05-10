package project.bus_ticket_pro.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.bus_ticket_pro.model.dto.RegisterDTO;
import project.bus_ticket_pro.model.dto.UserProfileDTO;
import project.bus_ticket_pro.model.entity.Role;
import project.bus_ticket_pro.model.entity.User;
import project.bus_ticket_pro.model.entity.UserProfile;
import project.bus_ticket_pro.repository.UserProfileRepository;
import project.bus_ticket_pro.repository.UserRepository;
import project.bus_ticket_pro.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void register(RegisterDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username đã tồn tại");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new RuntimeException("Mật khẩu xác nhận không khớp");
        }

        // Create user with hashed password
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.PASSENGER);
        userRepository.save(user);

        // Create profile
        UserProfile profile = new UserProfile();
        profile.setFullName(dto.getFullName());
        profile.setPhone(dto.getPhone());
        profile.setEmail(dto.getEmail());
        profile.setUser(user);
        userProfileRepository.save(profile);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
    }

    @Override
    public UserProfileDTO getProfile(Long userId) {
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ"));
        UserProfileDTO dto = new UserProfileDTO();
        dto.setFullName(profile.getFullName());
        dto.setPhone(profile.getPhone());
        dto.setEmail(profile.getEmail());
        dto.setAddress(profile.getAddress());
        return dto;
    }

    @Override
    @Transactional
    public void updateProfile(Long userId, UserProfileDTO dto) {
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ"));
        profile.setFullName(dto.getFullName());
        profile.setPhone(dto.getPhone());
        profile.setEmail(dto.getEmail());
        profile.setAddress(dto.getAddress());
        userProfileRepository.save(profile);
    }
}
