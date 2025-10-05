package pe.edu.cibertec.rabbitmq.microservice.usuarios.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.rabbitmq.microservice.usuarios.model.User;

@Service
public class UserProducer {
    //@Autowired
    //private RabbitTemplate rabbitTemplate;
    
    private final RabbitTemplate rabbitTemplate;
    
    @Value("${app.queue.name:usuariosQueue}")
    private String queueName;
    
    public UserProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }
    
    public void sendUserEvent(User user){
        rabbitTemplate.convertAndSend(queueName, user.getEmail());
    }
}