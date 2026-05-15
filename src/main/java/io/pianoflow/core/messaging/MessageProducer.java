package io.pianoflow.core.messaging;

import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
	
	private final RabbitTemplate rabbitTemplate;
	private final String QUEUE_NAME = "transcription_queue";
	
	public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
	
	public void sendMessage(UUID projectId,String filePath) {
		// Construct a simple message
        String message = String.format("{\"projectId\": \"%s\", \"filePath\": \"%s\"}", 
                                        projectId, filePath);
        
        //CONSOLE PRINTABLE MESSAGE
        System.out.println(" [x] Sending message to RabbitMQ: " + message);
        
        // Push to the queue
        rabbitTemplate.convertAndSend(QUEUE_NAME, message);
	}
	
}