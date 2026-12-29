package com.saalif.wtn;
            import org.apache.kafka.clients.admin.NewTopic;
            import org.springframework.context.annotation.*;
            import org.springframework.kafka.config.TopicBuilder;
            @Configuration
            public class KafkaTopics{
              @Bean public NewTopic studentEvents(){return TopicBuilder.name("student-events").partitions(1).replicas(1).build();}
            }
