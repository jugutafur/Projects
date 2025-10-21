package com.learn.ReactJS.Persistencia.Mapper;

import com.learn.ReactJS.Dominio.Users;
import com.learn.ReactJS.Persistencia.Entity.Usuarios;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuariosMapper {

    @Mappings({
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "identificacion", target = "identification"),
            @Mapping(source = "correo", target = "email"),
            @Mapping(source = "clave", target = "password")
    })
    Users toUsers(Usuarios usuarios);
    List<Users> toListUsers(List<Usuarios> usuarios);

    @InheritInverseConfiguration
    Usuarios toUsuarios(Users users);
}
