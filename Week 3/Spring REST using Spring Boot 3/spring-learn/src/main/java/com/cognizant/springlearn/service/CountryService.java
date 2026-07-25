package com.cognizant.springlearn.service;

import com.cognizant.springlearn.Country;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Hands-on 9: Country Service.
 *
 * Loads the country list from country.xml at startup and provides
 * a method to look up countries by their ISO code (case-insensitive).
 *
 * Uses lambda expression (stream + filter) for efficient searching
 * as an alternative to manual iteration.
 */
@Service
public class CountryService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CountryService.class);

    private List<Country> countries;

    /**
     * Loads the country list from country.xml once at application startup.
     * This avoids creating a new ApplicationContext on every request.
     */
    @PostConstruct
    public void init() {
        LOGGER.info("Start of init() - Loading countries from country.xml");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");

        @SuppressWarnings("unchecked")
        List<Country> list = (List<Country>) context.getBean("countryList");
        this.countries = list;

        LOGGER.debug("Loaded {} countries", countries.size());
        LOGGER.info("End of init()");
    }

    /**
     * Finds a country by its ISO code (case-insensitive).
     *
     * Implementation uses Java 8 lambda / stream API:
     *   - Stream the country list
     *   - Filter by case-insensitive code match
     *   - Return the first match, or null if not found
     *
     * @param code The two-character ISO country code.
     * @return The matching Country, or null if not found.
     */
    public Country getCountry(String code) {
        LOGGER.info("Start of getCountry()");
        LOGGER.debug("Searching for country code: {}", code);

        Country result = countries.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);

        LOGGER.debug("Country found: {}", result);
        LOGGER.info("End of getCountry()");
        return result;
    }
}
