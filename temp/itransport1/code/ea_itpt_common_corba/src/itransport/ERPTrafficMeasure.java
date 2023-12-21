package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/erp_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ERPTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ERPTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ERPTrafficMeasure {
  ...
};
 * </pre>
 */
public final class ERPTrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public long dateTime;
  
  public int LinkID;
  
  public int AverageSpeed;
  
  public int Volume;
  
  public float Occupancy;

  public ERPTrafficMeasure () {
  }

  public ERPTrafficMeasure (final long dateTime, 
                            final int LinkID, 
                            final int AverageSpeed, 
                            final int Volume, 
                            final float Occupancy) {
    this.dateTime = dateTime;
    this.LinkID = LinkID;
    this.AverageSpeed = AverageSpeed;
    this.Volume = Volume;
    this.Occupancy = Occupancy;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ERPTrafficMeasure {");
    _ret.append("\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("int LinkID=");
    _ret.append(LinkID);
    _ret.append(",\n");
    _ret.append("int AverageSpeed=");
    _ret.append(AverageSpeed);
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

    if (o instanceof itransport.ERPTrafficMeasure) {
      final itransport.ERPTrafficMeasure obj = (itransport.ERPTrafficMeasure)o;
      boolean res = true;
      do {
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.LinkID == obj.LinkID;
        if (!res) break;
        res = this.AverageSpeed == obj.AverageSpeed;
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
