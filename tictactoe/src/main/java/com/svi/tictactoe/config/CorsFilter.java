package com.svi.tictactoe.config;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.HttpMethod;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * CORS for the game frontend.
 * - Request side: answers every OPTIONS preflight with 200 {"msg":"OK"} before resource matching.
 * - Response side: adds the CORS headers when the Origin is on the allowed list.
 */
@Provider
@PreMatching
public class CorsFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Set<String> ALLOWED_ORIGINS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
            AppConstants.CORS_ORIGIN_FRONTEND,
            AppConstants.CORS_ORIGIN_LIVE_SERVER)));

    @Override
    public void filter(ContainerRequestContext request) {
        if (HttpMethod.OPTIONS.equals(request.getMethod())) {
            request.abortWith(ResponseUtils.build(ErrorMessage.OK));
        }
    }

    @Override
    public void filter(ContainerRequestContext request, ContainerResponseContext response) {
        String origin = request.getHeaderString(AppConstants.HEADER_ORIGIN);
        if (origin == null || !ALLOWED_ORIGINS.contains(origin)) {
            return;
        }
        MultivaluedMap<String, Object> headers = response.getHeaders();
        headers.putSingle(AppConstants.HEADER_ALLOW_ORIGIN, origin);
        headers.putSingle(AppConstants.HEADER_ALLOW_METHODS, AppConstants.CORS_ALLOWED_METHODS);
        headers.putSingle(AppConstants.HEADER_ALLOW_HEADERS, AppConstants.CORS_ALLOWED_HEADERS);
        headers.add(AppConstants.HEADER_VARY, AppConstants.HEADER_ORIGIN);
    }
}
