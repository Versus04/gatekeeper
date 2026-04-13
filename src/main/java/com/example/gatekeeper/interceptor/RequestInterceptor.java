package com.example.gatekeeper.interceptor;

import com.example.gatekeeper.repository.ApiKeyRepository;
import com.example.gatekeeper.service.ApiKeyService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

public class RequestInterceptor implements HandlerInterceptor {
    private final ApiKeyService apiKeyService;
    public RequestInterceptor(ApiKeyService apiKeyService){
        this.apiKeyService = apiKeyService;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


        try {
            System.out.println("1 - preHandle() : Before sending request to the Controller");
            System.out.println("Method Type: " + request.getMethod());
            System.out.println("Request URL: " + request.getRequestURI());
            String apiKey = request.getHeader("x-api-key");
            if(apiKeyService.getValid(apiKey)){
                System.out.println("Valid API KEY");
                System.out.println(apiKey);
            }
            else {
                System.out.println("INVALID API KEY");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write(
                        "{\"error\": \"Invalid API Key\"}"
                );
                response.getWriter().flush();
                return false;

            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        //* Business logic just before the response reaches the client and the request is served
        try {
            System.out.println("2 - postHandle() : After the Controller serves the request (before returning back response to the client)");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
