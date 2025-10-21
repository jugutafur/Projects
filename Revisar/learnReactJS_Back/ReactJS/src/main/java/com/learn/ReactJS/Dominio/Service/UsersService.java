package com.learn.ReactJS.Dominio.Service;

import com.learn.ReactJS.Dominio.Repository.UsersRepository;
import com.learn.ReactJS.Dominio.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;

    public List<Users> getAllUser(){
        return usersRepository.getAllUser();
    }

    public Optional<Users> getUser(int idUser){
        return usersRepository.getUser(idUser);
    }

    public Users SaveUser(Users users){
        return usersRepository.saveUser(users);
    }

    public boolean deleteUser(int idUser){
        return getUser(idUser).map(users -> {
            usersRepository.deleteUser(idUser);
            return true;
        }).orElse(false);
    }
}
