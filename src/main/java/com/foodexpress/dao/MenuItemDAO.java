 
package com.foodexpress.dao;

import java.util.List;
import com.foodexpress.model.MenuItem;

public interface MenuItemDAO {

    List<MenuItem> getMenuByRestaurantId(int restaurantId);

}
