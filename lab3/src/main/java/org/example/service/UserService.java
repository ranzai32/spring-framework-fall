package org.example.service;

import org.example.event.SystemNotificationEvent;
import org.example.event.UserCreatedEvent;
import org.example.event.UserUpdatedEvent;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

// таск 1 - сервис с публикацией событий
@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    public UserService(UserRepository userRepository, ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.eventPublisher = eventPublisher;
    }

    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            // таск 2 - публикация системного уведомления об ошибке
            eventPublisher.publishEvent(new SystemNotificationEvent(
                this, "ошибка создания пользователя",
                "попытка создать пользователя с существующим email: " + user.getEmail(),
                SystemNotificationEvent.NotificationType.WARNING
            ));
            throw new RuntimeException("пользователь с таким email уже существует");
        }

        User savedUser = userRepository.save(user);

        // публикуем событие создания пользователя
        eventPublisher.publishEvent(new UserCreatedEvent(this, savedUser, "новый пользователь зарегистрирован"));

        // системное уведомление об успешной регистрации
        eventPublisher.publishEvent(new SystemNotificationEvent(
            this, "новый пользователь",
            "успешно создан пользователь: " + savedUser.getName(),
            SystemNotificationEvent.NotificationType.INFO
        ));

        return savedUser;
    }

    public User updateUser(Long id, User userDetails) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("пользователь не найден"));

        User oldUser = new User(existingUser.getName(), existingUser.getEmail());
        oldUser.setId(existingUser.getId());

        existingUser.setName(userDetails.getName());
        existingUser.setEmail(userDetails.getEmail());

        User updatedUser = userRepository.save(existingUser);

        // публикуем событие обновления
        eventPublisher.publishEvent(new UserUpdatedEvent(this, updatedUser, oldUser));

        return updatedUser;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getRecentUsers() {
        return userRepository.findRecentUsers();
    }

    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
