/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.cibertec.rabbitmq.microservice.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.rabbitmq.microservice.usuarios.model.User;

/**
 *
 * @author SUITE
 */
public interface UserRepository extends JpaRepository<User, Long> {
    
}
