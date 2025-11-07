package ru.netology.Controller;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import ru.netology.Profile.Profile;

import java.util.Arrays;

@RestController
@RequestMapping("/api/site-bff")
public class Controller {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/user/{userId}")
    public Profile getUserProfile(@PathVariable Long userId) {
        User user = restTemplate.getForObject("http://localhost:8081/api/users/" + userId, User.class);
        Order[] orders = restTemplate.getForObject("http://localhost:8082/api/orders/by-user/" + userId, Order[].class);
        Profile profile = new Profile();
        profile.setUser(user);
        profile.setOrders(Arrays.asList(orders));
        return profile;
    }
}
