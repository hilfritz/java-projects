package com.rtz.example.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {
    // Define a date format pattern (you can customize it)
    private static final String DATE_FORMAT_PATTERN = "yyyy-MM-dd HH:mm:ss";

    // Create a SimpleDateFormat instance using the pattern
    private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat(DATE_FORMAT_PATTERN);

    // Method to convert a Date object to a formatted date string
    public static String dateToString(Date date) {
        return DATE_FORMATTER.format(date);
    }

    // Method to convert a formatted date string to a Date object
    public static Date stringToDate(String dateString) throws ParseException {
        return DATE_FORMATTER.parse(dateString);
    }
}
