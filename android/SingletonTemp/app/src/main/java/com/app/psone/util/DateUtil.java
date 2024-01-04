package com.app.psone.util;

import android.util.Log;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtil {
    private static final String TAG = DateUtil.class.getName();
    // Define a date format pattern (you can customize it)
    public static final String DATE_FORMAT_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String DATE_FORMAT_FILE_PATTERN = "yyyy-MM-dd_HHmmss";

    // Create a SimpleDateFormat instance using the pattern
    private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat(DATE_FORMAT_PATTERN);
    private static final SimpleDateFormat FILE_DATE_FORMATTER = new SimpleDateFormat(DATE_FORMAT_FILE_PATTERN);

    // Method to convert a Date object to a formatted date string
    public static String dateToString(Date date) {
        try {
            return DATE_FORMATTER.format(date);
        }catch (Exception e){
            e.printStackTrace();
            Log.w(TAG, "dateToString: Date date is null", e);
            return null;
        }
    }
    public static String dateToFilenameString(Date date) {
        try {
            return FILE_DATE_FORMATTER.format(date);
        }catch (Exception e){
            e.printStackTrace();
            Log.w(TAG, "dateToString: Date date is null", e);
            return null;
        }
    }
    public static String dateDefaultLocaleToFilenameString(Date date) {
        try {
            return new SimpleDateFormat(DATE_FORMAT_FILE_PATTERN, Locale.getDefault()).format(date);
            //new SimpleDateFormat(DATE_FORMAT_FILE_PATTERN, Locale.getDefault(), new Date());
            //return FILE_DATE_FORMATTER.format(date);
        }catch (Exception e){
            e.printStackTrace();
            Log.w(TAG, "dateToString: Date date is null", e);
            return null;
        }
    }

    public static String dateToFilenameString(long ms) {
        try {
            return DATE_FORMATTER.format(new Date(ms));
        }catch (Exception e){
            e.printStackTrace();
            Log.w(TAG, "dateToString: long ms date is null", e);
        }
        return "null";
    }

    public static String dateToString(long ms) {
        try {
            return DATE_FORMATTER.format(new Date(ms));
        }catch (Exception e){
            e.printStackTrace();
            Log.w(TAG, "dateToString: long ms date is null", e);
        }
        return "null";
    }


    // Method to convert a formatted date string to a Date object
    public static Date stringToDate(String dateString) throws ParseException {
        return DATE_FORMATTER.parse(dateString);
    }
}
