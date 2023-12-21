package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSiteStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideSiteStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideSiteStruct {
  ...
};
 * </pre>
 */
public final class GlideSiteStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int NODE_ID;
  
  public int SITE_ID;
  
  public int CTRLBOX_ID;
  
  public byte ZONE_ID;

  public GlideSiteStruct () {
  }

  public GlideSiteStruct (final int NODE_ID, 
                          final int SITE_ID, 
                          final int CTRLBOX_ID, 
                          final byte ZONE_ID) {
    this.NODE_ID = NODE_ID;
    this.SITE_ID = SITE_ID;
    this.CTRLBOX_ID = CTRLBOX_ID;
    this.ZONE_ID = ZONE_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GlideSiteStruct {");
    _ret.append("\n");
    _ret.append("int NODE_ID=");
    _ret.append(NODE_ID);
    _ret.append(",\n");
    _ret.append("int SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("int CTRLBOX_ID=");
    _ret.append(CTRLBOX_ID);
    _ret.append(",\n");
    _ret.append("byte ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.GlideSiteStruct) {
      final itransport.GlideSiteStruct obj = (itransport.GlideSiteStruct)o;
      boolean res = true;
      do {
        res = this.NODE_ID == obj.NODE_ID;
        if (!res) break;
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.CTRLBOX_ID == obj.CTRLBOX_ID;
        if (!res) break;
        res = this.ZONE_ID == obj.ZONE_ID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
