package com.learn.ReactJS.Dominio.Repository;

import com.learn.ReactJS.Dominio.Users;

import java.util.List;
import java.util.Optional;

public interface UsersRepository {
    List<Users> getAllUser();
    Optional<Users> getUser(int id);
    Users saveUser(Users users);
    void deleteUser(int idUser);
}
