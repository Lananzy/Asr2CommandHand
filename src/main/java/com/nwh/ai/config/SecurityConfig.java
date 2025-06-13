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
import org.springframework.security.config.annotation.ObjectPostProcessor;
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
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import static org.springframework.security.config.Customizer.withDefaults;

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
        http.formLogin(login -> login
                        .loginPage("/login/nologin")
                        .loginProcessingUrl("/dologin")
                        .usernameParameter("j_username")//请求验证参数
                        .passwordParameter("j_password")//请求验证参数
                        .successHandler(loginSuccessHandler)
                        .failureHandler(loginFailureHandler))
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login/logout")
                        .deleteCookies("JSESSIONID")
                        .clearAuthentication(true)
                        .invalidateHttpSession(true)
                        .permitAll()) .exceptionHandling(handling -> handling
                        // 登录过后访问无权限的接口时自定义403响应内容
                        .accessDeniedHandler(urlAccessDeniedHandler)
                        // 未登录认证异常
                        .authenticationEntryPoint(adminAuthenticationEntryPoint))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(array).permitAll()
                        .anyRequest()
                        .authenticated()).
                authorizeHttpRequests(requests -> requests.withObjectPostProcessor(new ObjectPostProcessor<FilterSecurityInterceptor>() {
                    @Override
                    public <O extends FilterSecurityInterceptor> O postProcess(O o) {
                        o.setSecurityMetadataSource(urlFilterInvocationSecurityMetadataSource);
                        o.setAccessDecisionManager(urlAccessDecisionManager);
                        return o;
                    }
                })).csrf(csrf -> csrf.disable()).cors(withDefaults());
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



}