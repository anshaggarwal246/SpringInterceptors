package com.example.SpringInterceptors.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

//if we are having multiple handler then the
//firstly all the prehandler will be called
//then all the posthandler and afterCompletion will be called in reverse
//order to maintain the onion peel model

@Component
public class LoggingInterceptor implements HandlerInterceptor {
    //for restful apis we mainly use -> preHandler and afterCompletion

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("incoming req -------");

        System.out.println("HTTP Method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("Request Paramters: " + request.getQueryString());
        System.out.println("Client IP: " + request.getRemoteAddr());
        System.out.println("Token Header: " + request.getHeader("token"));

        if(handler instanceof HandlerMethod handlerMethod){
            System.out.println("Controller: " + handlerMethod.getBeanType().getName());
            System.out.println("Controller method" + handlerMethod.getMethod().getName());
        }

        return true;
    }

    //it is also called after completion of controller but
    //before rendering the view
//    @Override
//    public void postHandle(HttpServletRequest request,
//                           HttpServletResponse response,
//                           Object handler,
//                           //when we are returning html pages in that scenarios it is helpful
//                           //printing name and all that
//                           //for now it is null
//                           @Nullable ModelAndView modelAndView) throws Exception {
//
//    }

    //it is called after returning from the controller
    //ex we have an view when it is completely rendered then it is called
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {

        System.out.println("resonse status :" + response.getStatus());
    }
}
