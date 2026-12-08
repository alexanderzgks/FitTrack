package com.example.fittrack.core.service.model.client;

public record ClientRegistrationResult(
        boolean created,
        String reason,
        ClientView clientView
)
{
    public static ClientRegistrationResult success(final ClientView clientView){
        if(clientView == null) throw new NullPointerException();
        return new ClientRegistrationResult(true, null, clientView);
    }

    public static ClientRegistrationResult fail(final String reason){
        if( reason==null ) throw new NullPointerException();
        if( reason.isBlank()) throw new IllegalArgumentException();
        return new ClientRegistrationResult(false, reason, null);
    }
}
