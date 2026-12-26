package restraunt.catalog.model;

public class RestraurantCatalog {
private String name;
private String cuisine;
private String location;
private float overallRating;
public RestraurantCatalog()
{
	
}
public RestraurantCatalog(String name, String cuisine, String location, float overallRating) {
	super();
	this.name = name;
	this.cuisine = cuisine;
	this.location = location;
	this.overallRating = overallRating;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCuisine() {
	return cuisine;
}
public void setCuisine(String cuisine) {
	this.cuisine = cuisine;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public float getOverallRating() {
	return overallRating;
}
public void setOverallRating(float overallRating) {
	this.overallRating = overallRating;
}
@Override
public String toString() {
	return "RestraurantCatalog [name=" + name + ", cuisine=" + cuisine + ", location=" + location + ", overallRating="
			+ overallRating + "]";
}

}
