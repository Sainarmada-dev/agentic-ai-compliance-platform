package dev.sainarmada.compliance.config;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfiguration {
    @Bean @Profile("!local")
    SecurityFilterChain demo(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(a -> a.anyRequest().permitAll()).build();
    }
    @Bean @Profile("local")
    SecurityFilterChain local(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(a -> a.requestMatchers("/actuator/health").permitAll()
                .requestMatchers("/actuator/prometheus").hasAuthority("SCOPE_metrics.read")
                .requestMatchers(HttpMethod.GET,"/api/v1/reports/**").hasAuthority("SCOPE_cases.read")
                .requestMatchers(HttpMethod.POST,"/api/v1/reports/**").hasAuthority("SCOPE_cases.review")
                .requestMatchers(HttpMethod.GET,"/api/v1/cases","/api/v1/cases/**").hasAuthority("SCOPE_cases.read")
                .requestMatchers(HttpMethod.POST,"/api/v1/cases").hasAuthority("SCOPE_cases.write")
                .requestMatchers(HttpMethod.POST,"/api/v1/ai/**").hasAuthority("SCOPE_cases.read")
                .anyRequest().denyAll())
            .oauth2ResourceServer(o -> o.jwt(j -> {})).build();
    }
}
