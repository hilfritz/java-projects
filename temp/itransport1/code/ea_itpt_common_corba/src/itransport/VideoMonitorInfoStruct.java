package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitorInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitorInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VideoMonitorInfoStruct {
  ...
};
 * </pre>
 */
public final class VideoMonitorInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public java.lang.String EQT_NAME;
  
  public java.lang.String LOC_DESC;

  public VideoMonitorInfoStruct () {
    EQT_ID = "";
    EQT_NAME = "";
    LOC_DESC = "";
  }

  public VideoMonitorInfoStruct (final java.lang.String EQT_ID, 
                                 final java.lang.String EQT_NAME, 
                                 final java.lang.String LOC_DESC) {
    this.EQT_ID = EQT_ID;
    this.EQT_NAME = EQT_NAME;
    this.LOC_DESC = LOC_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VideoMonitorInfoStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EQT_NAME=");
    _ret.append(EQT_NAME != null?'\"' + EQT_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_DESC=");
    _ret.append(LOC_DESC != null?'\"' + LOC_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.VideoMonitorInfoStruct) {
      final itransport.VideoMonitorInfoStruct obj = (itransport.VideoMonitorInfoStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.EQT_NAME == obj.EQT_NAME ||
         (this.EQT_NAME != null && obj.EQT_NAME != null && this.EQT_NAME.equals(obj.EQT_NAME));
        if (!res) break;
        res = this.LOC_DESC == obj.LOC_DESC ||
         (this.LOC_DESC != null && obj.LOC_DESC != null && this.LOC_DESC.equals(obj.LOC_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
