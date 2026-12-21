package com.socialmedia.common;

/**
 * Nazwy tematów Kafki używane przez wszystkie serwisy.
 * Trzymamy je w jednym miejscu, żeby uniknąć literówek i rozjazdów między serwisami.
 */
public final class Topics {

    public static final String POSTS = "posts";
    public static final String LIKES = "likes";
    public static final String FOLLOWS = "follows";
    public static final String NOTIFICATION_DLQ = "notifications.dlq";

    private Topics() {
        // klasa narzędziowa - nie tworzymy instancji
    }
}
