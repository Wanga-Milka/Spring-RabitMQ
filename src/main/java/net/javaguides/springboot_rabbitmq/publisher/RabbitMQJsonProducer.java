package net.javaguides.springboot_rabbitmq.publisher;

import net.javaguides.springboot_rabbitmq.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonProducer {
    private static final Logger LOGGER= LoggerFactory.getLogger(RabbitMQJsonProducer.class);
    @Value("${rabbitmq.exchange.name}")
    private  String exchange;

    @Value("${rabbitmq.routing.json.key}")
    private  String jsonroutingKey;
    private RabbitTemplate rabbitTemplate;

    public RabbitMQJsonProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    public void jsonSendMessage(User user)
    {
        LOGGER.info(String.format("User details sent is -> %s",user));
        rabbitTemplate.convertAndSend(exchange,jsonroutingKey,user.toString());
    }


}
