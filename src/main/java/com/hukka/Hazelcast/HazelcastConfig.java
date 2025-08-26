package com.hukka.Hazelcast;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HazelcastConfig {

    @Bean
    public IMap<String, String> map(HazelcastInstance instance) {
        return instance.getMap("map");
    }
}
