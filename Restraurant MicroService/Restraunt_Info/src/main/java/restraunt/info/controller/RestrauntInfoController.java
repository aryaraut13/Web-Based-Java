package restraunt.info.controller;

import java.util.Collection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import restraunt.info.model.RestaurantInfoStore;
import restraunt.info.store.RestaurantStore;

@RestController
@RequestMapping("/info")
public class RestrauntInfoController {
@GetMapping
public Collection<RestaurantInfoStore> retrieveAll() {
	return RestaurantStore.retrieveAll();
}
@GetMapping("/{id}")
public RestaurantInfoStore retrieveOne(@PathVariable Integer id) {
	return RestaurantStore.retrieveOne(id);
}
}
