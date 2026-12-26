package restraunt.info.store;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import restraunt.info.model.RestaurantInfoStore;

public class RestaurantStore {
	public static Map<Integer, RestaurantInfoStore> allRestaurants;
	static {
		allRestaurants = new HashMap<>();
		RestaurantInfoStore r1 = new RestaurantInfoStore(1, "Spice Garden", "Indian", "Nashik");

		RestaurantInfoStore r2 = new RestaurantInfoStore(2, "Pizza Palace", "Italian", "Pune");

		RestaurantInfoStore r3 = new RestaurantInfoStore(3, "Dragon House", "Chinese", "Mumbai");

		RestaurantInfoStore r4 = new RestaurantInfoStore(4, "South Delight", "South Indian", "Nagpur");

		RestaurantInfoStore r5 = new RestaurantInfoStore(5, "Royal Kitchen", "Punjabi", "Delhi");

		allRestaurants.put(r1.getId(), r1);
		allRestaurants.put(r2.getId(), r2);
		allRestaurants.put(r3.getId(), r3);
		allRestaurants.put(r4.getId(), r4);
		allRestaurants.put(r5.getId(), r5);
	}
	public static Collection<RestaurantInfoStore> retrieveAll() {
		return allRestaurants.values();
	}

	public static RestaurantInfoStore retrieveOne(Integer id) {
		return allRestaurants.get(id);
	}
}
