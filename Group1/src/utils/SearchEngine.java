package utils;

import models.Contact;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class SearchEngine {

    public static List<Contact> searchByField(List<Contact> contacts, String field, String value) {
        List<Contact> results = new ArrayList<>();
        String lowerValue = value.toLowerCase();

        for (Contact contact : contacts) {
            String fieldValue = getContactField(contact, field);
            if (fieldValue != null && fieldValue.toLowerCase().contains(lowerValue)) {
                results.add(contact);
            }
        }
        return results;
    }

    public static List<Contact> searchByMultipleFields(List<Contact> contacts, List<Criteria> criteria) {
        List<Contact> results = new ArrayList<>(contacts);

        for (Criteria criterion : criteria) {
            List<Contact> intermediateResults = new ArrayList<>();
            String lowerValue = criterion.getValue().toLowerCase();

            for (Contact contact : results) {
                String fieldValue = getContactField(contact, criterion.getField());
                if (fieldValue != null && fieldValue.toLowerCase().contains(lowerValue)) {
                    intermediateResults.add(contact);
                }
            }
            results = intermediateResults;
        }
        return results;
    }

    public static void sortContactsByField(List<Contact> contacts, String field, boolean ascending) {
        Comparator<Contact> comparator = (c1, c2) -> {
            String val1 = getContactField(c1, field);
            String val2 = getContactField(c2, field);

            if (val1 == null) val1 = "";
            if (val2 == null) val2 = "";

            int comparison = val1.compareToIgnoreCase(val2);
            return ascending ? comparison : -comparison;
        };

        contacts.sort(comparator);

        if (!ascending) {
            comparator = comparator.reversed();
        }

        contacts.sort(comparator);
    }

    private static String getContactField(Contact contact, String field) {
        return switch(field.toLowerCase()) {
            case "first_name", "firstname" -> contact.getFirstName();
            case "last_name", "lastname" -> contact.getLastName();
            case "middle_name", "middlename" -> contact.getMiddleName();
            case "nickname" -> contact.getNickname();
            case "phone_primary", "phoneprimary", "phone" -> contact.getPhonePrimary();
            case "phone_secondary", "phonesecondary" -> contact.getPhoneSecondary();
            case "email" -> contact.getEmail();
            case "linkedin_url", "linkedinurl", "linkedin" -> contact.getLinkedinUrl();
            case "birth_date", "birthdate" -> contact.getBirthDate() != null ? contact.getBirthDate().toString() : "";
            default -> null;
        };
    }

    public static class Criteria {
        private String field;
        private String value;

        public Criteria(String field, String value) {
            this.field = field;
            this.value = value;
        }

        public String getField() {
            return field;
        }

        public String getValue() {
            return value;
        }
    }
}