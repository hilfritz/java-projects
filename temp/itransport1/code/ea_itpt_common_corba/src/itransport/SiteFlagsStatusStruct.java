package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFlagsStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFlagsStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFlagsStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFlagsStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short xsfFlags;
  
  public short mssFlags;
  
  public short rsfFlags;
  
  public byte zFlags;

  public SiteFlagsStatusStruct () {
  }

  public SiteFlagsStatusStruct (final short siteId, 
                                final short xsfFlags, 
                                final short mssFlags, 
                                final short rsfFlags, 
                                final byte zFlags) {
    this.siteId = siteId;
    this.xsfFlags = xsfFlags;
    this.mssFlags = mssFlags;
    this.rsfFlags = rsfFlags;
    this.zFlags = zFlags;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteFlagsStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short xsfFlags=");
    _ret.append(xsfFlags);
    _ret.append(",\n");
    _ret.append("short mssFlags=");
    _ret.append(mssFlags);
    _ret.append(",\n");
    _ret.append("short rsfFlags=");
    _ret.append(rsfFlags);
    _ret.append(",\n");
    _ret.append("byte zFlags=");
    _ret.append(zFlags);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteFlagsStatusStruct) {
      final itransport.SiteFlagsStatusStruct obj = (itransport.SiteFlagsStatusStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.xsfFlags == obj.xsfFlags;
        if (!res) break;
        res = this.mssFlags == obj.mssFlags;
        if (!res) break;
        res = this.rsfFlags == obj.rsfFlags;
        if (!res) break;
        res = this.zFlags == obj.zFlags;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
