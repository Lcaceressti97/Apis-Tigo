package hn.com.tigo.nexus.crm.core.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * MessageSender.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 09:48:25 AM 2019
 */
@Component
public class MessageSender {

	/** Attribute that determine rabbitTemplate. */
	@Autowired
	private RabbitTemplate rabbitTemplate;

	/**
	 * Send message.
	 *
	 * @param exchange   the exchange
	 * @param routingKey the routing key
	 * @param object     the object
	 * @throws JsonProcessingException the json processing exception
	 */
	public void sendMessage(final String exchange, final String routingKey, final Object object)
			throws JsonProcessingException {
		rabbitTemplate.convertAndSend(exchange, routingKey, object);
	}

}
