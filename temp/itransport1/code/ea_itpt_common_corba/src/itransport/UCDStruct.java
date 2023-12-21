package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/UCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UCDStruct {
  ...
};
 * </pre>
 */
public final class UCDStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte ssNo;
  
  public byte saNo;
  
  public short siteId;
  
  public char direction;
  
  public byte duration;
  
  public int minuteFlags;
  
  public int linkId;

  public UCDStruct () {
  }

  public UCDStruct (final byte ssNo, 
                    final byte saNo, 
                    final short siteId, 
                    final char direction, 
                    final byte duration, 
                    final int minuteFlags, 
                    final int linkId) {
    this.ssNo = ssNo;
    this.saNo = saNo;
    this.siteId = siteId;
    this.direction = direction;
    this.duration = duration;
    this.minuteFlags = minuteFlags;
    this.linkId = linkId;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UCDStruct {");
    _ret.append("\n");
    _ret.append("byte ssNo=");
    _ret.append(ssNo);
    _ret.append(",\n");
    _ret.append("byte saNo=");
    _ret.append(saNo);
    _ret.append(",\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("char direction=");
    _ret.append('\'' + direction + '\'');
    _ret.append(",\n");
    _ret.append("byte duration=");
    _ret.append(duration);
    _ret.append(",\n");
    _ret.append("int minuteFlags=");
    _ret.append(minuteFlags);
    _ret.append(",\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UCDStruct) {
      final itransport.UCDStruct obj = (itransport.UCDStruct)o;
      boolean res = true;
      do {
        res = this.ssNo == obj.ssNo;
        if (!res) break;
        res = this.saNo == obj.saNo;
        if (!res) break;
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.direction == obj.direction;
        if (!res) break;
        res = this.duration == obj.duration;
        if (!res) break;
        res = this.minuteFlags == obj.minuteFlags;
        if (!res) break;
        res = this.linkId == obj.linkId;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
