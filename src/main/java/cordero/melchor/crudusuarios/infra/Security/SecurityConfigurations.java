package cordero.melchor.crudusuarios.infra.Security;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class SecurityConfigurations {
        @Bean
        public CorsConfigurationSource corsConfigurationSource () {
            CorsConfiguration config = new CorsConfiguration();

            // 1. Orígenes permitidos (donde se ejecuta tu frontend)
            config.setAllowedOriginPatterns(List.of("http://127.0.0.1:5500", "http://localhost:5500"));

            // 2. Métodos permitidos (GET, POST, PUT, DELETE, OPTIONS)
            config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

            // 3. Encabezados permitidos (necesario para JWT y JSON)
            config.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept"));

            // 4. Permitir credenciales (si usas autenticación o tokens)
            config.setAllowCredentials(true);

            UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
            // Aplica esta configuración a todas las rutas de la API (/**)
            source.registerCorsConfiguration("/**", config);
            return source;
        }
    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilterRegistration() {
        FilterRegistrationBean<CorsFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new CorsFilter(corsConfigurationSource()));
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);

        return registration;
    }
}
