package com.example.consumer.config;

import com.example.consumer.dto.BulkEnvelope;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.Map;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConsumerFactory<String, BulkEnvelope> consumerFactory(KafkaProperties props) {
        Map<String, Object> cfg = props.buildConsumerProperties();
        cfg.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);

        JsonDeserializer<BulkEnvelope> value = new JsonDeserializer<>(BulkEnvelope.class);
        value.addTrustedPackages("*");
        value.setUseTypeHeaders(false); // producer isn't sending type headers

        return new DefaultKafkaConsumerFactory<>(
                cfg,
                new StringDeserializer(),
                value
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, BulkEnvelope> kafkaListenerContainerFactory(
            ConsumerFactory<String, BulkEnvelope> cf) {
        var f = new ConcurrentKafkaListenerContainerFactory<String, BulkEnvelope>();
        f.setConsumerFactory(cf);
        f.setConcurrency(3);
        return f;
    }
}
