package com.company.fundoo_notes.constants;

public class AppConstants {

    private AppConstants(){
        throw new UnsupportedOperationException("Utility Class");
    }

//    API
    public static final String API_VERSION = "/api/v1";
    public static final String AUTH_BASE = API_VERSION + "/auth";
    public static final String NOTES_BASE = API_VERSION + "/notes";
    public static final String LABELS_BASE = API_VERSION + "/labels";
    public static final String REMINDERS_BASE = API_VERSION + "/reminders";

//    JWT
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
    public static final long JWT_EXPIRY_MS = 86400000L;

//    REDIS
    public static final String REDIS_TOKEN_PREFIX = "jwt:token:";
    public static final long REDIS_TOKEN_TTL = 86400L; //seconds


//    RabbitMQ
    public static final String EMAIL_QUEUE = "email.queue";
    public static final String EMAIL_EXCHANGE = "email.exchange";
    public static final String EMAIL_ROUTING = "email.routing.key";

//    Messages
    public static final String REGISTER_SUCCESS     = "User registered successfully";
    public static final String LOGIN_SUCCESS        = "Login successful";
    public static final String LOGOUT_SUCCESS       = "Logged out successfully";
    public static final String NOTE_CREATED         = "Note created successfully";
    public static final String NOTE_UPDATED         = "Note updated successfully";
    public static final String NOTE_DELETED         = "Note deleted successfully";
    public static final String NOTE_FETCHED         = "Notes fetched successfully";
    public static final String LABEL_CREATED        = "Label created successfully";
    public static final String REMINDER_CREATED     = "Reminder set successfully";
    public static final String PASSWORD_RESET_SENT  = "Password reset email sent";

//    NOTES Status
    public static final String STATE_ACTIVE = "ACTIVE";
    public static final String STATE_ARCHIVED  = "ARCHIVED";
    public static final String STATE_TRASHED = "TRASHED";
    public static final String STATE_PINNED = "PINNED";

}
