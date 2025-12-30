package com.springboot.message.Kspringstream;

//import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerListner {

	
	//@KafkaListener(groupId = "myGroup", topics = "topic1" )
	public void processMessage(String content) {
		
		System.out.println(content);
	}
}
