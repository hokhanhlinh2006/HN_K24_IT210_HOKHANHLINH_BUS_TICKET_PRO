package project.bus_ticket_pro.service;

import project.bus_ticket_pro.model.dto.RegisterDTO;
import project.bus_ticket_pro.model.dto.UserProfileDTO;
import project.bus_ticket_pro.model.entity.User;

public interface UserService {
    void register(RegisterDTO dto);
    User findByUsername(String username);
    UserProfileDTO getProfile(Long userId);
    void updateProfile(Long userId, UserProfileDTO dto);
}
