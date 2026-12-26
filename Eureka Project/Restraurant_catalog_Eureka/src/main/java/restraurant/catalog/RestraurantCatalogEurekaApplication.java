package restraurant.catalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class RestraurantCatalogEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestraurantCatalogEurekaApplication.class, args);
	}
    @Bean
    public RestClient getRestClient(RestClient.Builder builder)
    {
        return builder.build();
    }
@Bean 
@LoadBalanced
public RestClient.Builder getBuilder()
{
	return RestClient.builder();
}
}


