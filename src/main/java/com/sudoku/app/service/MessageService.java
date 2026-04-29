package com.sudoku.app.service;

import java.text.MessageFormat;
import java.util.ResourceBundle;

/**
 * Handles localized messages and formatting.
 */
public class MessageService {
    private final ResourceBundle bundle;

    public MessageService() {
        this.bundle = ResourceBundle.getBundle("messages");
    }

    /**
     * Gets a message by key.
     */
    public String getMessage(String key) {
        return bundle.getString(key);
    }

    /**
     * Gets a message by key and formats it with arguments.
     */
    public String getMessage(String key, Object... args) {
        String pattern = bundle.getString(key);
        return MessageFormat.format(pattern, args);
    }
}
