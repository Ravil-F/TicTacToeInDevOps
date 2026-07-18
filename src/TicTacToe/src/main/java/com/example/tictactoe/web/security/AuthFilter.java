package com.example.tictactoe.web.security;

import com.example.tictactoe.domain.user.imp.AuthService;
import com.example.tictactoe.domain.user.model.User;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;

@Component
public class AuthFilter extends GenericFilterBean {
    private final AuthService authService;

    public AuthFilter(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;

        String path = ((HttpServletRequest) servletRequest).getRequestURI();
        if (path.equals("/tictactoe/auth/register") || path.equals("/tictactoe/auth/login")) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        //получаем заголовок. В Postman->Authorization
        String authHeang = httpServletRequest.getHeader("Authorization");

        //проверка, если заголовка нет или не Basic, то код ошибки 401
        if(authHeang == null || !authHeang.startsWith("Basic ")){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpServletResponse.getWriter().write("The authorization header is missing");
            return;
        }

        User user = authService.credential(authHeang);
        if(user == null){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpServletResponse.getWriter().write("Authorized data does not exist");
            return;
        }

        httpServletRequest.setAttribute("userId", user.getId());
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
