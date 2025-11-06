package com.dailycodework.lakesidehotel.service;

import com.dailycodework.lakesidehotel.model.User;

import java.util.List;

/**
 * @author Simpson Alfred
 */

public interface IUserService {
//    User registerUser(User user);
User registerUser(User user, String roleName);
    List<User> getUsers();
    void deleteUser(String email);
    User getUser(String email);

}