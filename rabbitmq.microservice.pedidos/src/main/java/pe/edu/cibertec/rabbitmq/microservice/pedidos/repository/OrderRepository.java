/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.cibertec.rabbitmq.microservice.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.rabbitmq.microservice.pedidos.model.Order;

/**
 *
 * @author SUITE
 */
public interface OrderRepository extends JpaRepository<Order, Long>{
    
}
