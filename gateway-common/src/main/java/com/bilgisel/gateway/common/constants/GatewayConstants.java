package com.bilgisel.gateway.common.constants;

public final class GatewayConstants {

    private GatewayConstants() {}

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String X_USER_ID_HEADER = "X-User-Id";
    public static final String X_USER_ROLES_HEADER = "X-User-Roles";
    public static final String X_CORRELATION_ID_HEADER = "X-Correlation-Id";
    public static final String X_REQUEST_ID_HEADER = "X-Request-Id";

    public static final String ACTUATOR_PATH = "/actuator/**";
    public static final String HEALTH_PATH = "/actuator/health";
}
