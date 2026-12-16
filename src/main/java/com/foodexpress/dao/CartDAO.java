
package com.foodexpress.dao;

import java.util.List;
import com.foodexpress.model.CartItem;

public interface CartDAO {

    boolean addItem(int userId, int itemId);

    List<CartItem> getCartItems(int userId);

    boolean updateQuantity(int userId,
                           int itemId,
                           int quantity);

    boolean removeItem(int userId, int itemId);

}
