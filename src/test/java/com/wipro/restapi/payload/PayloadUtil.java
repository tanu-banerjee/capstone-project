package com.wipro.restapi.payload;

import java.util.HashMap;
import java.util.Map;

public class PayloadUtil {
    public static Map<String, Object> createUserPayloadMap(String name, String job) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("job", job);
        return payload;
    }
}
