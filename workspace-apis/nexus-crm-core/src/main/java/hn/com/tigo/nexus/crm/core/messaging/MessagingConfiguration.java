package hn.com.tigo.nexus.crm.core.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import hn.com.tigo.nexus.common.utils.CommonConstants;

/**
 * MessagingConfiguration.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 09:48:37 AM 2019
 */
@Configuration
@PropertySource("classpath:application.properties")
public class MessagingConfiguration {

	/**
	 * Connection factory.
	 *
	 * @return the connection factory
	 */
	@Bean
	public ConnectionFactory connectionFactory(Environment env) {
		CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
		connectionFactory.setAddresses(env.getRequiredProperty("spring.rabbitmq.host"));
		connectionFactory.setUsername(env.getRequiredProperty("spring.rabbitmq.username"));
		connectionFactory.setPassword(env.getRequiredProperty("spring.rabbitmq.password"));
		return connectionFactory;
	}

	/**
	 * Exchange.
	 *
	 * @return the topic exchange
	 */
	@Bean
	public TopicExchange exchange() {
		return new TopicExchange(CommonConstants.EXCHANGE);
	}

	/**
	 * Queue.
	 *
	 * @return the queue
	 */
	@Bean
	public Queue queue() {
		return new Queue(CommonConstants.QUEUE, true, false, false);
	}

	/**
	 * Binding.
	 *
	 * @return the binding
	 */
	@Bean
	public Binding binding() {
		return BindingBuilder.bind(queue()).to(exchange()).with(CommonConstants.ROUTING_KEY);
	}

	/**
	 * Rabbit template.
	 *
	 * @return the rabbit template
	 */
	@Bean
	public RabbitTemplate rabbitTemplate(Environment env) {
		final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory(env));
		rabbitTemplate.setMessageConverter(jsonMessageConverter());
		return rabbitTemplate;
	}

	/**
	 * Json message converter.
	 *
	 * @return the message converter
	 */
	@Bean
	public MessageConverter jsonMessageConverter() {
		return new Jackson2JsonMessageConverter();
	}

}
