package ru.netology.Profile;

import org.apache.catalina.User;
import org.springframework.core.annotation.Order;

import java.util.List;

public class Profile {
    private User user;
    private List<Order> orders;

    public void setUser(User user) {
        this.user = user;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public User getUser() {
        return user;
    }
}
