package com.Ecommerce.sky.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        System.out.println("Incoming Request --------");

        System.out.println("HTTP Method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("Request Paramters: " + request.getQueryString());
        System.out.println("Client IP: " + request.getRemoteAddr());
        System.out.println("Token Header: " + request.getHeader("token"));

        if(handler instanceof HandlerMethod handlerMethod) {

//            getBeam SE USS BEAN KA INFO AATA HAI JISME HAMARI
//            REQUESTED ENDPOINT EXIST KARTI HAI

            System.out.println("Controller: " + handlerMethod.getBeanType().getName());

//            JO METHOD USS ENDPOINT SE MAPPED
//            HOTA HAI USKA DETAIL .getMethod SE AATA HAI..
            System.out.println("Controller Method: " + handlerMethod.getMethod().getName());
        }

        return true;
    }

    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {

        System.out.println("Response status: " + response.getStatus());
    }
}
