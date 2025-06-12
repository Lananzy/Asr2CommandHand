package com.nwh.ai.config;

import com.nwh.ai.config.PermitResourceConfig;
import com.nwh.framework.security.*;
import com.nwh.framework.usersecurity.service.OrganizationService;
import com.nwh.framework.usersecurity.service.PrivilegeResourcesService;
import com.nwh.framework.usersecurity.service.RoleService;
import com.nwh.framework.usersecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.annotation.Resource;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Resource
    private TokenAuthenticationProvider tokenAuthenticationProvider;
    @Autowired
    private MyLoginSuccessHandler loginSuccessHandler;
    @Autowired
    private MyLoginFailureHandler loginFailureHandler;
    private final PermitResourceConfig permitResourceConfig;
    @Autowired
    private AdminAuthenticationEntryPoint adminAuthenticationEntryPoint;
    @Autowired
    private UrlFilterInvocationSecurityMetadataSource urlFilterInvocationSecurityMetadataSource;
    @Autowired
    private UrlAccessDecisionManager urlAccessDecisionManager;
    @Autowired
    private UrlAccessDeniedHandler urlAccessDeniedHandler;

    public SecurityConfig(PermitResourceConfig permitResourceConfig) {
        this.permitResourceConfig = permitResourceConfig;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        String[] array = permitResourceConfig.getPermitList().toArray(new String[]{});
        urlFilterInvocationSecurityMetadataSource.setPublicUrl(array);
        // 配置忽略的资源
        http.securityMatcher(request -> {
            String path = request.getRequestURI();
            return !path.startsWith("/login.html") &&
                    !path.startsWith("/css/") &&
                    !path.startsWith("/js/") &&
                    !path.startsWith("/images/") &&
                    !path.startsWith("/webjars/") &&
                    !path.startsWith("/sys/SysLoginConfig/getConfig") &&
                    !path.startsWith("/ProcessElectronicForm/save");
        });


        http
                .formLogin(form -> form
                        .loginPage("/login/nologin")
                        .loginProcessingUrl("/dologin")
                        .usernameParameter("j_username")
                        .passwordParameter("j_password")
                        .successHandler(loginSuccessHandler)
                        .failureHandler(loginFailureHandler)
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login/logout")
                        .deleteCookies("JSESSIONID")
                        .clearAuthentication(true)
                        .invalidateHttpSession(true)
                        .permitAll()
                )
                .exceptionHandling(exceptions -> exceptions
                        .accessDeniedHandler(urlAccessDeniedHandler)
                        .authenticationEntryPoint(adminAuthenticationEntryPoint)
                )
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(array).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(customFilter(), UsernamePasswordAuthenticationFilter.class)
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configure(http));

        // 自定义FilterSecurityInterceptor配置
        http.securityContext(securityContext -> securityContext
                .securityContextRepository(new HttpSessionSecurityContextRepository())
        );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder auth = http.getSharedObject(AuthenticationManagerBuilder.class);
        auth.authenticationProvider(tokenAuthenticationProvider);
        return auth.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    public void configure(WebSecurity web) throws Exception {
        web.ignoring().requestMatchers("/login.html", "/css/**", "/js/**", "/images/**",
                "/webjars/**", "/sys/SysLoginConfig/getConfig", "/ProcessElectronicForm/save");
    }

    // 自定义过滤器，用于动态权限控制
    private FilterSecurityInterceptor customFilter() {
        FilterSecurityInterceptor filter = new FilterSecurityInterceptor();
        filter.setSecurityMetadataSource(urlFilterInvocationSecurityMetadataSource);
        filter.setAccessDecisionManager(urlAccessDecisionManager);
        filter.afterPropertiesSet();
        return filter;
    }
}