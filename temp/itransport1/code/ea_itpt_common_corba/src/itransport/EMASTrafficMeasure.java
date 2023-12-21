package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/EMASTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASTrafficMeasure {
  ...
};
 * </pre>
 */
public final class EMASTrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public int LinkId;
  
  public long dateTime;
  
  public java.lang.String countingStation;
  
  public short FlowForAllVehicles;
  
  public float AverageOccupancyRate;
  
  public short AverageSpeed;
  
  public short AverageHeadway;
  
  public short AverageDelay;
  
  public short AverageVehicleLength;
  
  public short FlowOfClass1Vehicle;
  
  public short FlowOfClass2Vehicle;
  
  public short FlowOfClass3Vehicle;
  
  public short FlowOfClass4Vehicle;
  
  public short FlowOfClass5Vehicle;

  public EMASTrafficMeasure () {
    countingStation = "";
  }

  public EMASTrafficMeasure (final int LinkId, 
                             final long dateTime, 
                             final java.lang.String countingStation, 
                             final short FlowForAllVehicles, 
                             final float AverageOccupancyRate, 
                             final short AverageSpeed, 
                             final short AverageHeadway, 
                             final short AverageDelay, 
                             final short AverageVehicleLength, 
                             final short FlowOfClass1Vehicle, 
                             final short FlowOfClass2Vehicle, 
                             final short FlowOfClass3Vehicle, 
                             final short FlowOfClass4Vehicle, 
                             final short FlowOfClass5Vehicle) {
    this.LinkId = LinkId;
    this.dateTime = dateTime;
    this.countingStation = countingStation;
    this.FlowForAllVehicles = FlowForAllVehicles;
    this.AverageOccupancyRate = AverageOccupancyRate;
    this.AverageSpeed = AverageSpeed;
    this.AverageHeadway = AverageHeadway;
    this.AverageDelay = AverageDelay;
    this.AverageVehicleLength = AverageVehicleLength;
    this.FlowOfClass1Vehicle = FlowOfClass1Vehicle;
    this.FlowOfClass2Vehicle = FlowOfClass2Vehicle;
    this.FlowOfClass3Vehicle = FlowOfClass3Vehicle;
    this.FlowOfClass4Vehicle = FlowOfClass4Vehicle;
    this.FlowOfClass5Vehicle = FlowOfClass5Vehicle;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EMASTrafficMeasure {");
    _ret.append("\n");
    _ret.append("int LinkId=");
    _ret.append(LinkId);
    _ret.append(",\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String countingStation=");
    _ret.append(countingStation != null?'\"' + countingStation + '\"':null);
    _ret.append(",\n");
    _ret.append("short FlowForAllVehicles=");
    _ret.append(FlowForAllVehicles);
    _ret.append(",\n");
    _ret.append("float AverageOccupancyRate=");
    _ret.append(AverageOccupancyRate);
    _ret.append(",\n");
    _ret.append("short AverageSpeed=");
    _ret.append(AverageSpeed);
    _ret.append(",\n");
    _ret.append("short AverageHeadway=");
    _ret.append(AverageHeadway);
    _ret.append(",\n");
    _ret.append("short AverageDelay=");
    _ret.append(AverageDelay);
    _ret.append(",\n");
    _ret.append("short AverageVehicleLength=");
    _ret.append(AverageVehicleLength);
    _ret.append(",\n");
    _ret.append("short FlowOfClass1Vehicle=");
    _ret.append(FlowOfClass1Vehicle);
    _ret.append(",\n");
    _ret.append("short FlowOfClass2Vehicle=");
    _ret.append(FlowOfClass2Vehicle);
    _ret.append(",\n");
    _ret.append("short FlowOfClass3Vehicle=");
    _ret.append(FlowOfClass3Vehicle);
    _ret.append(",\n");
    _ret.append("short FlowOfClass4Vehicle=");
    _ret.append(FlowOfClass4Vehicle);
    _ret.append(",\n");
    _ret.append("short FlowOfClass5Vehicle=");
    _ret.append(FlowOfClass5Vehicle);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EMASTrafficMeasure) {
      final itransport.EMASTrafficMeasure obj = (itransport.EMASTrafficMeasure)o;
      boolean res = true;
      do {
        res = this.LinkId == obj.LinkId;
        if (!res) break;
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.countingStation == obj.countingStation ||
         (this.countingStation != null && obj.countingStation != null && this.countingStation.equals(obj.countingStation));
        if (!res) break;
        res = this.FlowForAllVehicles == obj.FlowForAllVehicles;
        if (!res) break;
        res = this.AverageOccupancyRate == obj.AverageOccupancyRate;
        if (!res) break;
        res = this.AverageSpeed == obj.AverageSpeed;
        if (!res) break;
        res = this.AverageHeadway == obj.AverageHeadway;
        if (!res) break;
        res = this.AverageDelay == obj.AverageDelay;
        if (!res) break;
        res = this.AverageVehicleLength == obj.AverageVehicleLength;
        if (!res) break;
        res = this.FlowOfClass1Vehicle == obj.FlowOfClass1Vehicle;
        if (!res) break;
        res = this.FlowOfClass2Vehicle == obj.FlowOfClass2Vehicle;
        if (!res) break;
        res = this.FlowOfClass3Vehicle == obj.FlowOfClass3Vehicle;
        if (!res) break;
        res = this.FlowOfClass4Vehicle == obj.FlowOfClass4Vehicle;
        if (!res) break;
        res = this.FlowOfClass5Vehicle == obj.FlowOfClass5Vehicle;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
