package com.miitotravel.common;

import jakarta.servlet.http.HttpServletRequest;

public final class Urls {

    private Urls() {}

    public static String origin(HttpServletRequest request) {
        String host = request.getHeader("host");
        if (host == null || host.isBlank()) {
            host = request.getServerName() + ":" + request.getServerPort();
        }
        return request.getScheme() + "://" + host;
    }
}
