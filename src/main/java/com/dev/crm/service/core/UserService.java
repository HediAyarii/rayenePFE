package com.dev.crm.service.core;

import com.dev.crm.domain.user.Role;
import com.dev.crm.domain.user.User;
import com.dev.crm.exception.NotFoundException;
import com.dev.crm.mapper.UserMapper;
import com.dev.crm.model.request.user.CreateClientRequest;
import com.dev.crm.model.request.user.UpdateClientRequest;
import com.dev.crm.repository.UserRepository;
import com.dev.crm.service.mailing.EmailSenderService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final EmailSenderService emailSenderService;

    public User createClient(CreateClientRequest request) {
        User user = userMapper.createClientRequestToUser(request);
        User userCreated = userRepository.save(user);
        try {
            emailSenderService.sendClientAccountCreationEmail(request.getEmail(), request.getPassword());
        } catch (MessagingException | UnsupportedEncodingException ex) {
            throw new RuntimeException("Failed to send email to new client", ex);
        }
        return userCreated;
    }

    public User updateClient(Long id, UpdateClientRequest request) {
        User user = getUserById(id);
        userMapper.updateClientRequestToUser(request, user);
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getAllUsersByRole(Role role) {
        return userRepository.findAllByRole(role);
    }

} 