package com.cognizant.springlearn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

/**
 * Hands-on 1, 4, 6: Main Spring Boot Application.
 *
 * @SpringBootApplication is a convenience annotation that combines:
 *   - @Configuration:      Marks the class as a source of bean definitions.
 *   - @EnableAutoConfiguration: Tells Spring Boot to auto-configure beans based on classpath.
 *   - @ComponentScan:      Enables scanning for Spring components in this package and sub-packages.
 *
 * src/main/java     - Contains application source code
 * src/main/resources - Contains application configuration (application.properties, country.xml)
 * src/test/java      - Contains test code
 */
@SpringBootApplication
public class SpringLearnApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) {
        LOGGER.info("Inside main() method - Application Starting");

        SpringApplication.run(SpringLearnApplication.class, args);

        // Hands-on 4: Load and display a single country from XML config
        displayCountry();

        // Hands-on 6: Load and display the list of countries from XML config
        displayCountries();

        LOGGER.info("Inside main() method - Application Started Successfully");
    }

    /**
     * Hands-on 4: Reads a single country bean from the Spring XML configuration
     * and displays its details.
     *
     * ApplicationContext: The central interface to the Spring IoC container.
     * ClassPathXmlApplicationContext: Loads context definition from an XML file on the classpath.
     * context.getBean(): Retrieves a bean instance by its id and type.
     *   - Spring instantiates the Country class using the no-arg constructor.
     *   - Then it calls setCode() and setName() to inject the property values defined in XML.
     */
    private static void displayCountry() {
        LOGGER.info("Start of displayCountry()");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        Country country = context.getBean("country", Country.class);
        LOGGER.debug("Country : {}", country.toString());

        LOGGER.info("End of displayCountry()");
    }

    /**
     * Hands-on 6: Reads the list of all four countries from the Spring XML configuration
     * and displays each country's details.
     */
    private static void displayCountries() {
        LOGGER.info("Start of displayCountries()");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");

        @SuppressWarnings("unchecked")
        List<Country> countries = (List<Country>) context.getBean("countryList");

        for (Country c : countries) {
            LOGGER.debug("Country : {}", c.toString());
        }

        LOGGER.info("End of displayCountries()");
    }
}
