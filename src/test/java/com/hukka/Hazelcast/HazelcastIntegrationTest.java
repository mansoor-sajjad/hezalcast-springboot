package com.hukka.Hazelcast;


import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
public class HazelcastIntegrationTest {

    @Autowired
    private HazelcastInstance hazelcastInstance;

    @Test
    public void testPutAndGetFromMap() {
        IMap<String, String> map = hazelcastInstance.getMap("testMap");
        map.put("key", "value");

        String result = map.get("key");
        assertEquals("value", result);
    }
}

