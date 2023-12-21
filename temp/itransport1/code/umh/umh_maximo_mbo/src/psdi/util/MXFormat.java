// Decompiled by DJ v3.0.0.63 Copyright 2002 Atanas Neshkov  Date: 4/19/2011 6:11:59 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   MXFormat.java

package psdi.util;

import java.math.BigDecimal;
import java.text.*;
import java.util.*;
import psdi.mbo.MaximoDD;
import psdi.server.MXServer;

// Referenced classes of package psdi.util:
//            MXApplicationException

public class MXFormat
{

    public MXFormat()
    {
    }

    public static int stringToInt(String s)
        throws MXApplicationException
    {
        return stringToInt(s, Locale.getDefault());
    }

    public static int stringToInt(String s, Locale locale)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invalidnumber");
        if(isZero(s, locale))
            return 0;
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        numberformat.setParseIntegerOnly(true);
        Number number = null;
        try
        {
            number = numberformat.parse(s);
        }
        catch(ParseException parseexception)
        {
            throw new MXApplicationException("system", "invalidnumber");
        }
        return number.intValue();
    }

    public static long stringToLong(String s)
        throws MXApplicationException
    {
        return stringToLong(s, Locale.getDefault());
    }

    public static long stringToLong(String s, Locale locale)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invalidnumber");
        if(isZero(s, locale))
            return 0L;
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        numberformat.setParseIntegerOnly(true);
        Number number = null;
        try
        {
            number = numberformat.parse(s);
        }
        catch(ParseException parseexception)
        {
            throw new MXApplicationException("system", "invalidnumber");
        }
        return number.longValue();
    }

    private static boolean isZero(String s, Locale locale)
    {
        DecimalFormatSymbols decimalformatsymbols = new DecimalFormatSymbols(locale);
        for(int i = 0; i < s.length(); i++)
            if(s.charAt(i) != decimalformatsymbols.getDecimalSeparator() && s.charAt(i) != decimalformatsymbols.getGroupingSeparator() && s.charAt(i) != '0' && s.charAt(i) != decimalformatsymbols.getMinusSign())
                return false;

        return true;
    }

    public static String intToString(int i)
    {
        return intToString(i, Locale.getDefault());
    }

    public static String intToString(int i, Locale locale)
    {
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        return numberformat.format(i);
    }

    public static String longToString(long l)
    {
        return longToString(l, Locale.getDefault());
    }

    public static String longToString(long l, Locale locale)
    {
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        return numberformat.format(l);
    }

    public static double stringToAmount(String s)
        throws MXApplicationException
    {
        return stringToAmount(s, Locale.getDefault());
    }

    public static double stringToAmount(String s, Locale locale)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invalidnumber");
        if(isZero(s, locale))
            return 0.0D;
        try
        {
            return stringToDouble(s, locale);
        }
        catch(MXApplicationException mxapplicationexception)
        {
            throw new MXApplicationException("system", "invalidamount", new Object[] {
                s
            });
        }
    }

    public static String amountToString(double d)
    {
        return amountToString(d, 8, Locale.getDefault());
    }

    public static String amountToString(double d, int i, Locale locale)
    {
        return doubleToString(d, i, locale);
    }

    public static double stringToDouble(String s)
        throws MXApplicationException
    {
        return stringToDouble(s, Locale.getDefault());
    }

    public static double stringToDouble(String s, Locale locale)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invalidnumber");
        if(isZero(s, locale))
            return 0.0D;
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        Number number = null;
        try
        {
            ParsePosition parseposition = new ParsePosition(0);
            number = numberformat.parse(s, parseposition);
            if(parseposition.getIndex() != s.length())
                throw new ParseException("parseerror", 0);
        }
        catch(ParseException parseexception)
        {
            throw new MXApplicationException("system", "invalidnumber");
        }
        return number.doubleValue();
    }

    public static String doubleToString(double d)
    {
        return doubleToString(d, 8, Locale.getDefault());
    }

    public static String doubleToString(double d, Locale locale)
    {
        return doubleToString(d, 8, locale);
    }

    public static String doubleToString(double d, int i)
    {
        return doubleToString(d, i, Locale.getDefault());
    }

    public static String doubleToString(double d, int i, Locale locale)
    {
        NumberFormat numberformat = NumberFormat.getInstance(locale);
        numberformat.setMaximumFractionDigits(i);
        if(i != 8)
            numberformat.setMinimumFractionDigits(i);
        String s = "" + d;
        BigDecimal bigdecimal = new BigDecimal(s);
        bigdecimal = bigdecimal.setScale(i, 4);
        double d1 = bigdecimal.doubleValue();
        return numberformat.format(d1);
    }

    public static double durationToDouble(String s)
        throws MXApplicationException
    {
        return durationToDouble(s, Locale.getDefault());
    }

    public static double durationToDouble(String s, Locale locale)
        throws MXApplicationException
    {
        int i = 0;
        int j = 0;
        boolean flag = false;
        try
        {
            char c = (new DecimalFormatSymbols(locale)).getDecimalSeparator();
            if(s.indexOf(":") == -1)
                return stringToDouble(s, locale);
            if(s.indexOf(c) != -1)
                throw new MXApplicationException("system", "invalidduration", new Object[] {
                    s
                });
            if(s.startsWith("-"))
            {
                s = s.substring(1);
                flag = true;
            }
            StringTokenizer stringtokenizer = new StringTokenizer(s, ":");
            if(stringtokenizer.hasMoreTokens())
            {
                i = stringToInt(stringtokenizer.nextToken(), locale);
                if(stringtokenizer.hasMoreTokens())
                    j = stringToInt(stringtokenizer.nextToken(), locale);
                else
                if(s.startsWith(":"))
                {
                    j = i;
                    i = 0;
                }
            }
        }
        catch(MXApplicationException mxapplicationexception)
        {
            throw new MXApplicationException("system", "invalidduration", new Object[] {
                s
            });
        }
        double d = 0.0D;
        if(flag)
        {
            double d1 = (double)i + (double)j / 60D;
            String s1 = "-" + (new Double(d1)).toString();
            d = (new Double(s1)).doubleValue();
        } else
        {
            d = (double)i + (double)j / 60D;
        }
        return d;
    }

    public static String doubleToDuration(double d)
    {
        return doubleToDuration(d, Locale.getDefault());
    }

    public static String doubleToDuration(double d, Locale locale)
    {
        boolean flag = false;
        if(d < 0.0D)
        {
            d = Math.abs(d);
            flag = true;
        }
        int i = (int)d;
        int j = (int)Math.round((d - (double)i) * 60D);
        String s = null;
        if(j < 10)
            s = i + ":" + "0" + j;
        else
            s = i + ":" + j;
        if(flag)
            s = "-" + s;
        return s;
    }

    public static boolean stringToBoolean(String s)
        throws MXApplicationException
    {
        return stringToBoolean(s, Locale.getDefault());
    }

    public static boolean stringToBoolean(String s, Locale locale)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invalidyorn");
        if(s.equalsIgnoreCase("true"))
            return true;
        if(s.equalsIgnoreCase("false"))
            return false;
        if(s.equalsIgnoreCase(getStoreYesValue()))
            return true;
        if(s.equalsIgnoreCase(getStoreNoValue()))
            return false;
        if(s.equalsIgnoreCase(getDisplayYesValue(locale)))
            return true;
        if(s.equalsIgnoreCase(getDisplayNoValue(locale)))
            return false;
        else
            throw new MXApplicationException("system", "invalidyorn");
    }

    public static String booleanToString(boolean flag)
    {
        return booleanToString(flag, Locale.getDefault());
    }

    public static String booleanToString(boolean flag, Locale locale)
    {
        if(flag)
            return getDisplayYesValue(locale);
        else
            return getDisplayNoValue(locale);
    }

    public static Date stringToDate(String s)
        throws MXApplicationException
    {
        return stringToDate(s, Locale.getDefault(), TimeZone.getDefault());
    }

    public static Date stringToDate(String s, Locale locale)
        throws MXApplicationException
    {
        return stringToDate(s, locale, TimeZone.getDefault());
    }

    public static Date stringToDate(String s, Locale locale, TimeZone timezone)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invaliddate");
        try
        {
            String s1 = null;
            try
            {
                ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
                s1 = resourcebundle.getString("DISPLAYDATE");
            }
            catch(Exception exception1) { }
            if(s1 == null)
                s1 = ((SimpleDateFormat)DateFormat.getDateInstance(3, locale)).toPattern();
            SimpleDateFormat simpledateformat = new SimpleDateFormat(s1, locale);
            int ai[] = parseDateTime(s, locale, simpledateformat.toPattern());
            Calendar calendar = Calendar.getInstance(timezone, locale);
            calendar.setLenient(false);
            calendar.set(ai[2], ai[1] - 1, ai[0]);
            return calendar.getTime();
        }
        catch(Exception exception) { }
        try
        {
            return stringToDateTime(s, locale, timezone);
        }
        catch(MXApplicationException mxapplicationexception)
        {
            throw new MXApplicationException("system", "invaliddate");
        }
    }

    public static Date sqlWindowsStringToDateTime(String s)
        throws MXApplicationException
    {
        if(s == null)
            throw new MXApplicationException("system", "invaliddate");
        try
        {
            Locale locale = Locale.getDefault();
            TimeZone timezone = TimeZone.getDefault();
            int ai[] = parseDateTime(s.substring(0, 18), locale, "yyyy-MM-dd-HH.mm.ss");
            Calendar calendar = Calendar.getInstance(locale);
            calendar.setTimeZone(timezone);
            calendar.setLenient(false);
            calendar.set(5, ai[0]);
            calendar.set(2, ai[1] - 1);
            calendar.set(1, ai[2]);
            calendar.set(11, ai[3]);
            calendar.set(12, ai[4]);
            calendar.set(13, ai[5]);
            calendar.set(14, 0);
            return calendar.getTime();
        }
        catch(Exception exception)
        {
            throw new MXApplicationException("system", "invaliddatetime", exception);
        }
    }

    public static Date jmigStringToDateTime(String s)
        throws MXApplicationException
    {
        boolean flag = false;
        boolean flag1 = false;
        if(s == null)
            throw new MXApplicationException("system", "invaliddate");
        try
        {
            int k = (new Integer(s.substring(0, 4))).intValue();
            int l = (new Integer(s.substring(5, 7))).intValue() - 1;
            int i1 = (new Integer(s.substring(8, 10))).intValue();
            int j1 = (new Integer(s.substring(17, 19))).intValue();
            String s1 = s.substring(19, 20);
            int i;
            int j;
            if(s1.equals("-"))
            {
                i = (new Integer(s.substring(11, 13))).intValue() + (new Integer(s.substring(20, 22))).intValue();
                j = (new Integer(s.substring(14, 16))).intValue() + (new Integer(s.substring(22))).intValue();
            } else
            {
                i = (new Integer(s.substring(11, 13))).intValue() - (new Integer(s.substring(20, 22))).intValue();
                j = (new Integer(s.substring(14, 16))).intValue() - (new Integer(s.substring(22))).intValue();
            }
            GregorianCalendar gregoriancalendar = new GregorianCalendar();
            gregoriancalendar.setTime(new Date());
            int k1 = gregoriancalendar.get(15) / 0x36ee80;
            int l1 = (gregoriancalendar.get(15) / 60000) % 60;
            i += k1;
            j += l1;
            GregorianCalendar gregoriancalendar1 = new GregorianCalendar(k, l, i1, i, j, j1);
            return gregoriancalendar1.getTime();
        }
        catch(Exception exception)
        {
            try
            {
                return sqlWindowsStringToDateTime(s);
            }
            catch(Exception exception1)
            {
                throw new MXApplicationException("system", "invaliddatetime", exception);
            }
        }
    }

    public static String dateToString(Date date)
    {
        return dateToString(date, Locale.getDefault(), TimeZone.getDefault());
    }

    public static String dateToString(Date date, Locale locale)
    {
        return dateToString(date, locale, TimeZone.getDefault());
    }

    public static String dateToString(Date date, Locale locale, TimeZone timezone)
    {
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        calendar.set(5, date.getDate());
        calendar.set(2, date.getMonth());
        calendar.set(1, date.getYear() + 1900);
        String s = null;
        try
        {
            ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
            s = resourcebundle.getString("DISPLAYDATE");
        }
        catch(Exception exception) { }
        if(s == null)
            s = ((SimpleDateFormat)DateFormat.getDateInstance(3, locale)).toPattern();
        SimpleDateFormat simpledateformat = new SimpleDateFormat(s, locale);
        simpledateformat.setTimeZone(timezone);
        return simpledateformat.format(calendar.getTime());
    }

    public static Date stringToDateTime(String s)
        throws MXApplicationException
    {
        return stringToDateTime(s, Locale.getDefault(), TimeZone.getDefault());
    }

    public static Date stringToDateTime(String s, Locale locale)
        throws MXApplicationException
    {
        return stringToDateTime(s, locale, TimeZone.getDefault());
    }

    public static Date stringToDateTime(String s, Locale locale, TimeZone timezone)
        throws MXApplicationException
    {
        try
        {
            String s1 = null;
            String s2 = null;
            ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
            try
            {
                s2 = resourcebundle.getString("DISPLAYDATE");
            }
            catch(Exception exception2) { }
            try
            {
                s1 = resourcebundle.getString("PARSETIME");
            }
            catch(Exception exception3) { }
            if(s2 == null)
                s2 = ((SimpleDateFormat)DateFormat.getDateInstance(3, locale)).toPattern();
            if(s1 == null)
                s1 = ((SimpleDateFormat)DateFormat.getTimeInstance(2, locale)).toPattern();
            SimpleDateFormat simpledateformat = new SimpleDateFormat(s2 + " " + s1, locale);
            int ai[] = parseDateTime(s, locale, simpledateformat.toPattern());
            Calendar calendar = Calendar.getInstance(locale);
            calendar.setTimeZone(timezone);
            calendar.setLenient(false);
            calendar.set(5, ai[0]);
            calendar.set(2, ai[1] - 1);
            calendar.set(1, ai[2]);
            calendar.set(11, ai[3]);
            calendar.set(12, ai[4]);
            calendar.set(13, ai[5]);
            calendar.set(14, 0);
            return calendar.getTime();
        }
        catch(Exception exception) { }
        try
        {
            return jmigStringToDateTime(s);
        }
        catch(Exception exception1)
        {
            throw new MXApplicationException("system", "invaliddatetime");
        }
    }

    public static String dateTimeToParseString(Date date)
    {
        return dateTimeToParseString(date, Locale.getDefault(), TimeZone.getDefault());
    }

    public static String dateTimeToParseString(Date date, Locale locale)
    {
        return dateTimeToParseString(date, locale, TimeZone.getDefault());
    }

    public static String dateTimeToParseString(Date date, Locale locale, TimeZone timezone)
    {
        String s = null;
        String s1 = null;
        ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
        try
        {
            s1 = resourcebundle.getString("DISPLAYDATE");
        }
        catch(Exception exception) { }
        try
        {
            s = resourcebundle.getString("PARSETIME");
        }
        catch(Exception exception1) { }
        if(s1 == null)
            s1 = ((SimpleDateFormat)DateFormat.getDateInstance(3, locale)).toPattern();
        if(s1.indexOf("yyyy") == -1)
        {
            int i = s1.indexOf("yy");
            if(i > -1)
            {
                StringBuffer stringbuffer = new StringBuffer(s1);
                stringbuffer.insert(i, "yy");
                s1 = stringbuffer.toString();
            }
        }
        if(s == null)
            s = ((SimpleDateFormat)DateFormat.getTimeInstance(2, locale)).toPattern();
        SimpleDateFormat simpledateformat = new SimpleDateFormat(s1 + " " + s, locale);
        simpledateformat.setTimeZone(timezone);
        return simpledateformat.format(date);
    }

    public static String dateTimeToString(Date date)
    {
        return dateTimeToString(date, Locale.getDefault(), TimeZone.getDefault());
    }

    public static String dateTimeToString(Date date, Locale locale)
    {
        return dateTimeToString(date, locale, TimeZone.getDefault());
    }

    public static String dateTimeToString(Date date, Locale locale, TimeZone timezone)
    {
        String s = null;
        String s1 = null;
        ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
        try
        {
            s1 = resourcebundle.getString("DISPLAYDATE");
        }
        catch(Exception exception) { }
        try
        {
            s = resourcebundle.getString("DISPLAYTIME");
        }
        catch(Exception exception1) { }
        if(s1 == null)
            s1 = ((SimpleDateFormat)DateFormat.getDateInstance(3, locale)).toPattern();
        if(s == null)
            s = ((SimpleDateFormat)DateFormat.getTimeInstance(3, locale)).toPattern();
        SimpleDateFormat simpledateformat = new SimpleDateFormat(s1 + " " + s, locale);
        simpledateformat.setTimeZone(timezone);
        return simpledateformat.format(date);
    }

    public static String dateTimeToSQLString(Date date)
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpledateformat.setTimeZone(TimeZone.getDefault());
        return simpledateformat.format(date);
    }

    public static String dateToSQLString(Date date)
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd");
        simpledateformat.setTimeZone(TimeZone.getDefault());
        return simpledateformat.format(date);
    }

    public static String timeToSQLString(Date date)
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("HH:mm:ss");
        simpledateformat.setTimeZone(TimeZone.getDefault());
        return simpledateformat.format(date);
    }

    public static Date stringToTime(String s)
        throws MXApplicationException
    {
        return stringToTime(s, Locale.getDefault(), TimeZone.getDefault());
    }

    public static Date stringToTime(String s, Locale locale)
        throws MXApplicationException
    {
        return stringToTime(s, locale, TimeZone.getDefault());
    }

    public static Date stringToTime(String s, Locale locale, TimeZone timezone)
        throws MXApplicationException
    {
        boolean flag = false;
        try
        {
            String s1 = null;
            try
            {
                ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
                s1 = resourcebundle.getString("PARSETIME");
            }
            catch(Exception exception1) { }
            if(s1 == null)
                s1 = ((SimpleDateFormat)DateFormat.getTimeInstance(2, locale)).toPattern();
            SimpleDateFormat simpledateformat = new SimpleDateFormat(s1, locale);
            int ai[] = parseDateTime(s, locale, simpledateformat.toPattern());
            if(ai[3] > 24)
                flag = true;
            Calendar calendar = Calendar.getInstance(locale);
            calendar.setTimeZone(timezone);
            calendar.setLenient(false);
            calendar.set(5, 1);
            calendar.set(2, 0);
            calendar.set(1, 1970);
            calendar.set(11, ai[3]);
            calendar.set(12, ai[4]);
            calendar.set(13, ai[5]);
            calendar.set(14, 0);
            return calendar.getTime();
        }
        catch(Exception exception) { }
        try
        {
            if(flag)
                throw new MXApplicationException("system", "invalidtime");
            else
                return stringToDateTime(s, locale, timezone);
        }
        catch(MXApplicationException mxapplicationexception)
        {
            throw new MXApplicationException("system", "invalidtime");
        }
    }

    public static String timeToParsetring(Date date)
    {
        return timeToParseString(date, Locale.getDefault(), TimeZone.getDefault());
    }

    public static String timeToParseString(Date date, Locale locale)
    {
        return timeToParseString(date, locale, TimeZone.getDefault());
    }

    public static String timeToParseString(Date date, Locale locale, TimeZone timezone)
    {
        String s = null;
        try
        {
            ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
            s = resourcebundle.getString("PARSETIME");
        }
        catch(Exception exception) { }
        if(s == null)
            s = ((SimpleDateFormat)DateFormat.getTimeInstance(2, locale)).toPattern();
        SimpleDateFormat simpledateformat = new SimpleDateFormat(s, locale);
        simpledateformat.setTimeZone(timezone);
        return simpledateformat.format(date);
    }

    public static String timeToString(Date date)
    {
        return timeToString(date, Locale.getDefault(), TimeZone.getDefault());
    }

    public static String timeToString(Date date, Locale locale)
    {
        return timeToString(date, locale, TimeZone.getDefault());
    }

    public static String timeToString(Date date, Locale locale, TimeZone timezone)
    {
        String s = null;
        try
        {
            ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
            s = resourcebundle.getString("DISPLAYTIME");
        }
        catch(Exception exception) { }
        if(s == null)
            s = ((SimpleDateFormat)DateFormat.getTimeInstance(3, locale)).toPattern();
        SimpleDateFormat simpledateformat = new SimpleDateFormat(s, locale);
        simpledateformat.setTimeZone(timezone);
        return simpledateformat.format(date);
    }

    public static Date getDateOnly(Date date)
    {
        GregorianCalendar gregoriancalendar = new GregorianCalendar();
        gregoriancalendar.setTime(date);
        gregoriancalendar.set(11, 0);
        gregoriancalendar.set(12, 0);
        gregoriancalendar.set(13, 0);
        gregoriancalendar.set(14, 0);
        return gregoriancalendar.getTime();
    }

    public static int getMaxTypeAsInt(String s)
    {
        if(s.equals("DATE"))
            return 3;
        if(s.equals("DATETIME"))
            return 4;
        if(s.equals("TIME"))
            return 5;
        if(s.equals("UPPER"))
            return 1;
        if(s.equals("LOWER"))
            return 2;
        if(s.equals("ALN"))
            return 0;
        if(s.equals("SMALLINT"))
            return 6;
        if(s.equals("INTEGER"))
            return 6;
        if(s.equals("FLOAT"))
            return 8;
        if(s.equals("DECIMAL"))
            return 9;
        if(s.equals("DURATION"))
            return 10;
        if(s.equals("AMOUNT"))
            return 11;
        if(s.equals("YORN"))
            return 12;
        if(s.equals("GL"))
            return 13;
        return !s.equals("LONGALN") ? -1 : 14;
    }

    private static int[] parseDateTime(String s, Locale locale, String s1)
        throws MXApplicationException
    {
        boolean flag = false;
        boolean flag1 = false;
        int ai[] = {
            0, 0, 0, 0, 0, 0
        };
        int i = 0;
        String s2 = null;
        DateFormatSymbols dateformatsymbols = new DateFormatSymbols(locale);
        String as[] = dateformatsymbols.getAmPmStrings();
        for(int j = 0; j < as.length; j++)
            if(s.indexOf(as[j].toUpperCase()) > -1 || s.indexOf(as[j].toLowerCase()) > -1)
                s2 = as[j];

        StringBuffer stringbuffer = new StringBuffer(s);
        if(s2 != null)
        {
            int k = s.indexOf(s2);
            if(k > -1 && stringbuffer.charAt(k + 1) != ' ' && k + s2.length() < s.length())
                stringbuffer.insert(k + s2.length(), ' ');
        }
        for(StringTokenizer stringtokenizer = new StringTokenizer(stringbuffer.toString(), " /-.:"); stringtokenizer.hasMoreTokens();)
        {
            String s3 = stringtokenizer.nextToken();
            int j1;
            int l1;
            try
            {
                int l = tokenToPosition(i, s1);
                ai[l] = stringToInt(s3, locale);
                if(l == 2)
                    flag = true;
            }
            catch(MXApplicationException mxapplicationexception)
            {
                if((j1 = stringToAmPm(s3, locale)) != -1)
                {
                    flag1 = true;
                    if(ai[3] > 0 && ai[3] <= 12)
                    {
                        if(ai[3] == 12)
                            ai[3] -= 12;
                        ai[3] += j1 * 12;
                    } else
                    {
                        throw new MXApplicationException("system", "invaliddate");
                    }
                } else
                if((l1 = stringToMonth(s3, locale)) != -1)
                {
                    if(ai[1] != 0)
                        ai[0] = ai[1];
                    ai[1] = l1;
                } else
                {
                    throw new MXApplicationException("system", "invaliddate");
                }
            }
            i++;
        }

        if(s2 != null && !flag1)
            throw new MXApplicationException("system", "invaliddate");
        Calendar calendar = Calendar.getInstance(locale);
        calendar.setTime(new Date());
        if(ai[1] != 0 && ai[0] == 0 && ai[2] == 0)
        {
            ai[0] = ai[1];
            ai[1] = 0;
        } else
        if(ai[2] != 0 && ai[0] == 0 && ai[1] == 0)
        {
            ai[0] = ai[2];
            ai[2] = 0;
            flag = false;
        }
        if(ai[1] == 0)
            ai[1] = calendar.get(2) + 1;
        if(!flag)
            ai[2] = calendar.get(1);
        else
        if(ai[2] < 100)
        {
            int i1 = calendar.get(1) % 100;
            int k1 = (calendar.get(1) / 100) * 100;
            if(i1 >= 0 && i1 <= 49 && ai[2] >= 0 && ai[2] <= 49)
                ai[2] += k1;
            else
            if(i1 >= 50 && i1 <= 99 && ai[2] >= 0 && ai[2] <= 49)
                ai[2] += k1 + 100;
            else
            if(i1 >= 0 && i1 <= 49 && ai[2] >= 50 && ai[2] <= 99)
                ai[2] += k1 - 100;
            else
            if(i1 >= 50 && i1 <= 99 && ai[2] >= 50 && ai[2] <= 99)
                ai[2] += k1;
        } else
        if(ai[2] > 9999 || ai[2] <= 999)
            throw new MXApplicationException("system", "invaliddate");
        return ai;
    }

    private static int stringToAmPm(String s, Locale locale)
    {
        DateFormatSymbols dateformatsymbols = new DateFormatSymbols(locale);
        s = s.toUpperCase();
        String as[] = dateformatsymbols.getAmPmStrings();
        for(int i = 0; i < as.length; i++)
            if(s.equals(as[i].toUpperCase()))
                return i;

        return -1;
    }

    private static int stringToMonth(String s, Locale locale)
    {
        DateFormatSymbols dateformatsymbols = new DateFormatSymbols(locale);
        s = s.toUpperCase();
        String as[] = dateformatsymbols.getShortMonths();
        for(int i = 0; i < as.length; i++)
            if(s.equals(as[i].toUpperCase()))
                return i + 1;

        String as1[] = dateformatsymbols.getMonths();
        for(int j = 0; j < as1.length; j++)
            if(s.equals(as1[j].toUpperCase()))
                return j + 1;

        return -1;
    }

    private static int tokenToPosition(int i, String s)
    {
        StringTokenizer stringtokenizer = new StringTokenizer(s, " /-.:");
        for(int j = 0; stringtokenizer.hasMoreTokens(); j++)
        {
            String s1 = stringtokenizer.nextToken();
            if(s1.indexOf('d') != -1 && j == i)
                return 0;
            if(s1.indexOf('M') != -1 && j == i)
                return 1;
            if(s1.indexOf('y') != -1 && j == i)
                return 2;
            if(s1.indexOf('H') != -1 && j == i)
                return 3;
            if(s1.indexOf('h') != -1 && j == i)
                return 3;
            if(s1.indexOf('m') != -1 && j == i)
                return 4;
            if(s1.indexOf('s') != -1 && j == i)
                return 5;
        }

        return -1;
    }

    public static String getStoreYesValue()
    {
        String s = "Y";
        try
        {
            s = MXServer.getMXServer().getMaximoDD().getStoreYesValue();
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
        return s;
    }

    public static String getStoreNoValue()
    {
        String s = "N";
        try
        {
            s = MXServer.getMXServer().getMaximoDD().getStoreNoValue();
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
        return s;
    }

    public static String getDisplayYesValue(Locale locale)
    {
        ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
        return resourcebundle.getString("YES");
    }

    public static String getDisplayNoValue(Locale locale)
    {
        ResourceBundle resourcebundle = ResourceBundle.getBundle("resources.defaults.setting", locale);
        return resourcebundle.getString("NO");
    }

    public static String convertToStoreYNValue(String s, Locale locale)
    {
        try
        {
            boolean flag = stringToBoolean(s, locale);
            if(flag)
                return getStoreYesValue();
            else
                return getStoreNoValue();
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
        return s;
    }

    public static final int ALN = 0;
    public static final int UPPER = 1;
    public static final int LOWER = 2;
    public static final int DATE = 3;
    public static final int DATETIME = 4;
    public static final int TIME = 5;
    public static final int INTEGER = 6;
    public static final int SMALLINT = 7;
    public static final int FLOAT = 8;
    public static final int DECIMAL = 9;
    public static final int DURATION = 10;
    public static final int AMOUNT = 11;
    public static final int YORN = 12;
    public static final int GL = 13;
    public static final int LONGALN = 14;
    public static final int UDTYPE = 99;
    public static final int UNLIMITEDPLACES = 8;
    public static final String TIMESEP = ":";
    public static final String DATESEP = "/";
    public static final char YEARCHAR = 121;
    public static final char MONTHCHAR = 77;
    public static final char DAYCHAR = 100;
    public static final char AMCHAR = 97;
    public static final char MINCHAR = 109;
    public static final char HOUR24CHAR = 72;
    public static final char HOUR12CHAR = 104;
    public static final char SECONDCHAR = 115;
    public static final String SEPERATORS = " /-.:";
    public static final double MINSPERHOUR = 60D;
}