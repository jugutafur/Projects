package com.learn.ReactJS.Persistencia;

import com.learn.ReactJS.Dominio.Repository.UsersRepository;
import com.learn.ReactJS.Dominio.Users;
import com.learn.ReactJS.Persistencia.Entity.Usuarios;
import com.learn.ReactJS.Persistencia.Mapper.UsuariosMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.learn.ReactJS.Persistencia.CRUD.UsuariosCRUDRepositorio;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuariosRepositorio implements UsersRepository {

    @Autowired
    private UsuariosCRUDRepositorio usuariosCRUDRepository;

    @Autowired
    private UsuariosMapper usuariosMapper;

    @Override
    public List<Users> getAllUser() {
        List<Usuarios> listUsusarios = (List<Usuarios>) usuariosCRUDRepository.findAll();
        return usuariosMapper.toListUsers(listUsusarios);
    }

    @Override
    public Optional<Users> getUser(int idUser) {
        return usuariosCRUDRepository.findById(idUser).map(
                usuarios -> usuariosMapper.toUsers(usuarios));
    }

    @Override
    public Users saveUser(Users users) {
        Usuarios usuario = usuariosMapper.toUsuarios(users);
        return usuariosMapper.toUsers(usuariosCRUDRepository.save(usuario));
    }

    @Override
    public void deleteUser(int idUser) {
        usuariosCRUDRepository.deleteById(idUser);
    }
}
