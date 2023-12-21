package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GreenWindowReqStruct
 * <li> <b>Repository Id</b> IDL:itransport/GreenWindowReqStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GreenWindowReqStruct {
  ...
};
 * </pre>
 */
public final class GreenWindowReqStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short startTime;
  
  public short duration;
  
  public short phaseMask;

  public GreenWindowReqStruct () {
  }

  public GreenWindowReqStruct (final short siteId, 
                               final short startTime, 
                               final short duration, 
                               final short phaseMask) {
    this.siteId = siteId;
    this.startTime = startTime;
    this.duration = duration;
    this.phaseMask = phaseMask;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GreenWindowReqStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short startTime=");
    _ret.append(startTime);
    _ret.append(",\n");
    _ret.append("short duration=");
    _ret.append(duration);
    _ret.append(",\n");
    _ret.append("short phaseMask=");
    _ret.append(phaseMask);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.GreenWindowReqStruct) {
      final itransport.GreenWindowReqStruct obj = (itransport.GreenWindowReqStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.startTime == obj.startTime;
        if (!res) break;
        res = this.duration == obj.duration;
        if (!res) break;
        res = this.phaseMask == obj.phaseMask;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
