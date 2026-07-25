package com.cognizant.springlearn.controller;

import com.cognizant.springlearn.Country;
import com.cognizant.springlearn.service.CountryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Hands-on 8 & 9: Country REST Web Service.
 *
 * Hands-on 8:
 *   GET /country → Returns India country details as JSON.
 *   The @RequestMapping annotation maps the URL to this method.
 *   Spring automatically converts the Country object to JSON using Jackson
 *   (included via spring-boot-starter-web) — no manual conversion needed.
 *
 * Hands-on 9:
 *   GET /countries/{code} → Returns a specific country by ISO code (case-insensitive).
 *   Uses @PathVariable to extract the {code} from the URL path.
 *
 * Sample Requests:
 *   curl -s -H "Authorization: Bearer TOKEN" http://localhost:8080/country
 *   curl -s -H "Authorization: Bearer TOKEN" http://localhost:8080/countries/in
 *
 * Sample Response:
 *   {"code":"IN","name":"India"}
 */
@RestController
public class CountryController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

    @Autowired
    private CountryService countryService;

    /**
     * Hands-on 8: Returns India country details.
     * Loads the India bean from the Spring XML configuration and returns it.
     * Spring + Jackson automatically serializes the Country object to JSON.
     */
    @RequestMapping("/country")
    public Country getCountryIndia() {
        LOGGER.info("Start of getCountryIndia()");

        Country country = countryService.getCountry("IN");
        LOGGER.debug("Returning country: {}", country);

        LOGGER.info("End of getCountryIndia()");
        return country;
    }

    /**
     * Hands-on 9: Returns a specific country based on country code.
     * The country code is case-insensitive (e.g., "in", "IN", "In" all work).
     *
     * @param code The two-character ISO country code from the URL path.
     * @return The matching Country object as JSON.
     */
    @GetMapping("/countries/{code}")
    public Country getCountry(@PathVariable String code) {
        LOGGER.info("Start of getCountry()");
        LOGGER.debug("Requested country code: {}", code);

        Country country = countryService.getCountry(code);

        if (country == null) {
            LOGGER.warn("Country not found for code: {}", code);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Country not found for code: " + code);
        }

        LOGGER.debug("Returning country: {}", country);
        LOGGER.info("End of getCountry()");
        return country;
    }
}
