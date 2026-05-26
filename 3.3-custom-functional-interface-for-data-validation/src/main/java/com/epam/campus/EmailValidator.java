package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to demonstrate email validation using the CustomEmailValidator functional interface.
 */
public class EmailValidator {

    /**
     * Validates a list of email addresses using the provided CustomEmailValidator.
     *
     * @param emails List of email addresses to validate.
     * @param validator CustomEmailValidator implementation.
     * @return List of validation results (true for valid, false for invalid).
     */
    public List<Boolean> validateEmails(List<String> emails, CustomEmailValidator validator) {
        // Method signature only, no implementation.
        List<Boolean> results = new ArrayList<>();
        for(String email : emails) {
            results.add(validator.validate(email));
        }
        return results;
    }
}
