package example.spring.rest.security.db.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SpringSecurityDbConfig {
	@Autowired
	private UserDetailsService userDetailsService;
	@Bean
	public BCryptPasswordEncoder getEncoder() {
		return  new BCryptPasswordEncoder(12);
	}
	@Bean
	public BcryptPassword4jPasswordEncoder getPassword4jEncoder() {
		return new BcryptPassword4jPasswordEncoder();
	}
    @Bean
	public SecurityFilterChain getSecurityFilterChain(HttpSecurity http) throws Exception{
    	return http.authorizeHttpRequests(auth
    			->auth.requestMatchers("/doGreet","/doRegister").permitAll()
    			.requestMatchers("/doRegular").hasAnyRole("USER","ADMIN")
    			.requestMatchers("/doAdmin").hasAnyRole("ADMIN").anyRequest().authenticated())
    	.csrf(csrf->csrf.disable())
    	.formLogin(Customizer.withDefaults())
    	.httpBasic(Customizer.withDefaults())
    	.build();
    }
@Bean
public AuthenticationProvider getAuthenticationProvider()
{
	DaoAuthenticationProvider authProvider=
			new DaoAuthenticationProvider(userDetailsService);
	authProvider.setPasswordEncoder(getEncoder());
	return authProvider;
}
}