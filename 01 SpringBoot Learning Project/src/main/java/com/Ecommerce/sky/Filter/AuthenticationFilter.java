package com.Ecommerce.sky.Filter;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

@Component
@Order( )
public class AuthenticationFilter implements Filter  {
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) servletRequest;

        HttpServletResponse httpResponse =
                (HttpServletResponse)  servletResponse;



        String apiKey = httpRequest.getHeader("x-api-key");



        if(apiKey == null || !apiKey.equals("saurabhyadav01")) {
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            httpResponse.setContentType("application/json");
            httpResponse.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"Invalid or missing Api key\"\n" +
                            "}"
            );

            return;
        }

// RESPONSE ME AGAR KUCH LIKHNA H TOH WRAPPER PASS BHI KARNA HOTA HAI..
        ContentCachingResponseWrapper wrapperResponse
                = new ContentCachingResponseWrapper(httpResponse);

        filterChain.doFilter(servletRequest, wrapperResponse);

        byte[ ] originalBodyBytes = wrapperResponse.getContentAsByteArray();
        String originalBody = new String(originalBodyBytes);
        String modifiedBody =
                """
                      {
                       "originalresponse" : %s,
                      "Developer Name" : "Saurabh YAdav"
                        }""".formatted(originalBody);

        wrapperResponse.getWriter().write(modifiedBody);
        wrapperResponse.copyBodyToResponse();


    }
}