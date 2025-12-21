// package com.vybe.vybe.config;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.http.HttpMethod;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.http.SessionCreationPolicy;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;
// import jakarta.servlet.http.HttpServletResponse;

// @Configuration
// public class SecurityConfig {

//     @Bean
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//         http
//             .csrf(csrf -> csrf.disable())
//             .cors(cors -> {}) // Assumes CorsConfig is already configured properly

//             .sessionManagement(session ->
//                 session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
//             )

//             .authorizeHttpRequests(auth -> auth                
//                 // 2. Allow preflight OPTIONS requests
//                 .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

//                 // 3. Explicitly allow HTML pages and public assets
//                 .requestMatchers(
//                     "/",
//                     "/index.html",
//                     "/artist-setup.html",
//                     "/admin.html",
//                     "/favicon.ico",
//                     "/css/**",
//                     "/js/**",
//                     "/images/**"
//                 ).permitAll()

//                 // 4. Public Auth Endpoints
//                 .requestMatchers("/api/auth/**").permitAll()

//                 // 5. Protected APIs
//                 .requestMatchers("/api/songs/**", "/api/artists/**", "/api/admin/**").authenticated()

//                 // 6. Secure everything else
//                 .anyRequest().authenticated()
//             )

//             .formLogin(form -> form
//                 .loginProcessingUrl("/api/auth/login")
//                 .usernameParameter("username")
//                 .passwordParameter("password")
//                 .successHandler((request, response, authentication) -> {
//                     response.setStatus(HttpServletResponse.SC_OK);
//                 })
//                 .failureHandler((request, response, exception) -> {
//                     response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                 })
//                 .permitAll()
//             )

//             .logout(logout -> logout
//                 .logoutUrl("/api/auth/logout")
//                 .logoutSuccessHandler((request, response, authentication) -> {
//                     response.setStatus(HttpServletResponse.SC_OK);
//                 })
//             )

//             // Prevent redirect to login page for API requests; return 401 instead
//             .exceptionHandling(exception -> exception
//                 .authenticationEntryPoint((request, response, authException) -> {
//                     response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
//                 })
//             )

//             .httpBasic(basic -> basic.disable());

//         return http.build();
//     }

//     @Bean
//     public PasswordEncoder passwordEncoder() {
//         return new BCryptPasswordEncoder();
//     }

//     @Bean
//     public AuthenticationManager authenticationManager(
//             AuthenticationConfiguration config) throws Exception {
//         return config.getAuthenticationManager();
//     }
// }

package com.vybe.vybe.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 🔒 CSRF disabled for API usage
            .csrf(csrf -> csrf.disable())

            // 🌐 CORS enabled (uses your CorsConfig)
            .cors(cors -> {})

            // 🧠 Session-based auth (login creates session)
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            )

            // 🔐 AUTH RULES
            .authorizeHttpRequests(auth -> auth

                // 1️⃣ Allow all OPTIONS (CORS preflight)
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // 2️⃣ Public HTML + static assets
                .requestMatchers(
                    "/",
                    "/index.html",
                    "/artist.html",
                    "/artist-setup.html",
                    "/admin.html",
                    "/favicon.ico",
                    "/css/**",
                    "/js/**",
                    "/music/**",  
                    "/images/**"
                ).permitAll()

                // 3️⃣ Public auth endpoints
                .requestMatchers("/api/auth/**").permitAll()

                // 4️⃣ ✅ PUBLIC READ (landing page)
                .requestMatchers(HttpMethod.GET, "/api/songs").permitAll()

                // 5️⃣ 🔒 ARTIST SONG ACCESS
                .requestMatchers("/api/songs/me").authenticated()
                .requestMatchers(HttpMethod.POST, "/api/songs").authenticated()
                .requestMatchers(HttpMethod.PUT, "/api/songs/**").authenticated()
                .requestMatchers(HttpMethod.DELETE, "/api/songs/**").authenticated()

                // 6️⃣ 🔒 OTHER PROTECTED APIS
                .requestMatchers("/api/artists/**", "/api/admin/**").authenticated()

                // 7️⃣ Everything else requires login
                .anyRequest().authenticated()
            )

            // 🔑 LOGIN (API-style, no redirects)
            .formLogin(form -> form
                .loginProcessingUrl("/api/auth/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .successHandler((request, response, authentication) -> {
                    response.setStatus(HttpServletResponse.SC_OK);
                })
                .failureHandler((request, response, exception) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                })
                .permitAll()
            )

            // 🚪 LOGOUT
            .logout(logout -> logout
                .logoutUrl("/api/auth/logout")
                .logoutSuccessHandler((request, response, authentication) -> {
                    response.setStatus(HttpServletResponse.SC_OK);
                })
            )

            // 🚫 No login redirects for APIs — return 401
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                })
            )

            // ❌ Disable basic auth
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    // 🔐 PASSWORD HASHING
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 🔑 AUTH MANAGER
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
