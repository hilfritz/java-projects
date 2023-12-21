package itransport.oim.intf.kpe.persistent.history.vo;


/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class TravelTime {
  private String origin ;
  private long dateTime;
  private String destination;
  private short travelTime;

  public void setOrigin(String _origin) { this.origin = _origin; }
  public String getOrigin() { return this.origin; }

  public void setDateTime(long _dateTime) { this.dateTime = _dateTime; }
  public long getDateTime(){ return this.dateTime; }

  public void setDestination(String _destination) { this.destination = _destination; }
  public String getDestination() { return this.destination; }

  public void setTravelTime(short _travelTime) { this.travelTime = _travelTime; }
  public short getTravelTime(){ return this.travelTime; }
}




