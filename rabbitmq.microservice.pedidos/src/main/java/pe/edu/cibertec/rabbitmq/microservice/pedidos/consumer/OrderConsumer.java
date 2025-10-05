/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.cibertec.rabbitmq.microservice.pedidos.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.rabbitmq.microservice.pedidos.model.Order;
import pe.edu.cibertec.rabbitmq.microservice.pedidos.repository.OrderRepository;

/**
 *
 * @author SUITE
 */
@Service
public class OrderConsumer {
    //si existiera el orderService entonces llamar a esa clase
    @Autowired
    private OrderRepository orderRepository; 
    
    @RabbitListener(queues = "${app.queue.name:usuariosQueue}")
    public void receiveUserEvent(String email){
        //En vez de enviar un correo, guardaré el dato en la BD de orders_db
        Order pedido = new Order();
        pedido.setDescripcion("Bienvenida para usuario con email: " + email);
        orderRepository.save(pedido);
        System.out.println("Pedido guardado a partir del evento: " + email);
    }
    
}
