package ltwebct4.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/admin/**", "/") // Bảo vệ các đường dẫn này
                .excludePathPatterns("/login", "/logout", "/css/**", "/js/**", "/images/**", "/apis/graphql"); 
                // Loại trừ login, file tĩnh và API GraphQL để không bị chặn
    }
}