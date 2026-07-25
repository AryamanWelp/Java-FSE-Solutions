package com.cognizant.springlearn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hands-on 4 & 6: Country model class.
 *
 * Represents a country with its two-character ISO code and name.
 * All constructors, getters, and setters include debug logging
 * to trace Spring bean lifecycle during context loading.
 */
public class Country {

    private static final Logger LOGGER = LoggerFactory.getLogger(Country.class);

    private String code;
    private String name;

    // Empty parameter constructor with debug log
    public Country() {
        LOGGER.debug("Inside Country Constructor.");
    }

    // Getters and Setters with debug logs

    public String getCode() {
        LOGGER.debug("Inside getCode() - returning: {}", code);
        return code;
    }

    public void setCode(String code) {
        LOGGER.debug("Inside setCode() - setting code to: {}", code);
        this.code = code;
    }

    public String getName() {
        LOGGER.debug("Inside getName() - returning: {}", name);
        return name;
    }

    public void setName(String name) {
        LOGGER.debug("Inside setName() - setting name to: {}", name);
        this.name = name;
    }

    @Override
    public String toString() {
        return "Country{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
