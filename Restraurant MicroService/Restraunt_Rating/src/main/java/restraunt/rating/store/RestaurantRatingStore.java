package restraunt.rating.store;

import java.util.ArrayList;
import java.util.List;

import restraunt.rating.model.RestaurantRating;

public class RestaurantRatingStore {
private static List<RestaurantRating> allRatings;
static
{
	RestaurantRating r1= new RestaurantRating(2,4.15f);
	RestaurantRating r2= new RestaurantRating(4,4.76f);
	RestaurantRating r3= new RestaurantRating(5,4.52f);
	allRatings=new ArrayList<>();
	allRatings.add(r1);
	allRatings.add(r2);
	allRatings.add(r3);
}
public static List<RestaurantRating> getAllRatings()
{
	return allRatings;
}
}