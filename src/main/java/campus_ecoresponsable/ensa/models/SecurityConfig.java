package campus_ecoresponsable.ensa.models;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Désactivé pour autoriser les requêtes POST/PUT via JS
                .authorizeHttpRequests(auth -> auth
                        // Accès restreint à l'ADMIN uniquement
                        .requestMatchers("/admin.html").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/signalements/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/signalements/*/commentaire").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/signalements/*/statut").hasRole("ADMIN")
                        .requestMatchers("/logo.png", "/favicon.ico", "/images/**").permitAll()

                        // Accès libre pour les Étudiants et les ressources statiques
                        .requestMatchers("/user.html", "/api/signalements", "/api/lieux", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login.html") // Ta page personnalisée
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/admin.html", true) // Redirection après succès
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/user.html")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Utilisateur test pour ton jury
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin_ensa")
                .password("ENSA2026")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }
}