package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitor_Status
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitor_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VideoMonitor_Status {
  ...
};
 * </pre>
 */
public final class VideoMonitor_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;

  public VideoMonitor_Status () {
    stat = "";
  }

  public VideoMonitor_Status (final java.lang.String stat) {
    this.stat = stat;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VideoMonitor_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.VideoMonitor_Status) {
      final itransport.VideoMonitor_Status obj = (itransport.VideoMonitor_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
