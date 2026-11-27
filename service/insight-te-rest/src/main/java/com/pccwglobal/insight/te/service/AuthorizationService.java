package com.pccwglobal.insight.te.service;

public interface AuthorizationService {
    String isAuthorized(String method, String uri, String token);
}
