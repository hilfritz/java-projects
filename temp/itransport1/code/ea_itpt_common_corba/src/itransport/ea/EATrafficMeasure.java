package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATrafficMeasure {
  ...
};
 * </pre>
 */
public final class EATrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipId;
  
  public int linkId;
  
  public long detTime;
  
  public short laneId;
  
  public short laneType;
  
  public short measureType;
  
  public float averageSpeed;
  
  public short averageOccupancy;
  
  public float averageHeadway;
  
  public int volume;
  
  public short classCount1;
  
  public short classCount2;
  
  public short classCount3;
  
  public short classCount4;
  
  public short classCount5;

  public EATrafficMeasure () {
    equipId = "";
  }

  public EATrafficMeasure (final java.lang.String equipId, 
                           final int linkId, 
                           final long detTime, 
                           final short laneId, 
                           final short laneType, 
                           final short measureType, 
                           final float averageSpeed, 
                           final short averageOccupancy, 
                           final float averageHeadway, 
                           final int volume, 
                           final short classCount1, 
                           final short classCount2, 
                           final short classCount3, 
                           final short classCount4, 
                           final short classCount5) {
    this.equipId = equipId;
    this.linkId = linkId;
    this.detTime = detTime;
    this.laneId = laneId;
    this.laneType = laneType;
    this.measureType = measureType;
    this.averageSpeed = averageSpeed;
    this.averageOccupancy = averageOccupancy;
    this.averageHeadway = averageHeadway;
    this.volume = volume;
    this.classCount1 = classCount1;
    this.classCount2 = classCount2;
    this.classCount3 = classCount3;
    this.classCount4 = classCount4;
    this.classCount5 = classCount5;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.EATrafficMeasure {");
    _ret.append("\n");
    _ret.append("java.lang.String equipId=");
    _ret.append(equipId != null?'\"' + equipId + '\"':null);
    _ret.append(",\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("short laneId=");
    _ret.append(laneId);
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
    _ret.append(",\n");
    _ret.append("short classCount5=");
    _ret.append(classCount5);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.EATrafficMeasure) {
      final itransport.ea.EATrafficMeasure obj = (itransport.ea.EATrafficMeasure)o;
      boolean res = true;
      do {
        res = this.equipId == obj.equipId ||
         (this.equipId != null && obj.equipId != null && this.equipId.equals(obj.equipId));
        if (!res) break;
        res = this.linkId == obj.linkId;
        if (!res) break;
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.laneId == obj.laneId;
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
        res = this.classCount1 == obj.classCount1;
        if (!res) break;
        res = this.classCount2 == obj.classCount2;
        if (!res) break;
        res = this.classCount3 == obj.classCount3;
        if (!res) break;
        res = this.classCount4 == obj.classCount4;
        if (!res) break;
        res = this.classCount5 == obj.classCount5;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
