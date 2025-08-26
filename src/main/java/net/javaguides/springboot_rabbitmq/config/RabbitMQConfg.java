package net.javaguides.springboot_rabbitmq.config;


import com.rabbitmq.client.AMQP;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.BindingFactoryBean;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;


public class RabbitMQConfg {
    @Value("${rabbitmq.queue.name")
    private  String queue;
    @Value("${rabbitmq.queue.jsonname")
    private  String jsonqueue;

    @Value("${rabbitmq.exchange.name}")
    private  String exchange;

    @Value("${rabbitmq.routing.key}")
    private  String routingKey;
    @Value("${rabbitmq.routing.json.key}")
    private  String jsonroutingKey;

    @Bean
    public Queue queue()
    {
        return new Queue(queue);
    }
    @Bean
    public Queue jsonqueue()
    {
        return new Queue(jsonqueue);
    }
    @Bean
    public TopicExchange exchange()
    {
        return new TopicExchange(exchange);
    }
    @Bean
    public Binding binding()
    {
        return   BindingBuilder.bind(queue())
                .to(exchange())
                .with(routingKey);
    }
    @Bean
    public Binding jsonbinding()
    {
        return   BindingBuilder.bind(jsonqueue())
                .to(exchange())
                .with(jsonroutingKey);
    }
    @Bean
  public MessageConverter converter()
  {
      return new Jackson2JsonMessageConverter();
  }
  @Bean
  public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory)
  {
      RabbitTemplate rabbitTemplate=new RabbitTemplate(connectionFactory);
      rabbitTemplate.setMessageConverter(converter());
      return  rabbitTemplate;
  }







}
