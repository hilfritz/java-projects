package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/TSTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSTrafficMeasure {
  ...
};
 * </pre>
 */
public final class TSTrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public int linkID;
  
  public long computedDate;
  
  public float averageSpeed;
  
  public float straightThroughSpeed;
  
  public float rightTurnSpeed;
  
  public float leftTurnSpeed;
  
  public int sampleSize;
  
  public float standardDeviation;
  
  public float confidenceLevel;
  
  public short reconstitution;

  public TSTrafficMeasure () {
  }

  public TSTrafficMeasure (final int linkID, 
                           final long computedDate, 
                           final float averageSpeed, 
                           final float straightThroughSpeed, 
                           final float rightTurnSpeed, 
                           final float leftTurnSpeed, 
                           final int sampleSize, 
                           final float standardDeviation, 
                           final float confidenceLevel, 
                           final short reconstitution) {
    this.linkID = linkID;
    this.computedDate = computedDate;
    this.averageSpeed = averageSpeed;
    this.straightThroughSpeed = straightThroughSpeed;
    this.rightTurnSpeed = rightTurnSpeed;
    this.leftTurnSpeed = leftTurnSpeed;
    this.sampleSize = sampleSize;
    this.standardDeviation = standardDeviation;
    this.confidenceLevel = confidenceLevel;
    this.reconstitution = reconstitution;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TSTrafficMeasure {");
    _ret.append("\n");
    _ret.append("int linkID=");
    _ret.append(linkID);
    _ret.append(",\n");
    _ret.append("long computedDate=");
    _ret.append(computedDate);
    _ret.append(",\n");
    _ret.append("float averageSpeed=");
    _ret.append(averageSpeed);
    _ret.append(",\n");
    _ret.append("float straightThroughSpeed=");
    _ret.append(straightThroughSpeed);
    _ret.append(",\n");
    _ret.append("float rightTurnSpeed=");
    _ret.append(rightTurnSpeed);
    _ret.append(",\n");
    _ret.append("float leftTurnSpeed=");
    _ret.append(leftTurnSpeed);
    _ret.append(",\n");
    _ret.append("int sampleSize=");
    _ret.append(sampleSize);
    _ret.append(",\n");
    _ret.append("float standardDeviation=");
    _ret.append(standardDeviation);
    _ret.append(",\n");
    _ret.append("float confidenceLevel=");
    _ret.append(confidenceLevel);
    _ret.append(",\n");
    _ret.append("short reconstitution=");
    _ret.append(reconstitution);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TSTrafficMeasure) {
      final itransport.TSTrafficMeasure obj = (itransport.TSTrafficMeasure)o;
      boolean res = true;
      do {
        res = this.linkID == obj.linkID;
        if (!res) break;
        res = this.computedDate == obj.computedDate;
        if (!res) break;
        res = this.averageSpeed == obj.averageSpeed;
        if (!res) break;
        res = this.straightThroughSpeed == obj.straightThroughSpeed;
        if (!res) break;
        res = this.rightTurnSpeed == obj.rightTurnSpeed;
        if (!res) break;
        res = this.leftTurnSpeed == obj.leftTurnSpeed;
        if (!res) break;
        res = this.sampleSize == obj.sampleSize;
        if (!res) break;
        res = this.standardDeviation == obj.standardDeviation;
        if (!res) break;
        res = this.confidenceLevel == obj.confidenceLevel;
        if (!res) break;
        res = this.reconstitution == obj.reconstitution;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
