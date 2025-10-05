/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.cibertec.rabbitmq.microservice.usuarios.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author SUITE
 */
@Configuration
public class RabbitConfig {
    
    @Value("${app.queue.name:usuariosQueue}")
    private String queueName;
    
    @Bean
    public Queue queue(){
        return new Queue(queueName, true);
    }
}
