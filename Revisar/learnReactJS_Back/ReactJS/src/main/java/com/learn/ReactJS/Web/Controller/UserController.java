package com.learn.ReactJS.Web.Controller;

import com.learn.ReactJS.Dominio.Service.UsersService;
import com.learn.ReactJS.Dominio.Users;
import com.learn.ReactJS.crosscutting.constants.Constants;
import com.learn.ReactJS.crosscutting.constants.ResourceEndPoints;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = ResourceEndPoints.PATH_USER)
public class UserController {

    @Autowired
    public UsersService usersService;

    @GetMapping(value = ResourceEndPoints.HEALTH)
    public String health () {
        return String.format("up Collection ReactJS = %s", ResourceEndPoints.PATH_USER);
    }

    @GetMapping(value = ResourceEndPoints.GET_ALL, produces = MediaType.APPLICATION_JSON_VALUE)
    @ApiOperation("Get all User")
    @ApiResponse(code = 200, message = "Get all user")
    public ResponseEntity<List<Users>> getAllUsers(){
        return new ResponseEntity<>(usersService.getAllUser(), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<Users> getUserById(
            @ApiParam(value = "Get UserById", required = true, example = "3")
            @RequestParam(value = Constants.ID_USER) int idUserint) {
        return usersService.getUser(idUserint)
                .map(users -> new ResponseEntity<>(users, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping(value = ResourceEndPoints.SAVE)
    @ApiOperation(value = "Save user")
    public ResponseEntity<Users> saveUser(
            @RequestBody Users users
    ){
        return new ResponseEntity<> (usersService.SaveUser(users), HttpStatus.CREATED);
    }

    @DeleteMapping
    @RequestMapping(value = ResourceEndPoints.DELETE)
    public ResponseEntity deleteUser(
            @RequestParam(value = Constants.ID_USER) int userId){
        if(usersService.deleteUser(userId)){
            return new ResponseEntity(HttpStatus.OK);
        }else{
            return new ResponseEntity(HttpStatus.NOT_FOUND);
        }
    }

}
