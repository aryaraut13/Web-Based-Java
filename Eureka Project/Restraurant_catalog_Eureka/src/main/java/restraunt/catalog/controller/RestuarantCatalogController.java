package restraunt.catalog.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import restraunt.catalog.model.RestraurantCatalog;
import restraunt.catalog.model.RestraurantInfoDto;
import restraunt.catalog.model.RestraurantRatingDto;

@RestController
@RequestMapping("/catalog")
public class RestuarantCatalogController {

    @Autowired
    private RestClient restClient;

    @GetMapping
    public Collection<RestraurantCatalog> retrieveAll()
    {
    	Collection<RestraurantCatalog> allCatalogs=new ArrayList<>();
        String ratingServiceUrl = "http://restraurant-rating/rating";

        RestraurantRatingDto[] allRatings = restClient.get()
                .uri(ratingServiceUrl)
                .retrieve()
                .body(RestraurantRatingDto[].class);
//System.out.println(allRatings[0]);
       Collection<RestraurantRatingDto> allRatingDtos=
    		   Arrays.asList(allRatings);
       String infoServiceUrl="http://restraurant-info/info/{ID}";
       allRatingDtos.stream().forEach(eachRatingDto ->{
    	   
    	   Integer currentId= eachRatingDto.getRestaurantId();
    	   float currentRating= eachRatingDto.getOverallRating();
    	  
    	RestraurantInfoDto eachInfoDeto=   restClient.get().uri(infoServiceUrl , currentId)
    	   .retrieve()
    	   .body(RestraurantInfoDto.class);
    	   String currentName=eachInfoDeto.getName();
    	   String currentCuisine=eachInfoDeto.getCuisine();
    	   String currentLocation=eachInfoDeto.getLocation();
    	   
    	   RestraurantCatalog catalog= new RestraurantCatalog(currentName, currentCuisine, currentLocation, currentRating);
    	   allCatalogs.add(catalog);
    	   
       });
        return allCatalogs;
        
    }
}
