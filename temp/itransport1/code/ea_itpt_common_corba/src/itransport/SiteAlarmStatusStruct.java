package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteAlarmStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteAlarmStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteAlarmStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteAlarmStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public int almFlags;
  
  public int detAlmFlags;

  public SiteAlarmStatusStruct () {
  }

  public SiteAlarmStatusStruct (final short siteId, 
                                final int almFlags, 
                                final int detAlmFlags) {
    this.siteId = siteId;
    this.almFlags = almFlags;
    this.detAlmFlags = detAlmFlags;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteAlarmStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("int almFlags=");
    _ret.append(almFlags);
    _ret.append(",\n");
    _ret.append("int detAlmFlags=");
    _ret.append(detAlmFlags);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteAlarmStatusStruct) {
      final itransport.SiteAlarmStatusStruct obj = (itransport.SiteAlarmStatusStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.almFlags == obj.almFlags;
        if (!res) break;
        res = this.detAlmFlags == obj.detAlmFlags;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
