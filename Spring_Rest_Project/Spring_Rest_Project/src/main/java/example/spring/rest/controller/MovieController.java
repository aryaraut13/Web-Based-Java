package example.spring.rest.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import example.spring.rest.model.Movie;
import example.spring.rest.service.MovieService;

@RestController
public class MovieController {
	@Autowired
	private MovieService movieService;
@GetMapping("/movies")
public Collection<Movie> retriveAll()
{
	return movieService.retriveAll();
}

@GetMapping("/movies/{ID}")
public Movie retrieveOne(@PathVariable("ID") Integer movieId)
{
	return movieService.retrieveOne(movieId);
}
@PostMapping("/movies")
public void create(@RequestBody Movie newMovie)
{
	System.out.println("Movie Received for creation :"+newMovie);
	movieService.create(newMovie);
}
}

