package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteOffsetPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteOffsetPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteOffsetPlanStruct {
  ...
};
 * </pre>
 */
public final class SiteOffsetPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short planNo;
  
  public short lclOffset;
  
  public short hclOffset;
  
  public byte slaveIntersection;
  
  public char coordinatedPhase;
  
  public short masterIntNum;
  
  public short slaveOffset;
  
  public char masterPhase;

  public SiteOffsetPlanStruct () {
  }

  public SiteOffsetPlanStruct (final short planNo, 
                               final short lclOffset, 
                               final short hclOffset, 
                               final byte slaveIntersection, 
                               final char coordinatedPhase, 
                               final short masterIntNum, 
                               final short slaveOffset, 
                               final char masterPhase) {
    this.planNo = planNo;
    this.lclOffset = lclOffset;
    this.hclOffset = hclOffset;
    this.slaveIntersection = slaveIntersection;
    this.coordinatedPhase = coordinatedPhase;
    this.masterIntNum = masterIntNum;
    this.slaveOffset = slaveOffset;
    this.masterPhase = masterPhase;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteOffsetPlanStruct {");
    _ret.append("\n");
    _ret.append("short planNo=");
    _ret.append(planNo);
    _ret.append(",\n");
    _ret.append("short lclOffset=");
    _ret.append(lclOffset);
    _ret.append(",\n");
    _ret.append("short hclOffset=");
    _ret.append(hclOffset);
    _ret.append(",\n");
    _ret.append("byte slaveIntersection=");
    _ret.append(slaveIntersection);
    _ret.append(",\n");
    _ret.append("char coordinatedPhase=");
    _ret.append('\'' + coordinatedPhase + '\'');
    _ret.append(",\n");
    _ret.append("short masterIntNum=");
    _ret.append(masterIntNum);
    _ret.append(",\n");
    _ret.append("short slaveOffset=");
    _ret.append(slaveOffset);
    _ret.append(",\n");
    _ret.append("char masterPhase=");
    _ret.append('\'' + masterPhase + '\'');
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteOffsetPlanStruct) {
      final itransport.SiteOffsetPlanStruct obj = (itransport.SiteOffsetPlanStruct)o;
      boolean res = true;
      do {
        res = this.planNo == obj.planNo;
        if (!res) break;
        res = this.lclOffset == obj.lclOffset;
        if (!res) break;
        res = this.hclOffset == obj.hclOffset;
        if (!res) break;
        res = this.slaveIntersection == obj.slaveIntersection;
        if (!res) break;
        res = this.coordinatedPhase == obj.coordinatedPhase;
        if (!res) break;
        res = this.masterIntNum == obj.masterIntNum;
        if (!res) break;
        res = this.slaveOffset == obj.slaveOffset;
        if (!res) break;
        res = this.masterPhase == obj.masterPhase;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
