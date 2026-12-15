package com.svi.config;

import com.svi.constant.AppConstants;
import com.svi.enums.ResponseMessage;
import com.svi.util.ResponseUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.Provider;

@Provider
@PreMatching
@ApplicationScoped
public class CorsFilter implements ContainerRequestFilter, ContainerResponseFilter {
    private final AppConfig appConfig;

    @Inject
    public CorsFilter(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    protected CorsFilter() {
        this(null);
    }

    @Override
    public void filter(ContainerRequestContext request) {
        if (HttpMethod.OPTIONS.equals(request.getMethod())) {
            request.abortWith(ResponseUtils.build(ResponseMessage.OK));
        }
    }

    @Override
    public void filter(ContainerRequestContext request, ContainerResponseContext response) {
        String origin = request.getHeaderString(AppConstants.HEADER_ORIGIN);
        if (origin == null || !appConfig.getAllowedOrigins().contains(origin)) {
            return;
        }
        MultivaluedMap<String, Object> headers = response.getHeaders();
        headers.putSingle(AppConstants.HEADER_ALLOW_ORIGIN, origin);
        headers.putSingle(AppConstants.HEADER_ALLOW_METHODS, AppConstants.CORS_ALLOWED_METHODS);
        headers.putSingle(AppConstants.HEADER_ALLOW_HEADERS, AppConstants.CORS_ALLOWED_HEADERS);
        headers.add(AppConstants.HEADER_VARY, AppConstants.HEADER_ORIGIN);
    }
}
