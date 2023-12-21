package itransport.tim.gisadmin;

import java.util.Calendar;

public class LogDate
{
  private String sysDay;
  private String sysMonth;
  private String sysYear;
  private String sysHour;
  private String sysMinute;
  private String sysSecond;
  private String sysMilliSecond;

  public LogDate()
  {
    Calendar localCalendar = Calendar.getInstance();
    this.sysDay = String.valueOf(localCalendar.get(5));
    this.sysMonth = String.valueOf(localCalendar.get(2) + 1);
    this.sysYear = String.valueOf(localCalendar.get(1));

    if (this.sysMonth.length() == 1) {
      this.sysMonth = new String("0").concat(this.sysMonth);
    }
    if (this.sysDay.length() == 1) {
      this.sysDay = new String("0").concat(this.sysDay);
    }
    this.sysHour = String.valueOf(Calendar.getInstance().get(11));

    this.sysMinute = String.valueOf(Calendar.getInstance().get(12));
    this.sysSecond = String.valueOf(Calendar.getInstance().get(13));
    this.sysMilliSecond = String.valueOf(Calendar.getInstance().get(14));

    if (this.sysHour.length() == 1)
      this.sysHour = new String("0").concat(this.sysHour);
    if (this.sysMinute.length() == 1)
      this.sysMinute = new String("0").concat(this.sysMinute);
    if (this.sysSecond.length() == 1)
      this.sysSecond = new String("0").concat(this.sysSecond);
    while (this.sysMilliSecond.length() < 3)
      this.sysMilliSecond = new String("0").concat(this.sysMilliSecond);
  }

  public String getHH_MM_SS()
  {
    return new String(this.sysHour.concat(":").concat(this.sysMinute).concat(":").concat(this.sysSecond));
  }

  public String getHH_MM_SS_MS()
  {
    return new String(getHH_MM_SS().concat(":").concat(this.sysMilliSecond));
  }

  public String getHHMMSS()
  {
    return new String(this.sysHour.concat(this.sysMinute).concat(this.sysSecond));
  }

  public String getYYYYMMDD()
  {
    return new String(this.sysYear.concat(this.sysMonth).concat(this.sysDay));
  }

  public String getMMDD()
  {
    return new String(this.sysMonth.concat(this.sysDay));
  }

  public String getHHMM()
  {
    return new String(this.sysHour.concat(this.sysMinute));
  }

  public String getYYYYMMDDHHMMSS()
  {
    return new String(getYYYYMMDD().concat(getHHMMSS()));
  }

  public String getDDMMYYYYHHMM() {
    return new String(getDDMMYYYY().concat(getHHMM()));
  }

  public String getDDMMYYYY()
  {
    return new String(this.sysDay.concat(this.sysMonth).concat(this.sysYear));
  }
}