package net.vinograd.technicalserviceapi.request.api;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.request.api.interseptor.StatusChangingInterceptor;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfiguration implements WebMvcConfigurer {

    private final StatusChangingInterceptor statusChangingInterceptor;

    @Override
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        registry.addInterceptor(
             statusChangingInterceptor

        ).addPathPatterns("/api/maintenance-requests/*/status");
    }

}
