package com.notifications.library.domain.result;


public record NotificationResult (
        boolean status,
        String provider,
        String messageId,
        String error
) {
    public static NotificationResult sent(String provider,String messageId){
        return new NotificationResult(true, provider, messageId, null);
    }

    public static NotificationResult failure(String provider, String error){
        return new NotificationResult(false, provider, null, error);
    }

    public boolean isSuccess(){
        return this.status;
    }
}
