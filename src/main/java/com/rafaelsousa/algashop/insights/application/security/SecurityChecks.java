package com.rafaelsousa.algashop.insights.application.security;

import java.util.UUID;

public interface SecurityChecks {
	UUID getAuthenticatedUserId();
	boolean isAuthenticated();
	boolean isMachineAuthenticated();
	boolean isAnonymous();
}
