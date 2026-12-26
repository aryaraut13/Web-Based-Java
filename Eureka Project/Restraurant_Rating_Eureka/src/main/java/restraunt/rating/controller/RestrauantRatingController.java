package restraunt.rating.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import restraunt.rating.model.RestaurantRating;
import restraunt.rating.store.RestaurantRatingStore;

@RestController
@RequestMapping("/rating")
public class RestrauantRatingController {
@GetMapping
public List<RestaurantRating> retrieveAll()
{
	return RestaurantRatingStore.getAllRatings();
}
}
