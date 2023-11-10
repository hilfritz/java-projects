package com.kafka.producerexample.service;
import com.kafka.producerexample.MLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;
@Service
public class KafkaMessagePublisher {
    public static final String TOPIC_NAME = "my_topic_1";
    @Autowired
    private KafkaTemplate<String,Object> template;
    public void sendMessageToTopic(String message){
        //template.send(TOPIC_NAME, message);
        //BELOW IS ASYNCRONOUS, SENDS THE MESSAGE THEN WAIT FOR THE REPLY
        CompletableFuture<SendResult<String, Object>> send = template.send(TOPIC_NAME, message);
        send.whenComplete((result, ex)->{
            int partition = result.getRecordMetadata().partition();
            if (ex == null) {
                //SUCCESS
                MLog.logi(String.format("Sent message=[%s] with offset=[%s]",message, result.getRecordMetadata().offset()));
            }else{
                //FAILURE
                MLog.loge(String.format("Unable to send message=[%s] due to : %s", message, ex.getMessage()));
            }
        });
    }
}
