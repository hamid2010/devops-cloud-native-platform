package com.devopsplatform.userservice.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    public List<Map<String, Object>> getUsers() {
        return List.of(
                Map.of(
                        "id", 1,
                        "name", "DevOps Demo User",
                        "email", "demo@devops.local"
                )
        );
    }
}