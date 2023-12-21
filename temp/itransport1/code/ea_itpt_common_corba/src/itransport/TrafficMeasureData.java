package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficMeasureData
 * <li> <b>Repository Id</b> IDL:itransport/TrafficMeasureData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TrafficMeasureData {
  ...
};
 * </pre>
 */
public final class TrafficMeasureData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public long detTime;
  
  public short laneID;
  
  public short laneType;
  
  public short measureType;
  
  public float averageSpeed;
  
  public short averageOccupancy;
  
  public float averageHeadway;
  
  public int volume;
  
  public short classCount0;
  
  public short classCount1;
  
  public short classCount2;
  
  public short classCount3;
  
  public short classCount4;

  public TrafficMeasureData () {
    equipID = "";
  }

  public TrafficMeasureData (final java.lang.String equipID, 
                             final long detTime, 
                             final short laneID, 
                             final short laneType, 
                             final short measureType, 
                             final float averageSpeed, 
                             final short averageOccupancy, 
                             final float averageHeadway, 
                             final int volume, 
                             final short classCount0, 
                             final short classCount1, 
                             final short classCount2, 
                             final short classCount3, 
                             final short classCount4) {
    this.equipID = equipID;
    this.detTime = detTime;
    this.laneID = laneID;
    this.laneType = laneType;
    this.measureType = measureType;
    this.averageSpeed = averageSpeed;
    this.averageOccupancy = averageOccupancy;
    this.averageHeadway = averageHeadway;
    this.volume = volume;
    this.classCount0 = classCount0;
    this.classCount1 = classCount1;
    this.classCount2 = classCount2;
    this.classCount3 = classCount3;
    this.classCount4 = classCount4;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TrafficMeasureData {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("short laneID=");
    _ret.append(laneID);
    _ret.append(",\n");
    _ret.append("short laneType=");
    _ret.append(laneType);
    _ret.append(",\n");
    _ret.append("short measureType=");
    _ret.append(measureType);
    _ret.append(",\n");
    _ret.append("float averageSpeed=");
    _ret.append(averageSpeed);
    _ret.append(",\n");
    _ret.append("short averageOccupancy=");
    _ret.append(averageOccupancy);
    _ret.append(",\n");
    _ret.append("float averageHeadway=");
    _ret.append(averageHeadway);
    _ret.append(",\n");
    _ret.append("int volume=");
    _ret.append(volume);
    _ret.append(",\n");
    _ret.append("short classCount0=");
    _ret.append(classCount0);
    _ret.append(",\n");
    _ret.append("short classCount1=");
    _ret.append(classCount1);
    _ret.append(",\n");
    _ret.append("short classCount2=");
    _ret.append(classCount2);
    _ret.append(",\n");
    _ret.append("short classCount3=");
    _ret.append(classCount3);
    _ret.append(",\n");
    _ret.append("short classCount4=");
    _ret.append(classCount4);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TrafficMeasureData) {
      final itransport.TrafficMeasureData obj = (itransport.TrafficMeasureData)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.laneID == obj.laneID;
        if (!res) break;
        res = this.laneType == obj.laneType;
        if (!res) break;
        res = this.measureType == obj.measureType;
        if (!res) break;
        res = this.averageSpeed == obj.averageSpeed;
        if (!res) break;
        res = this.averageOccupancy == obj.averageOccupancy;
        if (!res) break;
        res = this.averageHeadway == obj.averageHeadway;
        if (!res) break;
        res = this.volume == obj.volume;
        if (!res) break;
        res = this.classCount0 == obj.classCount0;
        if (!res) break;
        res = this.classCount1 == obj.classCount1;
        if (!res) break;
        res = this.classCount2 == obj.classCount2;
        if (!res) break;
        res = this.classCount3 == obj.classCount3;
        if (!res) break;
        res = this.classCount4 == obj.classCount4;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
