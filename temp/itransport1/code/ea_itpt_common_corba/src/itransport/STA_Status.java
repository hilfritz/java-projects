package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STA_Status
 * <li> <b>Repository Id</b> IDL:itransport/STA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STA_Status {
  ...
};
 * </pre>
 */
public final class STA_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Tun_Door_Open;
  
  public int ST_Door_Open;
  
  public short Tagging;
  
  public java.lang.String comments;

  public STA_Status () {
    stat = "";
    comments = "";
  }

  public STA_Status (final java.lang.String stat, 
                     final int Tun_Door_Open, 
                     final int ST_Door_Open, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Tun_Door_Open = Tun_Door_Open;
    this.ST_Door_Open = ST_Door_Open;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.STA_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Tun_Door_Open=");
    _ret.append(Tun_Door_Open);
    _ret.append(",\n");
    _ret.append("int ST_Door_Open=");
    _ret.append(ST_Door_Open);
    _ret.append(",\n");
    _ret.append("short Tagging=");
    _ret.append(Tagging);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.STA_Status) {
      final itransport.STA_Status obj = (itransport.STA_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Tun_Door_Open == obj.Tun_Door_Open;
        if (!res) break;
        res = this.ST_Door_Open == obj.ST_Door_Open;
        if (!res) break;
        res = this.Tagging == obj.Tagging;
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
