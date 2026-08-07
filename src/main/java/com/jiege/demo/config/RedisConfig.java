package com.jiege.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

        @Bean
        public RedisTemplate<String,Object> redisTemplate(
                RedisConnectionFactory factory
        ){

            RedisTemplate<String,Object> template =
                    new RedisTemplate<>();
            StringRedisSerializer stringSerializer =
                    new StringRedisSerializer();
            template.setConnectionFactory(factory);
            // JSON序列化
            Jackson2JsonRedisSerializer<Object> jsonSerializer =
                    new Jackson2JsonRedisSerializer<>(Object.class);
            GenericJackson2JsonRedisSerializer genericJackson2JsonRedisSerializer =
                    new GenericJackson2JsonRedisSerializer();
            // key序列化
            template.setKeySerializer(stringSerializer);
            template.setHashKeySerializer(stringSerializer);


            // value序列化
            template.setValueSerializer(genericJackson2JsonRedisSerializer);

            template.setValueSerializer(jsonSerializer);
            template.setHashValueSerializer(jsonSerializer);

            return template;

        }

}