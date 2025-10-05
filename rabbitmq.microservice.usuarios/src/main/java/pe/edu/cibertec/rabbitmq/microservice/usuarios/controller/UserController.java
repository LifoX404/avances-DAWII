/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.cibertec.rabbitmq.microservice.usuarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.cibertec.rabbitmq.microservice.usuarios.model.User;
import pe.edu.cibertec.rabbitmq.microservice.usuarios.producer.UserProducer;
import pe.edu.cibertec.rabbitmq.microservice.usuarios.repository.UserRepository;

/**
 *
 * @author SUITE
 */
@RestController
@RequestMapping("/usuarios")
public class UserController {
    //@Autowired
    //private UserRepository userRepository;
    
    //@Autowired
    //private UserProducer userProducer;
    
    private final UserRepository userRepository;
    private final UserProducer userProducer;
    
    public UserController(UserRepository userRepository, UserProducer userProducer){
        this.userRepository = userRepository;
        this.userProducer = userProducer;
    }
    
    @PostMapping
    public User createUser(@RequestBody User user){
        User saved = userRepository.save(user);
        
        //Comunicar la creación del usuario hacia el MessageQueue
        userProducer.sendUserEvent(saved);
        
        return saved;
    }
}
