
package com.foodexpress.dao;

import com.foodexpress.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User getUserByEmail(String email);

}
 