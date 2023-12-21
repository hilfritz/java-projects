package itransport.library.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: DateUtil class represents Date related operation </p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class DateUtil{
  private static Calendar calendar    = Calendar.getInstance();
  private static Calendar secCalendar = Calendar.getInstance();
  private static Date current      ;
  private static Logger logger = Logger.getLogger(DateUtil.class);

  public final static int DATE1_EQUAL_DATE2    =  0 ;
  public final static int DATE1_AFTER_DATE2    =  1 ;
  public final static int DATE1_BEFORE_DATE2   =  2 ;
  public final static int DATE_COMPARE_ERROR   =  3 ;

  /**
   * compare the two dates passed <br>
   * <code>if date1 > date2 return 1</code><br>
   * <code>if date1 = date2 return 0</code><br>
   * <code>if date1 < date2 return 2</code><br>
   * <code>Exception Thrown : return 3</code>
   *
   * @param date1 Date
   * @param date2 Date
   * @return int
   */
  public static int compare(Date date1, Date date2){
    calendar.setTime(date1);
    secCalendar.setTime(date2);

    return compare(calendar, secCalendar);
  }

  public static int compare(Calendar first, Calendar second){
    try{
      if (first.equals(second))
        return DATE1_EQUAL_DATE2;
      if (first.after(second))
        return DATE1_AFTER_DATE2;
      if (first.before(second))
        return DATE1_BEFORE_DATE2;
    }catch(Exception e){
      logger.error("compare Error", e);
      return DATE_COMPARE_ERROR;
    }
    return DATE_COMPARE_ERROR;
  }

  public static int compare(int firstDay, int firstMonth, int firstYear,
                            int secondDay,int secondMonth, int secondYear)
  {
    calendar.set(firstYear, (firstMonth - 1), firstDay);
    secCalendar.set(secondYear, (secondMonth - 1), secondDay);

    return compare(calendar, secCalendar);
  }

  /**
   * convert passed Calendar Object to a format string.
   *
   * @param calendar Calendar
   * @param format String
   * @return String
   * */
  public static String format(Calendar calendar, String format) {
    String result = "";
    try{
      Date date = calendar.getTime();
      result = format(date, format);
    }catch(Exception e){
      logger.error("format Error ", e);
    }
    return result;
  }

  /**
   * Convert passed date to a format string.
   *
   * @param date Date
   * @param format String
   * @return String
   * */
  public static String format(Date date, String format){
    String result = "";
    try{
      SimpleDateFormat dateFormat = new SimpleDateFormat(format);
      result = dateFormat.format(date);
    }catch(Exception e){
      logger.error("format Error", e);
    }
    return result;
  }

  public static Date toDate(long date){
    return new Date(date);
  }

  /**
   * get minute based on the Calendar passed in
   *
   * @param calendar Calendar
   * @return int
   * */
  public static int getMinute(Calendar calendar){
    return calendar.get(Calendar.MINUTE);
  }

  /**
   * get second based on the Calendar passed in
   *
   * @param calendar Calendar
   * @return int
   * */
  public static int getSecond(Calendar calendar){
    return calendar.get(Calendar.SECOND);
  }

  /**
   * get minute based on the Date passed in
   *
   * @param date Date
   * @return int
   * */
  public static int getMinute(Date date){
    calendar.setTime(date);
    return getMinute(calendar);
  }

  /**
   * get second based on the Date passed in
   *
   * @param date Date
   * @return int
   * */
  public static int getSecond(Date date)
  {
    calendar.setTime(date);
    return getSecond(calendar);
  }


  /**
   * get day based on the Calendar passed in
   *
   * @param calendar Calendar
   * @return int
   * */
  public static int getDay(Calendar calendar)
  {
    return calendar.get(Calendar.DATE);
  }

  /**
   * get day based on the Date passed in
   *
   * @param date Date
   * @return int
   * */
  public static int getDay(Date date)
  {
    calendar.setTime(date);
    return getDay(calendar);
  }

  /**
   * get month based on the Calendar passed in
   *
   * @param calendar Calendar
   * @return int
   * */
  public static int getMonth(Calendar calendar)
  {
    return (calendar.get(Calendar.MONTH) + 1);
  }

  /**
   * get month based on the Date passed in
   *
   * @param date Date
   * @return int
   * */
  public static int getMonth(Date date)
  {
    calendar.setTime(date);
    return getMonth(calendar);
  }

  /**
   * get year based on the Calendar passed in
   *
   * @param calendar Calendar
   * @return int
   * */
  public static int getYear(Calendar calendar)
  {
    return calendar.get(Calendar.YEAR);
  }

  /**
   * get year based on the Date passed in
   *
   * @param date Date
   * @return int
   * */
  public static int getYear(Date date)
  {
    calendar.setTime(date);
    return getYear(calendar);
  }

  /**
   * get current minute
   *
   * @return int
   * */
  public static int getCurrentMinute()
  {
    current = new Date();
    return getMinute(current);
  }

  /**
   * get current second
   *
   * @return int
   * */
  public static int getCurrentSecond()
  {
    current = new Date();
    return getSecond(current);
  }

  /**
   * get current day
   *
   * @return int
   * */
  public static int getCurrentDay()
  {
    current = new Date();
    return  getDay(current);
  }

  /**
   * get current month
   *
   * @return int
   * */
  public static int getCurrentMonth()
  {
    current = new Date();
    return getMonth(current);
  }

  /**
   * get current year
   *
   * @return int
   * */
  public static int getCurrentYear()
  {
    current = new Date();
    return getYear(current);
  }

//  public static void main(String[] args){
//    /*calendar.setTime(new Date());
//
//    System.out.println("Before Calendar is : " + getMonth(calendar) + "-" +
//                       getDay(calendar) + "-" + getYear(calendar));
//
//    System.out.println(calendar.toString());
//
//
//    calendar.setTime(new Date(System.currentTimeMillis() + 100000000000l));
//    System.err.println("Before Calendar is : " + getMonth(calendar) + "-" +
//                       getDay(calendar) + "-" + getYear(calendar));
//    System.err.println(calendar.toString());*/
//    //try {
//
//      /*InetAddress[] add = InetAddress.getAllByName("Taoyang");
//             for(int i = 0 ; i < add.length ; i ++)
//        System.out.println("::" + add[i]);
//             InetAddress address = InetAddress.getLocalHost();
//             System.err.println("HostName is : " + address.getHostName());
//           System.err.println("Host Address is : " + address.getHostAddress());
//             System.err.println("ToString is : " + address.toString());
//             System.err.println("Latest is : " + address.getByName("Taoyang").isMulticastAddress());
//             Socket s = new Socket("localhost", 80);
//             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
//             boolean more = true;
//             while(more){
//        String line = in.readLine();
//        if(line == null) more = false;
//        else
//          System.out.println(line);
//             }
//           }
//           catch (IOException ex) {
//             logger.error("Socket Error", ex);
//           }*/
//      try{
//        ServerSocket s = new ServerSocket(8189);
//        Socket incoming = s.accept();
//        BufferedReader in =
//            new BufferedReader(new InputStreamReader(incoming.getInputStream()));
//        PrintWriter out = new PrintWriter(incoming.getOutputStream(), true);
//        out.println("hello! Enter Bye to exit.");
//        boolean done = false;
//        while (!done) {
//          String line = in.readLine();
//          if (line == null)
//            done = true;
//          else {
//            out.println("Echo: " + line);
//            if (line.trim().equals("BYE"))
//              done = true;
//          }
//        }
//        incoming.close();
//      }catch(Exception e){
//        System.out.println(e);
//      }
//    }
}