package org.semennikov;

import org.semennikov.config.MainConfig;
import org.semennikov.model.User;
import org.semennikov.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(MainConfig.class);
        UserService userService = context.getBean(UserService.class);

        System.out.println("=== Создание пользователей ===");
        User user1 = userService.createUser("Михаил");
        User user2 = userService.createUser("Иван");
        User user3 = userService.createUser("Андрей");

        System.out.println("Создан: " + user1);
        System.out.println("Создан: " + user2);
        System.out.println("Создан: " + user3);

        System.out.println("\n=== Получение всех пользователей ===");
        userService.getAllUsers().forEach(System.out::println);

        System.out.println("\n=== Получение пользователья по ID ===");
        userService.getUserById(user2.getId())
                .ifPresentOrElse(
                        user -> System.out.println("Найден пользователь: " + user),
                        () -> System.out.println("Пользователь не найден")
                );

        System.out.println("\n=== Обновление пользователя ===");
        Optional<User> updatedUser = userService.updateUser(user1.getId(), "МИХАИЛ");
        updatedUser.ifPresentOrElse(
                user -> System.out.println("Обновленный пользователь: " + user),
                () -> System.out.println("Не найден пользователь для обновления")
        );

        System.out.println("\n=== Получение всех пользователей ===");
        userService.getAllUsers().forEach(System.out::println);

        System.out.println("\n=== Удаление пользователя ===");
        boolean deleted = userService.deleteUser(user3.getId());
        System.out.println("Пользователь удален? - " + deleted);

        System.out.println("\n=== Попытка получить удаленного пользователя ===");
        userService.getUserById(user3.getId())
                .ifPresentOrElse(
                        user -> System.out.println("Проблема!!!: Найден удаленный пользователь: " + user),
                        () -> System.out.println("Польватель успешно удален")
                );
    }
}
