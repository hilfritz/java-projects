package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/je1_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JE1TrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/JE1TrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JE1TrafficMeasure {
  ...
};
 * </pre>
 */
public final class JE1TrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public long dateTime;
  
  public int LinkID;
  
  public float averageSpeed;
  
  public int Volume;
  
  public float Occupancy;

  public JE1TrafficMeasure () {
  }

  public JE1TrafficMeasure (final long dateTime, 
                            final int LinkID, 
                            final float averageSpeed, 
                            final int Volume, 
                            final float Occupancy) {
    this.dateTime = dateTime;
    this.LinkID = LinkID;
    this.averageSpeed = averageSpeed;
    this.Volume = Volume;
    this.Occupancy = Occupancy;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.JE1TrafficMeasure {");
    _ret.append("\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("int LinkID=");
    _ret.append(LinkID);
    _ret.append(",\n");
    _ret.append("float averageSpeed=");
    _ret.append(averageSpeed);
    _ret.append(",\n");
    _ret.append("int Volume=");
    _ret.append(Volume);
    _ret.append(",\n");
    _ret.append("float Occupancy=");
    _ret.append(Occupancy);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.JE1TrafficMeasure) {
      final itransport.JE1TrafficMeasure obj = (itransport.JE1TrafficMeasure)o;
      boolean res = true;
      do {
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.LinkID == obj.LinkID;
        if (!res) break;
        res = this.averageSpeed == obj.averageSpeed;
        if (!res) break;
        res = this.Volume == obj.Volume;
        if (!res) break;
        res = this.Occupancy == obj.Occupancy;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
