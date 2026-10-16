package net.vinograd.technicalserviceapi.request.api.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

@NullMarked
@Component
public class StatusChangingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String header = request.getHeader("X-Technician-Id");
        if (header == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return false;
        }

        try {
            UUID uuid = UUID.fromString(header);

            request.setAttribute("technicianId", uuid);
            return true;
        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }

        return false;
    }

}