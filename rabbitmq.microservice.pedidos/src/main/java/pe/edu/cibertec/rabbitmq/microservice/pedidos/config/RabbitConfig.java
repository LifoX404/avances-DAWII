
package pe.edu.cibertec.rabbitmq.microservice.pedidos.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    
    @Value("${app.queue.name:usuariosQueue}")
    private String queueName;
    
    @Bean
    public Queue queue(){
        return new Queue(queueName, true);
    }
}
