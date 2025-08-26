package net.javaguides.springboot_rabbitmq.controller;

import net.javaguides.springboot_rabbitmq.dto.User;
import net.javaguides.springboot_rabbitmq.publisher.RabbitMQJsonProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class JsonMessageController {
    private RabbitMQJsonProducer producer;

    public JsonMessageController(RabbitMQJsonProducer producer) {
        this.producer = producer;
    }
    @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMedssage(@RequestBody User user)
    {
        producer.jsonSendMessage(user);
        return ResponseEntity.ok("json message sent to rabbit mq....");
    }

}
