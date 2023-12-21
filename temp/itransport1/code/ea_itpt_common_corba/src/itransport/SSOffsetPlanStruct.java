package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSOffsetPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSOffsetPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSOffsetPlanStruct {
  ...
};
 * </pre>
 */
public final class SSOffsetPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short planNo;
  
  public short lclOffset;
  
  public short hclOffset;
  
  public byte interpolate;

  public SSOffsetPlanStruct () {
  }

  public SSOffsetPlanStruct (final short planNo, 
                             final short lclOffset, 
                             final short hclOffset, 
                             final byte interpolate) {
    this.planNo = planNo;
    this.lclOffset = lclOffset;
    this.hclOffset = hclOffset;
    this.interpolate = interpolate;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SSOffsetPlanStruct {");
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
    _ret.append("byte interpolate=");
    _ret.append(interpolate);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SSOffsetPlanStruct) {
      final itransport.SSOffsetPlanStruct obj = (itransport.SSOffsetPlanStruct)o;
      boolean res = true;
      do {
        res = this.planNo == obj.planNo;
        if (!res) break;
        res = this.lclOffset == obj.lclOffset;
        if (!res) break;
        res = this.hclOffset == obj.hclOffset;
        if (!res) break;
        res = this.interpolate == obj.interpolate;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
