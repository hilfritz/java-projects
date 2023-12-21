package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutDetectorStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutDetectorStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutDetectorStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutDetectorStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short detNo;
  
  public short armNo;
  
  public short laneNo;
  
  public short detPos;

  public SiteLayoutDetectorStruct () {
  }

  public SiteLayoutDetectorStruct (final short detNo, 
                                   final short armNo, 
                                   final short laneNo, 
                                   final short detPos) {
    this.detNo = detNo;
    this.armNo = armNo;
    this.laneNo = laneNo;
    this.detPos = detPos;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutDetectorStruct {");
    _ret.append("\n");
    _ret.append("short detNo=");
    _ret.append(detNo);
    _ret.append(",\n");
    _ret.append("short armNo=");
    _ret.append(armNo);
    _ret.append(",\n");
    _ret.append("short laneNo=");
    _ret.append(laneNo);
    _ret.append(",\n");
    _ret.append("short detPos=");
    _ret.append(detPos);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutDetectorStruct) {
      final itransport.SiteLayoutDetectorStruct obj = (itransport.SiteLayoutDetectorStruct)o;
      boolean res = true;
      do {
        res = this.detNo == obj.detNo;
        if (!res) break;
        res = this.armNo == obj.armNo;
        if (!res) break;
        res = this.laneNo == obj.laneNo;
        if (!res) break;
        res = this.detPos == obj.detPos;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
