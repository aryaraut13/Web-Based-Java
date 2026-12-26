package restraunt.info.model;

public class RestaurantInfoStore {

	private Integer id;
	private String name;
	private String cuisine;
	private String location;

	public RestaurantInfoStore() {
	}

	public RestaurantInfoStore(Integer id, String name, String cuisine, String location) {
		this.id = id;
		this.name = name;
		this.cuisine = cuisine;
		this.location = location;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	@Override
	public String toString() {
		return "RestaurantInfoStore [id=" + id + ", name=" + name + ", cuisine=" + cuisine + ", location="
				+ location + "]";
	}
}
